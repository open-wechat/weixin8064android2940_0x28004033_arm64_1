package xf4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f423131d;

    public q1(r1 r1Var) {
        this.f423131d = r1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        r1 r1Var = this.f423131d;
        r1Var.animate().alpha(0.0f).setDuration(100L);
        l1 l1Var = r1Var.C.f170696g;
        if (l1Var != null) {
            m2.j("MicroMsg.WalletSuccPageAwardWidget", "onFinishScratchOrShake", null);
            int i16 = ((v1) l1Var).f423191a.f170707p.f231576n;
        }
    }
}
