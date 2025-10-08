package com.tencent.mm.plugin.setting.ui.qrcode;

import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import bv4.n0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.app.p7;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMBaseActivity;
import hp3.g;
import nt0.z9;
import oq4.l;
import p53.q1;
import qo4.p1;
import qp3.a;
import qp3.b;
import qp3.c;
import qp3.d;
import rg0.j1;
import rt.a0;
import tw4.e1;
import vj.p;
import wq4.uj5;

/* loaded from: classes9.dex */
public class GetQRCodeInfoUI extends MMBaseActivity implements u0 {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f150722h = 0;

    /* renamed from: f, reason: collision with root package name */
    public ProgressDialog f150723f = null;

    /* renamed from: g, reason: collision with root package name */
    public q1 f150724g;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        ((p7) g.b()).r(new Intent(), this);
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.a8u);
        Uri data = getIntent().getData();
        if (data == null) {
            finish();
            return;
        }
        String host = data.getHost();
        boolean z16 = x8.f182599a;
        if (host == null) {
            host = "";
        }
        String scheme = data.getScheme();
        String str = scheme != null ? scheme : "";
        if (("http".equals(str) && w9.a(R.string.fyt).equals(host)) || ("weixin".equals(str) && "qr".equals(host))) {
            j1.d().g(new z9(new a(this), null));
        } else {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f150724g != null) {
            j1.d().d(this.f150724g);
        }
        j1.d().s(106, this);
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f150723f = e1.P(this, getString(R.string.f46545yv), getString(R.string.f45891fn), true, true, new b(this));
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Throwable {
        m2.j("MicroMsg.GetQRCodeInfoUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        ProgressDialog progressDialog = this.f150723f;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f150723f = null;
        }
        if (i16 == 4 && i17 == -2004) {
            e1.m(this, R.string.hpn, R.string.f46545yv, new c(this));
            return;
        }
        if (i16 != 0 || i17 != 0) {
            String strG = x8.G(str);
            if (x8.K0(strG)) {
                strG = getString(R.string.fdr, Integer.valueOf(i16), Integer.valueOf(i17));
            }
            e1.s(this, strG, getString(R.string.f46545yv), new d(this));
            return;
        }
        uj5 uj5VarK = ((q1) n1Var).K();
        String strG2 = yy0.j1.g(uj5VarK.f411670d);
        ((w) ((a0) n0.c(a0.class))).getClass();
        b1.da().s(strG2, yy0.j1.d(uj5VarK.f411675i));
        Intent intent = new Intent();
        ((f7) ((p1) n0.c(p1.class))).getClass();
        p.a(intent, uj5VarK, 30);
        if ((strG2 == null ? "" : strG2).length() > 0) {
            if ((uj5VarK.f411680q & 8) > 0) {
                g0.INSTANCE.kvStat(10298, strG2 + ",30");
            }
            l.m(this, Scopes.PROFILE, ".ui.ContactInfoUI", 1);
        }
    }
}
