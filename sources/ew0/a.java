package ew0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class a implements ho4.f {

    /* renamed from: d */
    public final /* synthetic */ c f224299d;

    public a(c cVar) {
        this.f224299d = cVar;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        m2.j("MicroMsg.MSP.AudioTrackAudioPlayer", "onPause: canDuck " + z16, null);
        if (z16) {
            return;
        }
        this.f224299d.f224301a.invoke();
    }

    @Override // ho4.f
    public void onResume() {
        m2.j("MicroMsg.MSP.AudioTrackAudioPlayer", "onResume: ", null);
        this.f224299d.a(false);
    }

    @Override // ho4.f
    public void onStop() {
        m2.j("MicroMsg.MSP.AudioTrackAudioPlayer", "onStop: ", null);
        this.f224299d.f224301a.invoke();
    }
}
