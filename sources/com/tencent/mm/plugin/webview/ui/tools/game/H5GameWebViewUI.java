package com.tencent.mm.plugin.webview.ui.tools.game;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.permission.v;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import kk4.r0;
import tw4.a;

@a(19)
/* loaded from: classes6.dex */
public class H5GameWebViewUI extends GameWebViewUI {
    public static final String K3 = "http://" + w9.a(R.string.fxy) + "/cgi-bin/h5/static/gameloading/index.html";
    public int J3;

    @Override // com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean a7() {
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI, com.tencent.mm.plugin.webview.ui.tools.game.GameBaseWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j("MicroMsg.H5GameWebViewUI", "onCreate", null);
        this.L = false;
        this.J3 = this.B;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        m2.j("MicroMsg.H5GameWebViewUI", "onNewIntent", null);
        super.onNewIntent(intent);
        boolean booleanExtra = getIntent().getBooleanExtra("show_full_screen", false);
        setIntent(intent);
        String stringExtra = intent.getStringExtra("rawUrl");
        if (this.K.equals(stringExtra)) {
            return;
        }
        if (stringExtra.startsWith(K3)) {
            this.K = stringExtra;
        }
        if (t7().equals(stringExtra)) {
            this.B = this.J3;
            getIntent().putExtra("show_full_screen", booleanExtra);
            L7();
            return;
        }
        this.B = getIntent().getIntExtra("screen_orientation", -1);
        v vVar = this.f173794t1;
        if (vVar == null) {
            this.f173794t1 = new v(new r0(this));
        } else {
            vVar.g(stringExtra, null, null);
        }
        this.f173794t1.h((JsapiPermissionWrapper) getIntent().getParcelableExtra("hardcode_jspermission"), (GeneralControlWrapper) getIntent().getParcelableExtra("hardcode_general_ctrl"));
        this.f173760g.loadUrl("about:blank");
        this.C1.j(intent);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI, com.tencent.mm.plugin.webview.ui.tools.game.GameBaseWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        setMMOrientation();
        super.onResume();
    }
}
