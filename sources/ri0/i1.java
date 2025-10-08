package ri0;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public final class i1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f346170d;

    public i1(j1 j1Var) {
        this.f346170d = j1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        j1 j1Var = this.f346170d;
        di5.l lVar = j1Var.N;
        if (lVar != null) {
        }
        j1Var.M = 0;
        return true;
    }
}
