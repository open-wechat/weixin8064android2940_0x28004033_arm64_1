package u34;

import com.tencent.mm.sdk.platformtools.d4;
import nt0.n8;

/* loaded from: classes11.dex */
public class b0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f369587d;

    public b0(f0 f0Var) {
        this.f369587d = f0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        f0 f0Var = this.f369587d;
        int i16 = f0Var.f369600i;
        long j16 = f0Var.f369601m;
        String str = f0Var.f369599h;
        n8.e().g(new v34.d(i16, j16, 1, str, f0Var.l(str)));
        return true;
    }
}
