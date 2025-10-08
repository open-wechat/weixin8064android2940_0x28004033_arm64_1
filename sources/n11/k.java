package n11;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.kc;
import wq4.s27;
import wq4.z27;

/* loaded from: classes4.dex */
public final class k extends a {
    @Override // n11.a
    public Object b(String str, String str2, Object obj) {
        long jE;
        s27 s27Var;
        z27 z27Var = (z27) obj;
        q11.s sVar = (q11.s) h9.Ma(q11.s.class);
        boolean zReplace = false;
        int i16 = (z27Var == null || (s27Var = z27Var.f415715d) == null) ? 0 : s27Var.f409550f;
        sVar.getClass();
        if (!(str == null || str.length() == 0)) {
            long jI1 = -1;
            if (q11.s.f332198e != null) {
                if (a3.q()) {
                    try {
                        jE = kc.e();
                    } catch (Exception unused) {
                    }
                } else {
                    jE = kc.b() / 1000;
                }
                jI1 = jE;
            }
            if (jI1 <= 0) {
                jI1 = x8.i1();
            }
            q11.h hVar = new q11.h();
            hVar.field_username = str;
            hVar.field_timestamp = jI1;
            hVar.field_reportId = i16;
            zReplace = sVar.f332202c.replace(hVar);
        }
        Boolean boolValueOf = Boolean.valueOf(zReplace);
        m2.j("MicroMsg.AppBrand.CmdInvalidContact", "call username:" + str + ", ret:" + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }

    @Override // n11.a
    public s27 d(Object obj) {
        z27 z27Var = (z27) obj;
        if (z27Var != null) {
            return z27Var.f415715d;
        }
        return null;
    }

    @Override // n11.a
    public String e() {
        return "CmdInvalidContact";
    }
}
