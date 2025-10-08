package aw0;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f9765d;

    public h1(i1 i1Var) {
        this.f9765d = i1Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        i1 i1Var = this.f9765d;
        i1Var.f9778b.f9798a.f10000q = false;
        i1Var.f9777a.p(104);
        i1Var.f9777a.f9973j = x8.i1();
        i1Var.f9777a.f9974k = x8.i1();
        t2 t2Var = i1Var.f9777a;
        t2Var.f9967d = 0;
        t2Var.U = 1800;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s summersafecdn MM_ERR_GET_AESKEY_FAILED doScene again enableHitcheck[%b], ret[%b] new createtime:%d", i1Var.f9778b.f9798a.Q(), Boolean.valueOf(i1Var.f9778b.f9798a.f10000q), Boolean.valueOf(b3.R(t2Var)), Long.valueOf(i1Var.f9777a.f9973j));
        u0 u0Var = i1Var.f9778b.f9798a;
        u0Var.doScene(u0Var.dispatcher(), i1Var.f9778b.f9798a.f9990d);
    }
}
