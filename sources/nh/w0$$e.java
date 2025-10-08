package nh;

import com.tencent.mm.sdk.platformtools.m2;
import yg.c3;

/* loaded from: classes11.dex */
public final /* synthetic */ class w0$$e implements dh.u0 {
    @Override // dh.u0
    public final Object apply(Object obj) {
        int iIntValue;
        c3 c3Var = (c3) obj;
        if (wi.h.f392171a) {
            try {
                Class<?> cls = Class.forName("com.oplus.util.OplusHoraeThermalHelper");
                iIntValue = ((Integer) cls.getDeclaredMethod("getThermalStatus", new Class[0]).invoke(cls.getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]), new Object[0])).intValue();
            } catch (Throwable th6) {
                m2.s("", "getThermalStatus failed: " + th6.getMessage(), null);
            }
        } else {
            iIntValue = -1;
        }
        m2.j("Matrix.battery.CompositeMonitors", "onSampling " + c3Var.f436336g + " " + c3Var.f436330a + ", val = " + iIntValue, null);
        return Integer.valueOf(iIntValue);
    }
}
