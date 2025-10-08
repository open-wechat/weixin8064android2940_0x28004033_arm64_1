package va2;

import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;

/* loaded from: classes14.dex */
public final class b0 implements ab2.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f380545a;

    public b0(d0 d0Var) {
        this.f380545a = d0Var;
    }

    @Override // ab2.c
    public void a() {
        RipperAnimateView ripperAnimateView = this.f380545a.f380556u;
        if (ripperAnimateView != null) {
            int i16 = RipperAnimateView.f105836o;
            ripperAnimateView.e(false);
        }
    }

    @Override // ab2.c
    public void b() {
        RipperAnimateView ripperAnimateView = this.f380545a.f380556u;
        if (ripperAnimateView != null) {
            ripperAnimateView.d();
        }
    }

    @Override // ab2.c
    public boolean c() {
        RipperAnimateView ripperAnimateView = this.f380545a.f380556u;
        return ripperAnimateView != null && ripperAnimateView.c();
    }
}
