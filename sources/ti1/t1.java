package ti1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import nt0.n8;
import nt0.w1;
import r53.h4;
import wq4.ee4;

/* loaded from: classes7.dex */
public class t1 implements h4 {
    @Override // r53.h4
    public void i(com.tencent.mm.protobuf.f fVar) {
        ee4 ee4Var = (ee4) fVar;
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.da();
        ho.l.p(ee4Var.E);
        n8.b().b(ee4Var.f398138v);
        Boolean boolValueOf = Boolean.valueOf(r4.H("updateNotificationShowDetail_" + rg0.m.i()).getBoolean("notification_show_detail", false));
        Boolean boolValueOf2 = Boolean.valueOf(w1.f() == 0);
        if (boolValueOf.booleanValue() || boolValueOf2.booleanValue()) {
            boolean z16 = (ee4Var.f398129m & 2048) != 0;
            m2.j("MicroMsg.UserInfoSyncCallbackImpl", "afterSyncDoCmd isTipsClose:%s, Status:%s, uploaded:%s, exDevice:%s", Boolean.valueOf(z16), Integer.valueOf(ee4Var.f398129m), boolValueOf, boolValueOf2);
            ho.l.k(!z16);
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).Ka("" + ee4Var.K);
    }

    @Override // r53.h4
    public /* bridge */ /* synthetic */ void u0(com.tencent.mm.protobuf.f fVar) {
    }
}
