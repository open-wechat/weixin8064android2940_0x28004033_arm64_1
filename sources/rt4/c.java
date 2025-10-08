package rt4;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f349562a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final g f349563b = h.a(a.f349560d);

    /* renamed from: c, reason: collision with root package name */
    public static final g f349564c = h.a(b.f349561d);

    public final float a() {
        Class cls = (Class) ((n) f349563b).getValue();
        if (cls == null) {
            m2.s("MicroMsg.Honor..DeviceHealthDetect", "This device does not support get TouchDetect result", null);
            return -1.0f;
        }
        try {
            Object objInvoke = cls.getMethod("getDetectResult", new Class[0]).invoke(((n) f349564c).getValue(), new Object[0]);
            if (objInvoke == null) {
                return -3.0f;
            }
            Class<?> cls2 = objInvoke.getClass();
            Object objInvoke2 = cls2.getMethod("getErrorCode", new Class[0]).invoke(objInvoke, new Object[0]);
            m2.j("MicroMsg.Honor..DeviceHealthDetect", "getDeviceHealthResult " + objInvoke2, null);
            if (!o.b(objInvoke2, 0)) {
                return -3.0f;
            }
            Object objInvoke3 = cls2.getMethod("getResult", new Class[0]).invoke(objInvoke, new Object[0]);
            o.e(objInvoke3, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) objInvoke3).floatValue();
            m2.j("MicroMsg.Honor..DeviceHealthDetect", "device health result:" + fFloatValue, null);
            return fFloatValue;
        } catch (Throwable th6) {
            m2.n("MicroMsg.Honor..DeviceHealthDetect", th6, "old version of touch detect api ", new Object[0]);
            return -2.0f;
        }
    }
}
