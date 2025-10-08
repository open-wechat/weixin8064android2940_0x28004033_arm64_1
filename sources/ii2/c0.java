package ii2;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.Map;
import nt0.w1;
import r53.a4;
import rg0.j1;

/* loaded from: classes.dex */
public final class c0 implements a4 {
    @Override // r53.a4
    public q0 B6(String str, Map values, p0 p26) {
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(p26, "p2");
        if (kotlin.jvm.internal.o.b(str, "finderuserreinit")) {
            g0.INSTANCE.B(1279L, 25L, 1L);
            int iR = j1.u().d().r(y2.USERINFO_FINDER_USER_VERSION_INT_SYNC, 0);
            int iD1 = x8.D1((String) values.get(".sysmsg.userver"), 0);
            String str2 = (String) values.get(".sysmsg.username");
            int iD12 = x8.D1((String) values.get(".sysmsg.usertype"), 0);
            boolean z16 = iD12 == 1 ? kotlin.jvm.internal.o.b(k12.b.f285577e.m0(), str2) : iD12 == 2 && kotlin.jvm.internal.o.b(w1.s(), str2);
            m2.j("Finder.ReInitSysMsgConsumer", "[consumeNewXml] subType=" + str + " userVersion=" + iD1 + " curUserVersion=" + iR + " username=" + str2 + " userType=" + iD12 + " isValid=" + z16, null);
            if (z16) {
                if (iD12 == 1) {
                    j1.u().d().x(y2.USERINFO_MY_FINDER_REINIT_USERNAME_STRING_SYNC, "");
                    j1.u().d().x(y2.USERINFO_FINDER_REINIT_USER_VERSION_INT_SYNC, 0);
                } else {
                    j1.u().d().x(y2.USERINFO_MY_FINDER_REINIT_USERNAME_STRING_SYNC, str2);
                    j1.u().d().x(y2.USERINFO_FINDER_REINIT_USER_VERSION_INT_SYNC, Integer.valueOf(iD1));
                }
                j1.u().d().x(y2.USERINFO_FINDER_USER_HARD_REINIT_INT_SYNC, 1);
            }
        }
        return null;
    }
}
