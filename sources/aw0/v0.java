package aw0;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f10020d;

    public v0(w0 w0Var) {
        this.f10020d = w0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        w0 w0Var = this.f10020d;
        u0 u0Var = w0Var.f10023a;
        u0Var.f10000q = false;
        u0Var.f9997n.p(104);
        w0Var.f10023a.f9997n.f9973j = x8.i1();
        w0Var.f10023a.f9997n.f9974k = x8.i1();
        t2 t2Var = w0Var.f10023a.f9997n;
        t2Var.f9967d = 0;
        t2Var.U = 1800;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s summersafecdn MM_ERR_GET_AESKEY_FAILED doScene again enableHitcheck[%b], ret[%b] new createtime:%d", w0Var.f10023a.Q(), Boolean.valueOf(w0Var.f10023a.f10000q), Boolean.valueOf(b3.R(t2Var)), Long.valueOf(w0Var.f10023a.f9997n.f9973j));
        u0 u0Var2 = w0Var.f10023a;
        u0Var2.doScene(u0Var2.dispatcher(), w0Var.f10023a.f9990d);
    }
}
