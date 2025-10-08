package aw0;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c1 f9689d;

    public b1(c1 c1Var) {
        this.f9689d = c1Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        c1 c1Var = this.f9689d;
        u0 u0Var = c1Var.f9705a;
        u0Var.f10000q = false;
        u0Var.f9997n.p(104);
        c1Var.f9705a.f9997n.f9973j = x8.i1();
        c1Var.f9705a.f9997n.f9974k = x8.i1();
        t2 t2Var = c1Var.f9705a.f9997n;
        t2Var.f9967d = 0;
        t2Var.U = 1800;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s summersafecdn MM_ERR_GET_AESKEY_FAILED doScene again enableHitcheck[%b], ret[%b] new createtime:%d", c1Var.f9705a.Q(), Boolean.valueOf(c1Var.f9705a.f10000q), Boolean.valueOf(b3.R(t2Var)), Long.valueOf(c1Var.f9705a.f9997n.f9973j));
        u0 u0Var2 = c1Var.f9705a;
        u0Var2.doScene(u0Var2.dispatcher(), c1Var.f9705a.f9990d);
    }
}
