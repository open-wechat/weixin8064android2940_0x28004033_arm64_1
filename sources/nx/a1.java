package nx;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.w6;
import nt0.x1;
import nt0.x7;
import ox.h2;
import ox.i2;
import ox.j2;

@cv4.b
/* loaded from: classes.dex */
public final class a1 extends bv4.w implements j2 {
    public i2 aa(String username, String str) {
        kotlin.jvm.internal.o.g(username, "username");
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        String strD = x1.d(username, str);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(username);
        String strD2 = q0VarQ0 != null ? q0VarQ0.d() : null;
        i2 i2Var = new i2(strD, strD2);
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ecs_sync_avatar_when_null_android, 0);
        m2.j("MicroMsg.MMEcsUserInfoService", "hy: got ecs user info " + i2Var + ", and autosync config is " + iSa, null);
        if (strD2 == null) {
            bv4.m mVarC = bv4.n0.c(h2.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            h2.a8((h2) mVarC, "EcsUserInfoErrReport", 0, null, 4, null);
            if (iSa == 1) {
                m2.s("MicroMsg.MMEcsUserInfoService", "hy: no userinfo. will trigger update sync contact", null);
                ((w6) x7.a()).a(username, "", z0.f315002a);
            }
        }
        return i2Var;
    }
}
