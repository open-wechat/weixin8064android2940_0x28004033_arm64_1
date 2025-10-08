package aw0;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f9801d;

    public k1(l1 l1Var) {
        this.f9801d = l1Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        l1 l1Var = this.f9801d;
        u0 u0Var = l1Var.f9810b.f9813d;
        u0Var.f10000q = false;
        u0Var.f9997n.p(104);
        l1Var.f9810b.f9813d.f9997n.f9973j = x8.i1();
        l1Var.f9810b.f9813d.f9997n.f9974k = x8.i1();
        t2 t2Var = l1Var.f9810b.f9813d.f9997n;
        t2Var.f9967d = 0;
        t2Var.U = 1800;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s summersafecdn MM_ERR_GET_AESKEY_FAILED doScene again enableHitcheck[%b], ret[%b] new createtime:%d", l1Var.f9810b.f9813d.Q(), Boolean.valueOf(l1Var.f9810b.f9813d.f10000q), Boolean.valueOf(b3.R(t2Var)), Long.valueOf(l1Var.f9810b.f9813d.f9997n.f9973j));
        u0 u0Var2 = l1Var.f9810b.f9813d;
        u0Var2.doScene(u0Var2.dispatcher(), l1Var.f9810b.f9813d.f9990d);
    }
}
