package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.MMActivity;
import com.tencent.wxmm.v2helper;

@tw4.a(3)
/* loaded from: classes7.dex */
public class ShareToFacebookRedirectUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f69344n = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f69345e;

    /* renamed from: f, reason: collision with root package name */
    public String f69346f;

    /* renamed from: g, reason: collision with root package name */
    public String f69347g;

    /* renamed from: h, reason: collision with root package name */
    public String f69348h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.ui.mmfb.sdk.l f69349i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f69350m;

    public final void K6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToFacebookRedirectUI", "doSend", null);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this);
        r1Var.t(this.f69345e);
        String str = this.f69347g;
        com.tencent.mm.ui.widget.dialog.f0 f0Var = r1Var.f198587a;
        f0Var.f198396b.f198334r = str;
        r1Var.h(this.f69346f);
        f0Var.f198396b.f198320d = getString(R.string.f46328sp);
        r1Var.m(R.string.f46530yg);
        r1Var.b(new dh(this, r1Var));
        r1Var.o();
    }

    public final void L6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToFacebookRedirectUI", "refreshFacebookToken", null);
        long jR1 = com.tencent.mm.sdk.platformtools.x8.r1((Long) rg0.j1.u().d().l(65831, null));
        String str = (String) rg0.j1.u().d().l(65830, null);
        if (str == null) {
            str = "";
        }
        if (System.currentTimeMillis() - jR1 <= 86400000 || str.length() <= 0) {
            K6();
            return;
        }
        com.tencent.mm.ui.mmfb.sdk.l lVar = new com.tencent.mm.ui.mmfb.sdk.l();
        this.f69349i = lVar;
        lVar.g(str);
        new vz0.i0(this.f69349i, new bh(this)).c();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = Boolean.valueOf(intent == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToFacebookRedirectUI", "onActivityResult, requestCode:%d, resultCode:%d, data==null:%b", objArr);
        if (i16 == 0 && i17 == -1 && intent != null) {
            boolean booleanExtra = intent.getBooleanExtra("bind_facebook_succ", false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToFacebookRedirectUI", "bind facebooksucc %b", Boolean.valueOf(booleanExtra));
            if (booleanExtra) {
                L6();
                K6();
                return;
            }
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws ClassNotFoundException {
        super.onCreate(bundle);
        rg0.j1.d().a(v2helper.EMethodSetSendToNetworkOff, this);
        this.f69345e = getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        this.f69346f = getIntent().getStringExtra("digest");
        this.f69347g = getIntent().getStringExtra("img");
        String stringExtra = getIntent().getStringExtra("link");
        this.f69348h = stringExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToFacebookRedirectUI", "title %s, digest:%s, img:%s, link:%s", this.f69345e, this.f69346f, this.f69347g, stringExtra);
        if (nt0.w1.v()) {
            L6();
            K6();
        } else {
            Intent intent = new Intent(this, (Class<?>) MMFBAuthUI.class);
            intent.putExtra("is_force_unbind", true);
            startActivityForResult(intent, 0);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.d().s(v2helper.EMethodSetSendToNetworkOff, this);
        com.tencent.mm.ui.mmfb.sdk.l lVar = this.f69349i;
        if (lVar != null) {
            lVar.c(this);
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareToFacebookRedirectUI", "type:%d, code:%d, msg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        hideVKB();
        this.f69350m.dismiss();
        if (i16 == 4 && i17 == -68) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                str = "error";
            }
            tw4.e1.t(getContext(), str, getString(R.string.f46545yv), new eh(this), null);
            return;
        }
        if (i16 == 0 && i17 == 0) {
            String string = getString(R.string.j3v);
            if (!isFinishing()) {
                co.a.makeText(this, string, 0).show();
            }
            finish();
            return;
        }
        tw4.e1.t(getContext(), "err(" + i17 + "," + i16 + ")", getString(R.string.f46545yv), new ah(this), null);
    }
}
