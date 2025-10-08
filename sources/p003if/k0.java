package p003if;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f269702d;

    public k0(l0 l0Var) {
        this.f269702d = l0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        l0 l0Var = this.f269702d;
        if (l0Var.f269704a.K1.get()) {
            return;
        }
        f fVar = l0Var.f269704a;
        if (fVar.f269646h != null) {
            m2.j(fVar.B(), "setSurface mSurface", null);
            fVar.f269646h.setSurface(fVar.f269645g);
            if (fVar.f269646h.isPlaying()) {
                return;
            }
            fVar.K(false, true);
        }
    }
}
