package io.flutter.embedding.android;

import android.R;
import android.content.Context;
import android.graphics.Matrix;
import android.os.Build;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public class AndroidTouchProcessor {
    static final int BYTES_PER_FIELD = 8;
    static final int DEFAULT_HORIZONTAL_SCROLL_FACTOR = 48;
    static final int DEFAULT_VERTICAL_SCROLL_FACTOR = 48;
    private static final Matrix IDENTITY_TRANSFORM = new Matrix();
    private static final int IMPLICIT_VIEW_ID = 0;
    private static final int POINTER_DATA_FIELD_COUNT = 36;
    private static final int POINTER_DATA_FLAG_BATCHED = 1;
    private static final String TAG = "AndroidTouchProcessor";
    private int cachedVerticalScrollFactor;
    private final FlutterRenderer renderer;
    private final boolean trackMotionEvents;
    private final Map<Integer, float[]> ongoingPans = new HashMap();
    private final MotionEventTracker motionEventTracker = MotionEventTracker.getInstance();

    public @interface PointerChange {
        public static final int ADD = 1;
        public static final int CANCEL = 0;
        public static final int DOWN = 4;
        public static final int HOVER = 3;
        public static final int MOVE = 5;
        public static final int PAN_ZOOM_END = 9;
        public static final int PAN_ZOOM_START = 7;
        public static final int PAN_ZOOM_UPDATE = 8;
        public static final int REMOVE = 2;
        public static final int UP = 6;
    }

    public @interface PointerDeviceKind {
        public static final int INVERTED_STYLUS = 3;
        public static final int MOUSE = 1;
        public static final int STYLUS = 2;
        public static final int TOUCH = 0;
        public static final int TRACKPAD = 4;
        public static final int UNKNOWN = 5;
    }

    public @interface PointerSignalKind {
        public static final int NONE = 0;
        public static final int SCALE = 3;
        public static final int SCROLL = 1;
        public static final int SCROLL_INERTIA_CANCEL = 2;
        public static final int UNKNOWN = 4;
    }

    public AndroidTouchProcessor(FlutterRenderer flutterRenderer, boolean z16) {
        this.renderer = flutterRenderer;
        this.trackMotionEvents = z16;
    }

    private void addPointerForIndex(MotionEvent motionEvent, int i16, int i17, int i18, Matrix matrix, ByteBuffer byteBuffer) {
        addPointerForIndex(motionEvent, i16, i17, i18, matrix, byteBuffer, null);
    }

    private float getHorizontalScrollFactor(Context context) {
        return Build.VERSION.SDK_INT >= 26 ? ViewConfiguration.get(context).getScaledHorizontalScrollFactor() : getVerticalScrollFactorPre26(context);
    }

    private int getPointerChangeForAction(int i16) {
        if (i16 == 0) {
            return 4;
        }
        if (i16 == 1) {
            return 6;
        }
        if (i16 == 5) {
            return 4;
        }
        if (i16 == 6) {
            return 6;
        }
        if (i16 == 2) {
            return 5;
        }
        if (i16 == 7) {
            return 3;
        }
        if (i16 == 3) {
            return 0;
        }
        return i16 == 8 ? 3 : -1;
    }

    private int getPointerChangeForPanZoom(int i16) {
        if (i16 == 4) {
            return 7;
        }
        if (i16 == 5) {
            return 8;
        }
        return (i16 == 6 || i16 == 0) ? 9 : -1;
    }

    private int getPointerDeviceTypeForToolType(int i16) {
        if (i16 == 1) {
            return 0;
        }
        if (i16 == 2) {
            return 2;
        }
        if (i16 != 3) {
            return i16 != 4 ? 5 : 3;
        }
        return 1;
    }

    private float getVerticalScrollFactor(Context context) {
        return Build.VERSION.SDK_INT >= 26 ? getVerticalScrollFactorAbove26(context) : getVerticalScrollFactorPre26(context);
    }

    private float getVerticalScrollFactorAbove26(Context context) {
        return ViewConfiguration.get(context).getScaledVerticalScrollFactor();
    }

    private int getVerticalScrollFactorPre26(Context context) {
        if (this.cachedVerticalScrollFactor == 0) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                return 48;
            }
            this.cachedVerticalScrollFactor = (int) typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.cachedVerticalScrollFactor;
    }

    public boolean onGenericMotionEvent(MotionEvent motionEvent, Context context) {
        boolean zIsFromSource = motionEvent.isFromSource(2);
        boolean z16 = motionEvent.getActionMasked() == 7 || motionEvent.getActionMasked() == 8;
        if (!zIsFromSource || !z16) {
            return false;
        }
        int pointerChangeForAction = getPointerChangeForAction(motionEvent.getActionMasked());
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(motionEvent.getPointerCount() * 36 * 8);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        addPointerForIndex(motionEvent, motionEvent.getActionIndex(), pointerChangeForAction, 0, IDENTITY_TRANSFORM, byteBufferAllocateDirect, context);
        if (byteBufferAllocateDirect.position() % 288 != 0) {
            throw new AssertionError("Packet position is not on field boundary.");
        }
        this.renderer.dispatchPointerDataPacket(byteBufferAllocateDirect, byteBufferAllocateDirect.position());
        return true;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent, IDENTITY_TRANSFORM);
    }

    private void addPointerForIndex(MotionEvent motionEvent, int i16, int i17, int i18, Matrix matrix, ByteBuffer byteBuffer, Context context) {
        long buttonState;
        int i19;
        double max;
        double min;
        double d16;
        double d17;
        double horizontalScrollFactor;
        double verticalScrollFactor;
        InputDevice.MotionRange motionRange;
        int i26 = -1;
        if (i17 == -1) {
            return;
        }
        int pointerId = motionEvent.getPointerId(i16);
        int pointerDeviceTypeForToolType = getPointerDeviceTypeForToolType(motionEvent.getToolType(i16));
        float[] fArr = {motionEvent.getX(i16), motionEvent.getY(i16)};
        matrix.mapPoints(fArr);
        if (pointerDeviceTypeForToolType == 1) {
            buttonState = motionEvent.getButtonState() & 31;
            if (buttonState == 0 && motionEvent.getSource() == 8194 && i17 == 4) {
                this.ongoingPans.put(Integer.valueOf(pointerId), fArr);
            }
        } else {
            buttonState = pointerDeviceTypeForToolType == 2 ? (motionEvent.getButtonState() >> 4) & 15 : 0L;
        }
        boolean zContainsKey = this.ongoingPans.containsKey(Integer.valueOf(pointerId));
        if (zContainsKey) {
            int pointerChangeForPanZoom = getPointerChangeForPanZoom(i17);
            if (pointerChangeForPanZoom == -1) {
                return;
            } else {
                i26 = pointerChangeForPanZoom;
            }
        }
        long id6 = this.trackMotionEvents ? this.motionEventTracker.track(motionEvent).getId() : 0L;
        int i27 = motionEvent.getActionMasked() == 8 ? 1 : 0;
        int i28 = i26;
        long eventTime = motionEvent.getEventTime() * 1000;
        byteBuffer.putLong(id6);
        byteBuffer.putLong(eventTime);
        if (zContainsKey) {
            i19 = i28;
            byteBuffer.putLong(i19);
            byteBuffer.putLong(4L);
        } else {
            i19 = i28;
            byteBuffer.putLong(i17);
            byteBuffer.putLong(pointerDeviceTypeForToolType);
        }
        byteBuffer.putLong(i27);
        byteBuffer.putLong(pointerId);
        byteBuffer.putLong(0L);
        if (zContainsKey) {
            float[] fArr2 = this.ongoingPans.get(Integer.valueOf(pointerId));
            byteBuffer.putDouble(fArr2[0]);
            byteBuffer.putDouble(fArr2[1]);
        } else {
            byteBuffer.putDouble(fArr[0]);
            byteBuffer.putDouble(fArr[1]);
        }
        byteBuffer.putDouble(0.0d);
        byteBuffer.putDouble(0.0d);
        byteBuffer.putLong(buttonState);
        byteBuffer.putLong(0L);
        byteBuffer.putLong(0L);
        byteBuffer.putDouble(motionEvent.getPressure(i16));
        if (motionEvent.getDevice() == null || (motionRange = motionEvent.getDevice().getMotionRange(2)) == null) {
            max = 1.0d;
            min = 0.0d;
        } else {
            min = motionRange.getMin();
            max = motionRange.getMax();
        }
        byteBuffer.putDouble(min);
        byteBuffer.putDouble(max);
        if (pointerDeviceTypeForToolType == 2) {
            byteBuffer.putDouble(motionEvent.getAxisValue(24, i16));
            d16 = 0.0d;
            byteBuffer.putDouble(0.0d);
        } else {
            d16 = 0.0d;
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putDouble(motionEvent.getSize(i16));
        byteBuffer.putDouble(motionEvent.getToolMajor(i16));
        byteBuffer.putDouble(motionEvent.getToolMinor(i16));
        byteBuffer.putDouble(d16);
        byteBuffer.putDouble(d16);
        byteBuffer.putDouble(motionEvent.getAxisValue(8, i16));
        if (pointerDeviceTypeForToolType == 2) {
            byteBuffer.putDouble(motionEvent.getAxisValue(25, i16));
        } else {
            byteBuffer.putDouble(d16);
        }
        byteBuffer.putLong(i18);
        if (i27 == 1) {
            if (context != null) {
                horizontalScrollFactor = getHorizontalScrollFactor(context);
                verticalScrollFactor = getVerticalScrollFactor(context);
            } else {
                horizontalScrollFactor = 48.0d;
                verticalScrollFactor = 48.0d;
            }
            byteBuffer.putDouble(horizontalScrollFactor * (-motionEvent.getAxisValue(10, i16)));
            byteBuffer.putDouble(verticalScrollFactor * (-motionEvent.getAxisValue(9, i16)));
        } else {
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        if (zContainsKey) {
            float[] fArr3 = this.ongoingPans.get(Integer.valueOf(pointerId));
            byteBuffer.putDouble(fArr[0] - fArr3[0]);
            byteBuffer.putDouble(fArr[1] - fArr3[1]);
            d17 = 0.0d;
        } else {
            d17 = 0.0d;
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putDouble(d17);
        byteBuffer.putDouble(d17);
        byteBuffer.putDouble(1.0d);
        byteBuffer.putDouble(d17);
        byteBuffer.putLong(0L);
        if (zContainsKey && i19 == 9) {
            this.ongoingPans.remove(Integer.valueOf(pointerId));
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent, Matrix matrix) {
        int pointerCount = motionEvent.getPointerCount();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(pointerCount * 36 * 8);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        int actionMasked = motionEvent.getActionMasked();
        int pointerChangeForAction = getPointerChangeForAction(motionEvent.getActionMasked());
        boolean z16 = actionMasked == 0 || actionMasked == 5;
        boolean z17 = !z16 && (actionMasked == 1 || actionMasked == 6);
        if (z16) {
            addPointerForIndex(motionEvent, motionEvent.getActionIndex(), pointerChangeForAction, 0, matrix, byteBufferAllocateDirect);
        } else if (z17) {
            for (int i16 = 0; i16 < pointerCount; i16++) {
                if (i16 != motionEvent.getActionIndex() && motionEvent.getToolType(i16) == 1) {
                    addPointerForIndex(motionEvent, i16, 5, 1, matrix, byteBufferAllocateDirect);
                }
            }
            addPointerForIndex(motionEvent, motionEvent.getActionIndex(), pointerChangeForAction, 0, matrix, byteBufferAllocateDirect);
        } else {
            for (int i17 = 0; i17 < pointerCount; i17++) {
                addPointerForIndex(motionEvent, i17, pointerChangeForAction, 0, matrix, byteBufferAllocateDirect);
            }
        }
        if (byteBufferAllocateDirect.position() % 288 != 0) {
            throw new AssertionError("Packet position is not on field boundary");
        }
        this.renderer.dispatchPointerDataPacket(byteBufferAllocateDirect, byteBufferAllocateDirect.position());
        return true;
    }
}
