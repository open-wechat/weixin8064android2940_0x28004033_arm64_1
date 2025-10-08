package xr2;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import nt0.kc;
import r53.i3;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public final class c0 extends bv4.w implements e10.q {

    /* renamed from: d */
    public final String f427230d = "ForceNotifyReport";

    public void aa(String str, int i16, long j16) {
        yr2.j jVar = new yr2.j();
        jVar.field_ForcePushId = str;
        if (zr2.a.f447209d.get(jVar, new String[0])) {
            da(str, (jVar.field_CreateTime / 1000) + jVar.field_UserName, i16, j16);
        }
    }

    public void da(String str, String sessionId, int i16, long j16) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        try {
            kotlin.jvm.internal.o.d(str);
            int i17 = 0;
            String strR = wk5.i0.r(str, "@wxcontact", "", false);
            i8 i8VarB6 = ((u1) ((i3) j1.s(i3.class))).Ka().b6(strR);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[6];
            objArr[0] = strR;
            objArr[1] = Integer.valueOf(i16);
            objArr[2] = Long.valueOf(i8VarB6.getCreateTime() / 1000);
            if (!i8VarB6.Y2() && !i8VarB6.R2()) {
                i17 = i8VarB6.J0() == 1 ? 1 : 2;
            }
            objArr[3] = Integer.valueOf(i17);
            objArr[4] = sessionId;
            objArr[5] = Long.valueOf(j16);
            g0Var.c(16505, objArr);
        } catch (Exception e16) {
            m2.e(this.f427230d, "[_16505] " + e16, null);
        }
    }

    public void fa(String str, int i16, long j16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16506, str, Integer.valueOf(i16), Long.valueOf(j16));
    }

    public void ga(String str, int i16, int i17, String forcePushId, boolean z16, String str2) {
        kotlin.jvm.internal.o.g(forcePushId, "forcePushId");
        int i18 = z16 ? 1 : !com.tencent.mm.app.x.INSTANCE.f51246n ? 2 : 3;
        long jC = kc.c() / 1000;
        String str3 = str2 == null ? "" : str2;
        m2.j(this.f427230d, "report16507 toUsername=" + str + ", noticeState=" + i16 + ", receiveTime=" + jC + ", msgType=" + i17 + ", forcePushId=" + forcePushId + ", receiveState=" + i18 + ", chnlExtra=" + str2, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16507, str, Integer.valueOf(i16), Long.valueOf(jC), Integer.valueOf(i17), forcePushId, Integer.valueOf(i18), wk5.i0.r(str3, ",", ";", false));
    }

    public void ma(int i16, int i17, String username, int i18, String forcePushId) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(forcePushId, "forcePushId");
        long jC = kc.c() / 1000;
        m2.j(this.f427230d, "report22430 actionTimeMs=" + jC + " actType=" + i16 + " msgType=" + i17 + " username=" + username + " msgCount=" + i18 + " forcePushId=" + forcePushId, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22430, Long.valueOf(jC), Integer.valueOf(i16), Integer.valueOf(i17), username, Integer.valueOf(i18), forcePushId);
    }
}
