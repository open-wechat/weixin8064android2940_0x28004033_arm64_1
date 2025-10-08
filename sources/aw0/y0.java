package aw0;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f10036d;

    public y0(z0 z0Var) {
        this.f10036d = z0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        z0 z0Var = this.f10036d;
        u0 u0Var = z0Var.f10044a.f9676a;
        u0Var.f10000q = false;
        u0Var.f9997n.p(104);
        z0Var.f10044a.f9676a.f9997n.f9973j = x8.i1();
        z0Var.f10044a.f9676a.f9997n.f9974k = x8.i1();
        t2 t2Var = z0Var.f10044a.f9676a.f9997n;
        t2Var.f9967d = 0;
        t2Var.U = 1800;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s summersafecdn MM_ERR_GET_AESKEY_FAILED doScene again enableHitcheck[%b], ret[%b] new createtime:%d", z0Var.f10044a.f9676a.Q(), Boolean.valueOf(z0Var.f10044a.f9676a.f10000q), Boolean.valueOf(b3.R(t2Var)), Long.valueOf(z0Var.f10044a.f9676a.f9997n.f9973j));
        u0 u0Var2 = z0Var.f10044a.f9676a;
        u0Var2.doScene(u0Var2.dispatcher(), z0Var.f10044a.f9676a.f9990d);
    }
}
