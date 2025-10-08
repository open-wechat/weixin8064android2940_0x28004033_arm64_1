package ra0;

import com.tencent.mm.sdk.platformtools.m2;
import vj.f8;

/* loaded from: classes14.dex */
public final class h implements ho4.f {

    /* renamed from: d */
    public final /* synthetic */ i f343682d;

    public h(i iVar) {
        this.f343682d = iVar;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        f8 f8Var;
        StringBuilder sb6 = new StringBuilder("appId: ");
        i iVar = this.f343682d;
        sb6.append(iVar.f343688f);
        sb6.append(", onPause, loss audio focus");
        m2.j("MicroMsg.TingAudioRecorder", sb6.toString(), null);
        e eVar = iVar.f343687e;
        if (eVar != null && (f8Var = ((j) eVar).f343692a.f343704m) != null) {
            f8Var.a();
        }
        iVar.a();
    }

    @Override // ho4.f
    public void onResume() {
        m2.j("MicroMsg.TingAudioRecorder", "appId: " + this.f343682d.f343688f + ", onResume, gain audio focus", null);
    }

    @Override // ho4.f
    public void onStop() {
        f8 f8Var;
        StringBuilder sb6 = new StringBuilder("appId: ");
        i iVar = this.f343682d;
        sb6.append(iVar.f343688f);
        sb6.append(", onStop, loss audio focus");
        m2.j("MicroMsg.TingAudioRecorder", sb6.toString(), null);
        e eVar = iVar.f343687e;
        if (eVar != null && (f8Var = ((j) eVar).f343692a.f343704m) != null) {
            f8Var.a();
        }
        iVar.a();
    }
}
