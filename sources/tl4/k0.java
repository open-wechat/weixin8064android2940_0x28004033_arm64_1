package tl4;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class k0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f365659d;

    public k0(n0 n0Var) {
        this.f365659d = n0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        n0 n0Var = this.f365659d;
        if (-1 == n0Var.f365675i) {
            return false;
        }
        n0Var.a();
        return true;
    }
}
