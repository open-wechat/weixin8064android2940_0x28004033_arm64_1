package lk0;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_magic_brush.MagicBrushRequest;
import com.tencent.pigeon.flutter_magic_brush.MagicBrushResponse;
import com.tencent.wechat.zidl.MagicBrushResponseCaller;
import com.tencent.zidl2.ZidlBrushApiManagerCaller;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.view.TextureRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p23.e0;
import p23.r0;

/* loaded from: classes8.dex */
public final class p implements MagicBrushRequest, FlutterPlugin {

    /* renamed from: d */
    public final boolean f298561d;

    /* renamed from: e */
    public TextureRegistry f298562e;

    /* renamed from: f */
    public MagicBrushResponse f298563f;

    /* renamed from: g */
    public final float f298564g = a3.f181960a.getResources().getDisplayMetrics().density;

    /* renamed from: h */
    public final HashMap f298565h = new HashMap();

    public p(boolean z16) {
        this.f298561d = z16;
    }

    public final void a(String viewId) {
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry;
        kotlin.jvm.internal.o.g(viewId, "viewId");
        k kVar = (k) this.f298565h.get(viewId);
        if (kVar != null && (surfaceTextureEntry = kVar.f298552c) != null) {
            long jId = surfaceTextureEntry.id();
            if (this.f298561d) {
                MagicBrushResponseCaller magicBrushResponseCaller = (MagicBrushResponseCaller) ZidlBrushApiManagerCaller.getInstance().getPropMagicBrushResponse();
                if (magicBrushResponseCaller != null) {
                    magicBrushResponseCaller.onViewTextureReady(viewId, (int) jId);
                }
            } else {
                MagicBrushResponse magicBrushResponse = this.f298563f;
                if (magicBrushResponse != null) {
                    magicBrushResponse.onViewTextureReady(viewId, jId, l.f298557d);
                }
            }
        }
        m2.j("MagicBrushFlutterPlugin.SCL", "frameFrameRendered for viewId: ".concat(viewId), null);
    }

    public final void b(String viewGroupId, String viewId, c43.g view) {
        kotlin.jvm.internal.o.g(viewGroupId, "viewGroupId");
        kotlin.jvm.internal.o.g(viewId, "viewId");
        kotlin.jvm.internal.o.g(view, "view");
        HashMap map = this.f298565h;
        map.containsKey(viewId);
        TextureRegistry textureRegistry = this.f298562e;
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntryRegisterSurfaceTexture = textureRegistry != null ? textureRegistry.registerSurfaceTexture(view.f19525f) : null;
        m2.j("MBExternalViewStub", "currentSize=(" + view.f19529m + ',' + view.f19530n + "), targetSize=(100, 100)", null);
        if (100 != view.f19529m || 100 != view.f19530n) {
            view.f19529m = 100;
            view.f19530n = 100;
            if (view.f19527h) {
                j23.k kVar = view.f19533q;
                if (kVar == null) {
                    kotlin.jvm.internal.o.o("canvasEventConsumer");
                    throw null;
                }
                r0 r0Var = (r0) kVar;
                r0Var.w(new e0(r0Var, view.f19532p, 100, 100));
            } else {
                j23.k kVar2 = view.f19533q;
                if (kVar2 == null) {
                    kotlin.jvm.internal.o.o("canvasEventConsumer");
                    throw null;
                }
                ((r0) kVar2).s(view.f19532p, (Surface) ((oh5.n) view.f19526g).getValue(), 100, 100);
                view.f19527h = true;
            }
        }
        if (surfaceTextureEntryRegisterSurfaceTexture != null) {
            map.put(viewId, new k(viewId, view, surfaceTextureEntryRegisterSurfaceTexture, 0L, 0L, 0L, 0L));
        }
        if (this.f298561d) {
            MagicBrushResponseCaller magicBrushResponseCaller = (MagicBrushResponseCaller) ZidlBrushApiManagerCaller.getInstance().getPropMagicBrushResponse();
            if (magicBrushResponseCaller != null) {
                magicBrushResponseCaller.onSubViewCreated(viewGroupId, viewId);
            }
        } else {
            MagicBrushResponse magicBrushResponse = this.f298563f;
            if (magicBrushResponse != null) {
                magicBrushResponse.onSubViewCreated(viewGroupId, viewId, m.f298558d);
            }
        }
        m2.j("MagicBrushFlutterPlugin.SCL", "insert viewId: " + viewId + ' ' + this.f298562e, null);
    }

