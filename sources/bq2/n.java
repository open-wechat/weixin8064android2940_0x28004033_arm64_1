package bq2;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdAuthUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import cq2.e1;
import cq2.j2;
import cq2.s1;
import rg0.j1;
import vn.v1;

/* loaded from: classes10.dex */
public abstract class n {

    /* renamed from: a */
    public final fq2.a f17388a;

    /* renamed from: b */
    public final s1 f17389b;

    /* renamed from: c */
    public final Bundle f17390c;

    /* renamed from: d */
    public final WalletFaceIdAuthUI f17391d;

    /* renamed from: e */
    public String f17392e;

    public n(WalletFaceIdAuthUI walletFaceIdAuthUI) {
        this.f17391d = walletFaceIdAuthUI;
        this.f17390c = walletFaceIdAuthUI.f128787g == 0 ? walletFaceIdAuthUI.getProcess().f200444c : walletFaceIdAuthUI.getIntent().getExtras();
        this.f17389b = new s1();
        this.f17388a = (fq2.a) j1.s(fq2.a.class);
    }

    public void a() {
        m2.j("MicroMsg.WalletFaceIdAuthUI", "do face id auth", null);
        e1 e1Var = (e1) n0.c(e1.class);
        Bundle bundle = new Bundle();
        bundle.putInt("face_auth_scene", 0);
        ((j2) e1Var).aa(this.f17391d, new m(this), bundle);
    }

    public abstract void b();

    public abstract int c();

    public abstract boolean d();

    public abstract void e();

    public void f() {
        WalletFaceIdAuthUI walletFaceIdAuthUI = this.f17391d;
        fq2.a aVar = this.f17388a;
        if (aVar == null) {
            m2.s("MicroMsg.WalletFaceIdAuthUI", "no mgr", null);
            walletFaceIdAuthUI.L6(walletFaceIdAuthUI.getString(R.string.c8v));
            return;
        }
        boolean zI6 = aVar.i6();
        boolean zL0 = aVar.l0();
        boolean z16 = v1.f384938f.f384979a != 1;
        Bundle bundle = this.f17390c;
        if (!zI6 || !zL0 || z16 || bundle == null) {
            Object[] objArr = new Object[4];
            objArr[0] = Boolean.valueOf(zI6);
            objArr[1] = Boolean.valueOf(zL0);
            objArr[2] = Boolean.valueOf(z16);
            objArr[3] = Boolean.valueOf(bundle == null);
            m2.s("MicroMsg.WalletFaceIdAuthUI", "support: %s, enrolled: %s, forceClose: %s, data: %s", objArr);
            walletFaceIdAuthUI.L6(walletFaceIdAuthUI.getString(R.string.c8v));
            return;
        }
        String string = bundle.getString("pwd");
        this.f17392e = string;
        if (x8.K0(string)) {
            m2.s("MicroMsg.WalletFaceIdAuthUI", "no pwd", null);
            walletFaceIdAuthUI.L6(walletFaceIdAuthUI.getString(R.string.c8v));
        } else {
            qd5.m.c().b();
            b();
        }
    }

    public abstract void g();

    public abstract void h();

    public abstract boolean i(int i16, int i17, String str, n1 n1Var);
}
