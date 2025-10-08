package cv;

import yt.h3;

/* loaded from: classes12.dex */
public final class a1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f206167d;

    public a1(String str) {
        this.f206167d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.mm.biz.c0 c0VarC;
        if (l1.f206257b) {
            l1.f206257b = false;
            l1.f206258c = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterInstantsHelper", "killFlutterInstants from = " + this.f206167d, null);
            av.a2 a2Var = (av.a2) ((h3) bv4.n0.c(h3.class));
            kotlinx.coroutines.l.d(a2Var.f9373e, null, null, new av.i1(a2Var, null), 3, null);
            if (!w0.f206343a.j() || (c0VarC = a3.f206169a.c()) == null) {
                return;
            }
            c0VarC.H(false, z0.f206375a);
        }
    }
}
