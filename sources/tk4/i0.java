package tk4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class i0 implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f365250d;

    public i0(z0 z0Var) {
        this.f365250d = z0Var;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        z0 z0Var = this.f365250d;
        m2.j(z0Var.x(), "onPause: loss focus", null);
        m71.e eVar = z0Var.f365315n;
        if (eVar != null) {
            eVar.setMute(true);
        }
    }

    @Override // ho4.f
    public void onResume() {
        z0 z0Var = this.f365250d;
        m2.j(z0Var.x(), "onResume: gain focus", null);
        m71.e eVar = z0Var.f365315n;
        if (eVar != null) {
            eVar.setMute(false);
        }
    }

    @Override // ho4.f
    public void onStop() {
        z0 z0Var = this.f365250d;
        m2.j(z0Var.x(), "onStop: loss focus", null);
        z0Var.z();
    }
}
