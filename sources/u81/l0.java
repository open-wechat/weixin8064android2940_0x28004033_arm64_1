package u81;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes8.dex */
public final class l0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f371381d;

    public l0(c1 c1Var) {
        this.f371381d = c1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        c1 c1Var = this.f371381d;
        if (c1Var.f371325j) {
            return false;
        }
        ((t81.g) c1Var.f371317b).e(false);
        return true;
    }
}
