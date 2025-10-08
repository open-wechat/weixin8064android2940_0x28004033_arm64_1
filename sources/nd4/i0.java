package nd4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class i0 implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f310431d;

    public i0(m0 m0Var) {
        this.f310431d = m0Var;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        m2.j("MicroMsg.VoIP.VoIPAudioManager", "onAudioFocusChange onPause", null);
        this.f310431d.k(true);
    }

    @Override // ho4.f
    public void onResume() {
        m2.j("MicroMsg.VoIP.VoIPAudioManager", "onAudioFocusChange onResume " + js4.d.g() + js4.d.h(), null);
        boolean zH = js4.d.h();
        m0 m0Var = this.f310431d;
        if (zH) {
            m0Var.k(false);
        } else {
            m0Var.k(js4.d.g());
        }
    }

    @Override // ho4.f
    public void onStop() {
    }
}
