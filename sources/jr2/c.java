package jr2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class c implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f283138d;

    public c(e eVar) {
        this.f283138d = eVar;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        StringBuilder sb6 = new StringBuilder("lossAudioFocus ");
        e eVar = this.f283138d;
        sb6.append(eVar.hashCode());
        m2.j("MicroMsg.FlutterPlayerAudioFocusController", sb6.toString(), null);
        a aVar = (a) eVar.f283146a.get();
        if (aVar != null) {
            ((k0) aVar).f(true, true);
        }
    }

    @Override // ho4.f
    public void onResume() {
        StringBuilder sb6 = new StringBuilder("gainAudioFocus ");
        e eVar = this.f283138d;
        sb6.append(eVar.hashCode());
        m2.j("MicroMsg.FlutterPlayerAudioFocusController", sb6.toString(), null);
        a aVar = (a) eVar.f283146a.get();
        if (aVar != null) {
            ((k0) aVar).f(false, true);
        }
    }

    @Override // ho4.f
    public void onStop() {
        StringBuilder sb6 = new StringBuilder("onStop ");
        e eVar = this.f283138d;
        sb6.append(eVar.hashCode());
        m2.j("MicroMsg.FlutterPlayerAudioFocusController", sb6.toString(), null);
        a aVar = (a) eVar.f283146a.get();
        if (aVar != null) {
            k0 k0Var = (k0) aVar;
            m2.j(k0Var.f283171g, "pause", null);
            k0Var.f283179r = false;
            r0 r0Var = k0Var.f283175n;
            if (r0Var != null) {
                y64.b.h(r0Var, false, false, 1, null);
            }
        }
    }
}
