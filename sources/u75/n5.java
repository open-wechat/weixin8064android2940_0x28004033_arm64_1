package u75;

/* loaded from: classes13.dex */
public final class n5 implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o6 f371065d;

    public n5(o6 o6Var) {
        this.f371065d = o6Var;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "onAudioFocusChange onPause", null);
        this.f371065d.f(true);
    }

    @Override // ho4.f
    public void onResume() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "onAudioFocusChange onResume", null);
        boolean zH = js4.d.h();
        o6 o6Var = this.f371065d;
        if (zH) {
            o6Var.f(false);
        } else {
            o6Var.f(js4.d.g());
        }
    }

    @Override // ho4.f
    public void onStop() {
    }
}
