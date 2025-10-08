package va2;

import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;

/* loaded from: classes14.dex */
public final class j0 implements ab2.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f380581a;

    public j0(k0 k0Var) {
        this.f380581a = k0Var;
    }

    @Override // ab2.c
    public void a() {
        RipperAnimateView ripperAnimateView = this.f380581a.K;
        if (ripperAnimateView != null) {
            int i16 = RipperAnimateView.f105836o;
            ripperAnimateView.e(false);
        }
    }

    @Override // ab2.c
    public void b() {
        RipperAnimateView ripperAnimateView = this.f380581a.K;
        if (ripperAnimateView != null) {
            ripperAnimateView.d();
        }
    }

    @Override // ab2.c
    public boolean c() {
        RipperAnimateView ripperAnimateView = this.f380581a.K;
        return ripperAnimateView != null && ripperAnimateView.c();
    }
}
