package gq2;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class h1 implements z00.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j1 f255394a;

    public h1(j1 j1Var) {
        this.f255394a = j1Var;
    }

    @Override // z00.p
    public void a(int i16) {
    }

    @Override // z00.p
    public void b(ld5.c result) {
        kotlin.jvm.internal.o.g(result, "result");
        int i16 = result.f237616a;
        j1 j1Var = this.f255394a;
        if (i16 == 1006) {
            m2.e("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "hy: failed upload: model is null or necessary elements null", null);
            i14.n.g(4, -1000223, -1, "gen auth key failed: unexpected! generated but cannot get");
        } else if (i16 == 6) {
            i14.n.g(4, -1000223, -1, "gen auth key failed");
            if (!x8.K0(result.f237617b)) {
                String errMsg = result.f237617b;
                kotlin.jvm.internal.o.f(errMsg, "errMsg");
                if (wk5.i0.w(errMsg, "java.security.ProviderException", false)) {
                    j1Var.B3(new v0(j1Var.getString(R.string.aix)));
                    return;
                }
            }
            if (dd5.a.g() == 1 && !x8.K0(result.f237617b) && kotlin.jvm.internal.o.b(result.f237617b, "errmsg not specified")) {
                j1Var.B3(new v0(j1Var.getString(R.string.aiy)));
                return;
            }
        } else if (i16 == 1004) {
            m2.e("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "hy: update pay auth key failed. remove", null);
            i14.n.g(5, 4, result.f237616a, "upload auth key failed");
        } else if (i16 == 4 || i16 == 3) {
            m2.e("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "hy: gen auth key failed", null);
            i14.n.g(2, -1000223, -1, "gen ask failed");
        } else if (i16 == 1003) {
            m2.e("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "upload ask failed", null);
            i14.n.g(3, 4, result.f237616a, result.f237617b);
        } else {
            m2.e("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "unknown error when prepare auth key", null);
            i14.n.g(1000, -1000223, result.f237616a, result.f237617b);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 34);
        j1Var.B3(new v0(j1Var.getString(R.string.aiw)));
    }

    @Override // z00.p
    public void c(ld5.c result) {
        kotlin.jvm.internal.o.g(result, "result");
        this.f255394a.C3(m0.f255413a);
    }
}
