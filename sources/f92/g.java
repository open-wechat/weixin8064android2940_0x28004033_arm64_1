package f92;

import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;

/* loaded from: classes14.dex */
public final class g implements ab2.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f227506a;

    public g(i iVar) {
        this.f227506a = iVar;
    }

    @Override // ab2.c
    public void a() {
        RipperAnimateView waveView = this.f227506a.getWaveView();
        if (waveView != null) {
            int i16 = RipperAnimateView.f105836o;
            waveView.e(false);
        }
    }

    @Override // ab2.c
    public void b() {
        RipperAnimateView waveView = this.f227506a.getWaveView();
        if (waveView != null) {
            waveView.d();
        }
    }

    @Override // ab2.c
    public boolean c() {
        RipperAnimateView waveView = this.f227506a.getWaveView();
        return waveView != null && waveView.c();
    }
}
