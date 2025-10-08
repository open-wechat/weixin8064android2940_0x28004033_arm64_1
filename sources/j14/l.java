package j14;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import e65.u;
import gd5.r;

/* loaded from: classes10.dex */
public class l implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public e65.b f276074a = null;

    @Override // a65.a
    public Object call(Object obj) {
        Boolean bool = (Boolean) obj;
        this.f276074a = u.b();
        if (!jd5.b.c()) {
            m2.s("MicroMsg.SoterSaveDeviceInfoFunc", "not support soter", null);
            this.f276074a.a(h65.j.c(2, "not support soter"));
            return Boolean.TRUE;
        }
        if (!bool.booleanValue()) {
            return Boolean.TRUE;
        }
        i14.u.c();
        r4 r4VarH = r4.H(a3.e());
        if (r4VarH != null) {
            String string = r4VarH.getString("cpu_id", null);
            String string2 = r4VarH.getString("uid", null);
            m2.j("MicroMsg.SoterDeviceInfoManager", "old cpuId: %s, old uid: %s", string, string2);
            r rVarC = dd5.a.c();
            if (rVarC != null) {
                String str = rVarC.f237626c;
                String strValueOf = String.valueOf(rVarC.f237625b);
                m2.j("MicroMsg.SoterDeviceInfoManager", "new cpuid: %s, uid: %s", str, strValueOf);
                if (str.equals(string) && !strValueOf.equals(string2)) {
                    g0.INSTANCE.y(1104, 20);
                }
                if (string2 != null && string2.equals("0")) {
                    g0.INSTANCE.y(1104, 21);
                }
                if ("0".equals(strValueOf) && !x8.K0(str)) {
                    g0.INSTANCE.y(1104, 32);
                }
                if (!x8.K0(str) && !x8.K0(strValueOf)) {
                    i14.u.b(str, strValueOf);
                }
                g0.INSTANCE.y(1104, 22);
            }
        }
        return Boolean.TRUE;
    }
}
