package gq2;

import android.os.Build;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class h2 implements dq2.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i2 f255395a;

    public h2(i2 i2Var) {
        this.f255395a = i2Var;
    }

    @Override // dq2.b
    public final void a(dq2.c cVar) {
        m2.j("MicroMsg.WalletOpenTouchPayUIC", "authentication result: %s", Integer.valueOf(cVar.f215465a));
        int i16 = cVar.f215465a;
        i2 i2Var = this.f255395a;
        if (i16 == 0) {
            m2.j("MicroMsg.WalletOpenTouchPayUIC", "identify success", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 40);
            i2Var.C3(new o1(cVar.f215469e, cVar.f215470f));
            return;
        }
        if (i16 == 2005) {
            i14.n.g(1000, -1000223, i16, "fingerprint error");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 39);
            i2Var.B3(new v1(i2Var.getString(R.string.jiz)));
            return;
        }
        if (i16 == 2007) {
            String string = (Build.VERSION.SDK_INT == 27 && kotlin.jvm.internal.o.b("Xiaomi", Build.MANUFACTURER)) ? i2Var.getString(R.string.aiw) : i2Var.getString(R.string.jiv);
            i14.n.g(1000, -1000223, cVar.f215465a, "fingerprint error");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 39);
            i2Var.B3(new v1(string));
            return;
        }
        if (i16 == 10308) {
            i14.n.g(6, -1000223, -1, "too many trial");
            i2Var.B3(new w1(i2Var.getString(R.string.jiy), i2Var.getString(R.string.jix)));
            return;
        }
        if (i16 == 2009) {
            m2.j("MicroMsg.WalletOpenTouchPayUIC", "hy: on error: %d", Integer.valueOf(i16));
            i14.n.g(1000, -1000223, cVar.f215465a, "fingerprint error");
            i14.n.a(3, 2);
            i2Var.B3(new v1(i2Var.getString(R.string.jiv)));
            return;
        }
        if (i16 != 2010) {
            switch (i16) {
                case 2000:
                case 2001:
                    break;
                case 2002:
                    m2.j("MicroMsg.WalletOpenTouchPayUIC", "identify FingerPrintConst.RESULT_NO_MATCH", null);
                    break;
                default:
                    i2Var.B3(new v1(i2Var.getString(R.string.jiv)));
                    break;
            }
            return;
        }
        m2.j("MicroMsg.WalletOpenTouchPayUIC", "identify timeout", null);
        i2Var.C3(new q1(cVar.f215465a));
    }
}
