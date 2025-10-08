package gq2;

import android.os.Build;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class i1 implements dq2.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j1 f255397a;

    public i1(j1 j1Var) {
        this.f255397a = j1Var;
    }

    @Override // dq2.b
    public final void a(dq2.c cVar) {
        m2.j("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "authentication result: %s", Integer.valueOf(cVar.f215465a));
        int i16 = cVar.f215465a;
        j1 j1Var = this.f255397a;
        if (i16 == 0) {
            m2.j("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "identify success", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 40);
            j1Var.C3(new o0(cVar.f215469e, cVar.f215470f));
            return;
        }
        if (i16 == 2005) {
            i14.n.g(1000, -1000223, i16, "fingerprint error");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 39);
            j1Var.B3(new v0(j1Var.getString(R.string.jiz)));
            return;
        }
        if (i16 == 2007) {
            String string = (Build.VERSION.SDK_INT == 27 && kotlin.jvm.internal.o.b("Xiaomi", Build.MANUFACTURER)) ? j1Var.getString(R.string.aiw) : j1Var.getString(R.string.jiv);
            i14.n.g(1000, -1000223, cVar.f215465a, "fingerprint error");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 39);
            j1Var.B3(new v0(string));
            return;
        }
        if (i16 == 10308) {
            i14.n.g(6, -1000223, -1, "too many trial");
            j1Var.B3(new w0(j1Var.getString(R.string.jiy), j1Var.getString(R.string.jix)));
            return;
        }
        if (i16 == 2009) {
            m2.j("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "hy: on error: %d", Integer.valueOf(i16));
            i14.n.g(1000, -1000223, cVar.f215465a, "fingerprint error");
            i14.n.a(3, 2);
            j1Var.B3(new v0(j1Var.getString(R.string.jiv)));
            return;
        }
        if (i16 != 2010) {
            switch (i16) {
                case 2000:
                case 2001:
                    break;
                case 2002:
                    m2.j("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "identify FingerPrintConst.RESULT_NO_MATCH", null);
                    break;
                default:
                    j1Var.B3(new v0(j1Var.getString(R.string.jiv)));
                    break;
            }
            return;
        }
        m2.j("MicroMsg.WalletOpenTouchPayAfterPayFinishUIC", "identify timeout", null);
        j1Var.C3(new q0(cVar.f215465a));
    }
}
