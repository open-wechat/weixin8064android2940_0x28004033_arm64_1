package w92;

import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;

/* loaded from: classes14.dex */
public final class m implements ab2.c {

    /* renamed from: a */
    public final /* synthetic */ o f389935a;

    public m(o oVar) {
        this.f389935a = oVar;
    }

    @Override // ab2.c
    public void a() {
        RipperAnimateView ripperAnimateView = this.f389935a.F;
        if (ripperAnimateView != null) {
            int i16 = RipperAnimateView.f105836o;
            ripperAnimateView.e(false);
        }
    }

    @Override // ab2.c
    public void b() {
        RipperAnimateView ripperAnimateView = this.f389935a.F;
        if (ripperAnimateView != null) {
            ripperAnimateView.d();
        }
    }

    @Override // ab2.c
    public boolean c() {
        RipperAnimateView ripperAnimateView = this.f389935a.F;
        return ripperAnimateView != null && ripperAnimateView.c();
    }
}
