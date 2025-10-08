package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class o6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q6 f189812d;

    public o6(q6 q6Var) {
        this.f189812d = q6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q6 q6Var = this.f189812d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(q6Var.f190064d.f190189m) || com.tencent.mm.sdk.platformtools.x8.K0(q6Var.f190064d.f190190n)) {
            t6.a(q6Var.f190064d);
            return;
        }
        zi4.f fVar = new zi4.f(q6Var.f190064d.f190178b);
        fVar.f445103b = "mmdownloadapp_rQ8fhvGmzxUTY19Pce";
        ((yi4.l) ((zi4.g) bv4.n0.c(zi4.g.class))).aa(fVar, null);
    }
}
