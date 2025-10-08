package u34;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z5;
import nt0.n8;

/* loaded from: classes15.dex */
public class e0 extends r34.g {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f369594d;

    public e0(f0 f0Var) {
        this.f369594d = f0Var;
    }

    @Override // r34.h
    public void R3(int i16, int i17, boolean z16) {
        f0 f0Var = this.f369594d;
        if (z16) {
            f0Var.f369604p = 0;
            f0Var.f369612x.a("");
            return;
        }
        if (i17 > f0Var.f369602n) {
            f0Var.f369602n = i17;
            if (f0Var.f369597f >= 3) {
                f0Var.f369612x.d(311);
            }
            f0Var.g();
        }
        if (f0Var.f369604p == i16) {
            return;
        }
        f0Var.f369604p = i16;
        String strJ = f0Var.j();
        if (!f0Var.f369598g && strJ == null) {
            f0Var.f369598g = true;
            int i18 = f0Var.f369600i;
            long j16 = f0Var.f369601m;
            String str = f0Var.f369599h;
            n8.e().g(new v34.c(i18, j16, str, f0Var.l(str)));
            l.fa().f369680j++;
            l.fa().f369681k++;
        }
        f0Var.f369612x.a(strJ);
        z5.b(a3.f181960a, R.string.f49081jq1);
    }
}
