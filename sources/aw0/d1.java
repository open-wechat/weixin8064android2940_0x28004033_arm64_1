package aw0;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class d1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e1 f9717d;

    public d1(e1 e1Var) {
        this.f9717d = e1Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        e1 e1Var = this.f9717d;
        u0 u0Var = e1Var.f9733b.f9746d;
        u0Var.f10000q = false;
        u0Var.f9997n.p(104);
        e1Var.f9733b.f9746d.f9997n.f9973j = x8.i1();
        e1Var.f9733b.f9746d.f9997n.f9974k = x8.i1();
        t2 t2Var = e1Var.f9733b.f9746d.f9997n;
        t2Var.f9967d = 0;
        t2Var.U = 1800;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s summersafecdn MM_ERR_GET_AESKEY_FAILED doScene again enableHitcheck[%b], ret[%b] new createtime:%d", e1Var.f9733b.f9746d.Q(), Boolean.valueOf(e1Var.f9733b.f9746d.f10000q), Boolean.valueOf(b3.R(t2Var)), Long.valueOf(e1Var.f9733b.f9746d.f9997n.f9973j));
        u0 u0Var2 = e1Var.f9733b.f9746d;
        u0Var2.doScene(u0Var2.dispatcher(), e1Var.f9733b.f9746d.f9990d);
    }
}
