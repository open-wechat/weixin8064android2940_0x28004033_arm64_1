package com.tencent.mm.modelimage;

import wq4.kh6;
import wq4.oh5;

/* loaded from: classes7.dex */
public class k1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ dm.g f66960d;

    /* renamed from: e */
    public final /* synthetic */ n1 f66961e;

    public k1(n1 n1Var, dm.g gVar) {
        this.f66961e = n1Var;
        this.f66960d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        n1 n1Var = this.f66961e;
        r1 r1Var = n1Var.f66997d;
        r1Var.f67060q = false;
        r1Var.f67069z = 0L;
        e0 e0VarQ = r1Var.Q();
        e0VarQ.f66893r = 0;
        e0VarQ.H = true;
        r1 r1Var2 = n1Var.f66997d;
        r1Var2.f67068y = hu0.x1.b("upimg", r1Var2.f67066w.getCreateTime(), r1Var2.f67066w.V0(), "" + r1Var2.f67066w.getMsgId() + "_" + r1Var2.f67054i + "_" + r1Var2.f67065v);
        boolean zV = n1Var.f66997d.V(e0VarQ, 0, 0L, 0, this.f66960d, null);
        kh6 kh6Var = (kh6) r1Var2.f67052g.f66620a.f66594a;
        if (kh6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(r1Var2.f67049d, "summersafecdn ERR_CDNCOM_SAFEPROTO_NOAESKEY doScene again but old req is null", null);
        } else {
            oh5 oh5Var = new oh5();
            oh5Var.f406577d = r1Var2.f67068y;
            oh5Var.f406578e = true;
            kh6Var.f403133d = oh5Var;
        }
        com.tencent.mm.sdk.platformtools.m2.j(r1Var2.f67049d, "summersafecdn ERR_CDNCOM_SAFEPROTO_NOAESKEY doScene again enableHitcheck[%b], ret[%b] new clientid[%s] createtime[%d]", Boolean.valueOf(r1Var2.f67060q), Boolean.valueOf(zV), r1Var2.f67068y, Long.valueOf(r1Var2.f67066w.getCreateTime()));
        r1Var2.doScene(r1Var2.dispatcher(), r1Var2.f67051f);
    }
}
