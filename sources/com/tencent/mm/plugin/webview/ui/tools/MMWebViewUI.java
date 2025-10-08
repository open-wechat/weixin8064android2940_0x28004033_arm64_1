package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;
import com.tencent.mm.ui.oj;

/* loaded from: classes6.dex */
public class MMWebViewUI extends WebViewUI {
    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean a7() {
        return getClass().equals(MMWebViewUI.class) && !getIntent().getBooleanExtra("disable_minimize", false);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMFragmentActivity
    public boolean convertActivityFromTranslucent() {
        return (oj.s0() && oj.y()) ? getIntent().getBooleanExtra("convertActivityFromTranslucent", false) : getIntent().getBooleanExtra("convertActivityFromTranslucent", true);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean e8() {
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}