    public final void c(String viewId, long j16, long j17, long j18, long j19) {
        kotlin.jvm.internal.o.g(viewId, "viewId");
        k kVar = (k) this.f298565h.get(viewId);
        if (kVar != null) {
            kVar.f298553d = j16;
            kVar.f298554e = j17;
            kVar.f298555f = j18;
            kVar.f298556g = j19;
        }
        if (this.f298561d) {
            MagicBrushResponseCaller magicBrushResponseCaller = (MagicBrushResponseCaller) ZidlBrushApiManagerCaller.getInstance().getPropMagicBrushResponse();
            if (magicBrushResponseCaller != null) {
                magicBrushResponseCaller.onViewStyleChanged(viewId, (int) j16, (int) j17, (int) j18, (int) j19);
            }
        } else {
            MagicBrushResponse magicBrushResponse = this.f298563f;
            if (magicBrushResponse != null) {
                magicBrushResponse.onViewStyleChanged(viewId, j16, j17, j18, j19, n.f298559d);
            }
        }
        m2.j("MagicBrushFlutterPlugin.SCL", "layout viewId: " + viewId + ", offset = (" + j16 + ", " + j17 + "), size = (" + j18 + ", " + j19 + ')', null);
    }

    @Override // com.tencent.pigeon.flutter_magic_brush.MagicBrushRequest
    public boolean dispatchTouchEvent(String viewId, List event) {
        boolean z16;
        c43.g gVar;
        boolean z17;
        kotlin.jvm.internal.o.g(viewId, "viewId");
        kotlin.jvm.internal.o.g(event, "event");
        Object obj = event.get(0);
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Number");
        Number number = (Number) obj;
        Object obj2 = event.get(1);
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.Number");
        Number number2 = (Number) obj2;
        Object obj3 = event.get(2);
        kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj3).intValue();
        Object obj4 = event.get(3);
        kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue2 = ((Integer) obj4).intValue();
        Object obj5 = event.get(4);
        Object obj6 = event.get(5);
        Object obj7 = event.get(6);
        kotlin.jvm.internal.o.e(obj7, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue3 = ((Integer) obj7).intValue();
        Object obj8 = event.get(7);
        kotlin.jvm.internal.o.e(obj8, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue4 = ((Integer) obj8).intValue();
        Object obj9 = event.get(8);
        kotlin.jvm.internal.o.e(obj9, "null cannot be cast to non-null type kotlin.Double");
        float fDoubleValue = (float) ((Double) obj9).doubleValue();
        Object obj10 = event.get(9);
        kotlin.jvm.internal.o.e(obj10, "null cannot be cast to non-null type kotlin.Double");
        float fDoubleValue2 = (float) ((Double) obj10).doubleValue();
        Object obj11 = event.get(10);
        kotlin.jvm.internal.o.e(obj11, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue5 = ((Integer) obj11).intValue();
        Object obj12 = event.get(11);
        kotlin.jvm.internal.o.e(obj12, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue6 = ((Integer) obj12).intValue();
        Object obj13 = event.get(12);
        kotlin.jvm.internal.o.e(obj13, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue7 = ((Integer) obj13).intValue();
        Object obj14 = event.get(13);
        kotlin.jvm.internal.o.e(obj14, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue8 = ((Integer) obj14).intValue();
        kotlin.jvm.internal.o.e(obj5, "null cannot be cast to non-null type kotlin.collections.List<*>");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj5).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.d(next);
            float f16 = fDoubleValue;
            List list = (List) next;
            Iterator it5 = it;
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            int i16 = iIntValue8;
            Object obj15 = list.get(0);
            kotlin.jvm.internal.o.e(obj15, "null cannot be cast to non-null type kotlin.Int");
            pointerProperties.id = ((Integer) obj15).intValue();
            Object obj16 = list.get(1);
            kotlin.jvm.internal.o.e(obj16, "null cannot be cast to non-null type kotlin.Int");
            pointerProperties.toolType = ((Integer) obj16).intValue();
            arrayList.add(pointerProperties);
            it = it5;
            iIntValue8 = i16;
            fDoubleValue = f16;
        }
        int i17 = iIntValue8;
        float f17 = fDoubleValue;
        Object[] array = arrayList.toArray(new MotionEvent.PointerProperties[0]);
        Object[] array2 = new ArrayList(iIntValue2).toArray(new MotionEvent.PointerProperties[0]);
        if (array.length <= array2.length) {
            ph5.v.o(array, array2, 0, 0, 0, 14, null);
            if (array2.length > array.length) {
                array2[array.length] = null;
            }
            array = array2;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = (MotionEvent.PointerProperties[]) array;
        kotlin.jvm.internal.o.e(obj6, "null cannot be cast to non-null type kotlin.collections.List<*>");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj17 : (List) obj6) {
            kotlin.jvm.internal.o.d(obj17);
            List list2 = (List) obj17;
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            Object obj18 = list2.get(0);
            kotlin.jvm.internal.o.e(obj18, "null cannot be cast to non-null type kotlin.Double");
            pointerCoords.orientation = (float) ((Double) obj18).doubleValue();
            Object obj19 = list2.get(1);
            kotlin.jvm.internal.o.e(obj19, "null cannot be cast to non-null type kotlin.Double");
            pointerCoords.pressure = (float) ((Double) obj19).doubleValue();
            Object obj20 = list2.get(2);
            kotlin.jvm.internal.o.e(obj20, "null cannot be cast to non-null type kotlin.Double");
            pointerCoords.size = (float) ((Double) obj20).doubleValue();
            Object obj21 = list2.get(3);
            kotlin.jvm.internal.o.e(obj21, "null cannot be cast to non-null type kotlin.Double");
            float fDoubleValue3 = (float) ((Double) obj21).doubleValue();
            float f18 = this.f298564g;
            pointerCoords.toolMajor = fDoubleValue3 * f18;
            Object obj22 = list2.get(4);
            kotlin.jvm.internal.o.e(obj22, "null cannot be cast to non-null type kotlin.Double");
            int i18 = iIntValue5;
            pointerCoords.toolMinor = ((float) ((Double) obj22).doubleValue()) * f18;
            Object obj23 = list2.get(5);
            kotlin.jvm.internal.o.e(obj23, "null cannot be cast to non-null type kotlin.Double");
            pointerCoords.touchMajor = ((float) ((Double) obj23).doubleValue()) * f18;
            Object obj24 = list2.get(6);
            kotlin.jvm.internal.o.e(obj24, "null cannot be cast to non-null type kotlin.Double");
            pointerCoords.touchMinor = ((float) ((Double) obj24).doubleValue()) * f18;
            Object obj25 = list2.get(7);
            kotlin.jvm.internal.o.e(obj25, "null cannot be cast to non-null type kotlin.Double");
            pointerCoords.x = ((float) ((Double) obj25).doubleValue()) * f18;
            Object obj26 = list2.get(8);
            kotlin.jvm.internal.o.e(obj26, "null cannot be cast to non-null type kotlin.Double");
            pointerCoords.y = ((float) ((Double) obj26).doubleValue()) * f18;
            arrayList2.add(pointerCoords);
            fDoubleValue2 = fDoubleValue2;
            iIntValue5 = i18;
        }
        float f19 = fDoubleValue2;
        int i19 = iIntValue5;
        Object[] array3 = arrayList2.toArray(new MotionEvent.PointerCoords[0]);
        Object[] array4 = new ArrayList(iIntValue2).toArray(new MotionEvent.PointerCoords[0]);
        if (array3.length <= array4.length) {
            ph5.v.o(array3, array4, 0, 0, 0, 14, null);
            if (array4.length > array3.length) {
                array4[array3.length] = null;
            }
            array3 = array4;
        }
        boolean z18 = true;
        MotionEvent motionEventObtain = MotionEvent.obtain(number.longValue(), number2.longValue(), iIntValue, iIntValue2, pointerPropertiesArr, (MotionEvent.PointerCoords[]) array3, iIntValue3, iIntValue4, f17, f19, i19, iIntValue6, iIntValue7, i17);
        int[] iArr = new int[motionEventObtain.getPointerCount()];
        float[] fArr = new float[motionEventObtain.getPointerCount()];
        float[] fArr2 = new float[motionEventObtain.getPointerCount()];
        int pointerCount = motionEventObtain.getPointerCount();
        for (int i26 = 0; i26 < pointerCount; i26++) {
            iArr[i26] = motionEventObtain.getPointerId(i26);
            fArr[i26] = motionEventObtain.getX(i26);
            fArr2[i26] = motionEventObtain.getY(i26);
        }
        long jLongValue = number2.longValue();
        int actionIndex = motionEventObtain.getActionIndex();
        int actionMasked = motionEventObtain.getActionMasked();
        k kVar = (k) this.f298565h.get(viewId);
        if (kVar != null && (gVar = kVar.f298551b) != null) {
            if (iIntValue == 0) {
                List list3 = gVar.f19531o;
                if (list3 != null) {
                    if (!list3.isEmpty()) {
                        Iterator it6 = list3.iterator();
                        while (it6.hasNext()) {
                            z16 = false;
                            if (((RectF) it6.next()).contains(fArr[0], fArr2[0])) {
                            }
                        }
                    }
                    z16 = false;
                    z17 = false;
                    if (z17) {
                    }
                    motionEventObtain.recycle();
                    return z18;
                }
                z16 = false;
                z17 = true;
                if (z17) {
                }
                motionEventObtain.recycle();
                return z18;
            }
            j23.k kVar2 = gVar.f19533q;
            if (kVar2 == null) {
                kotlin.jvm.internal.o.o("canvasEventConsumer");
                throw null;
            }
            ((r0) kVar2).t(gVar.f19532p, actionMasked, actionIndex, jLongValue, iArr, fArr, fArr2);
            motionEventObtain.recycle();
            return z18;
        }
        z16 = false;
        z18 = z16;
        motionEventObtain.recycle();
        return z18;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f298562e = binding.getTextureRegistry();
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        this.f298563f = new MagicBrushResponse(binaryMessenger, null, 2, null);
        MagicBrushRequest.Companion companion = MagicBrushRequest.INSTANCE;
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        MagicBrushRequest.Companion.setUp$default(companion, binaryMessenger2, this, null, 4, null);
        m2.j("MagicBrushFlutterPlugin.SCL", "attachToEngine", null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        MagicBrushRequest.Companion companion = MagicBrushRequest.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        MagicBrushRequest.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.f298562e = null;
        this.f298563f = null;
        m2.j("MagicBrushFlutterPlugin.SCL", "detachFromEngine", null);
    }
}
