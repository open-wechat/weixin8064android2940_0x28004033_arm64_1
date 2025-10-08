package com.tencent.liteav.videoproducer2;

import android.os.Looper;
import android.view.OrientationEventListener;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.k;
import com.tencent.liteav.base.util.t;
import com.tencent.liteav.videobase.videobase.SystemDisplayInfo;

@JNINamespace("liteav::video")
/* loaded from: classes13.dex */
public class SystemNotificationMonitor extends OrientationEventListener implements t.a {
    private static final int SENSOR_ROTATION_DETECTION_THRESHOLD = 30;
    private k mDisplayRotation;
    private int mLastOrientation;
    private volatile long mListenerPtr;
    private k mSensorRotation;
    private volatile t mTimer;

    /* renamed from: com.tencent.liteav.videoproducer2.SystemNotificationMonitor$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28703a;

        static {
            int[] iArr = new int[k.values().length];
            f28703a = iArr;
            try {
                iArr[k.ROTATION_90.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28703a[k.ROTATION_180.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28703a[k.ROTATION_270.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28703a[k.NORMAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public SystemNotificationMonitor() {
        super(ContextUtils.getApplicationContext());
        this.mLastOrientation = -1;
        this.mTimer = null;
        this.mListenerPtr = 0L;
        this.mSensorRotation = null;
        this.mDisplayRotation = null;
    }

    private k getSensorRotationByDisplayRotation(k kVar) {
        if (kVar == null) {
            return k.NORMAL;
        }
        int i16 = AnonymousClass1.f28703a[kVar.ordinal()];
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? k.NORMAL : k.ROTATION_90 : k.ROTATION_180 : k.ROTATION_270;
    }

    private k getSensorRotationCorrection() {
        if (this.mListenerPtr == 0) {
            return null;
        }
        int iNativeGetGravitySensorRotationCorrection = nativeGetGravitySensorRotationCorrection(this.mListenerPtr);
        if (k.b(iNativeGetGravitySensorRotationCorrection)) {
            return k.a(iNativeGetGravitySensorRotationCorrection);
        }
        return null;
    }

    private static native synchronized int nativeGetGravitySensorRotationCorrection(long j16);

    private static native void nativeSensorChanged(long j16, int i16, int i17);

    private synchronized void notifyOrientationChanged() {
        int i16;
        if (this.mListenerPtr == 0) {
            return;
        }
        if (getSensorRotationCorrection() != null) {
            i16 = getSensorRotationCorrection().mValue;
        } else {
            k kVar = this.mSensorRotation;
            i16 = kVar != null ? kVar.mValue : 0;
        }
        k kVar2 = this.mDisplayRotation;
        nativeSensorChanged(this.mListenerPtr, i16, kVar2 != null ? kVar2.mValue : 0);
    }

    public synchronized void initialize(long j16) {
        this.mListenerPtr = j16;
        if (this.mTimer != null) {
            return;
        }
        super.enable();
        this.mTimer = new t(Looper.getMainLooper(), this);
        this.mTimer.a(1000);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002e  */
    @Override // android.view.OrientationEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onOrientationChanged(int r3) {
        /*
            r2 = this;
            r0 = -1
            if (r3 != r0) goto L4
            return
        L4:
            int r1 = r2.mLastOrientation
            if (r1 == r0) goto L13
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            r1 = 30
            if (r0 > r1) goto L13
            return
        L13:
            r2.mLastOrientation = r3
            r0 = 45
            if (r3 <= r0) goto L2e
            r0 = 135(0x87, float:1.89E-43)
            if (r3 > r0) goto L20
            com.tencent.liteav.base.util.k r3 = com.tencent.liteav.base.util.k.ROTATION_90
            goto L30
        L20:
            r0 = 225(0xe1, float:3.15E-43)
            if (r3 > r0) goto L27
            com.tencent.liteav.base.util.k r3 = com.tencent.liteav.base.util.k.ROTATION_180
            goto L30
        L27:
            r0 = 315(0x13b, float:4.41E-43)
            if (r3 > r0) goto L2e
            com.tencent.liteav.base.util.k r3 = com.tencent.liteav.base.util.k.ROTATION_270
            goto L30
        L2e:
            com.tencent.liteav.base.util.k r3 = com.tencent.liteav.base.util.k.NORMAL
        L30:
            com.tencent.liteav.base.util.k r0 = r2.mSensorRotation
            if (r0 == r3) goto L43
            r2.mSensorRotation = r3
            int r3 = com.tencent.liteav.videobase.videobase.SystemDisplayInfo.getDisplayRotationDegree()
            com.tencent.liteav.base.util.k r3 = com.tencent.liteav.base.util.k.a(r3)
            r2.mDisplayRotation = r3
            r2.notifyOrientationChanged()
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.videoproducer2.SystemNotificationMonitor.onOrientationChanged(int):void");
    }

    @Override // com.tencent.liteav.base.util.t.a
    public void onTimeout() {
        k kVarA = k.a(SystemDisplayInfo.getDisplayRotationDegree());
        if (this.mDisplayRotation == kVarA) {
            return;
        }
        this.mDisplayRotation = kVarA;
        if (this.mSensorRotation == null) {
            this.mSensorRotation = getSensorRotationByDisplayRotation(kVarA);
        }
        notifyOrientationChanged();
    }

    public synchronized void uninitialize() {
        super.disable();
        this.mListenerPtr = 0L;
        if (this.mTimer != null) {
            this.mTimer.a();
            this.mTimer = null;
        }
    }
}
