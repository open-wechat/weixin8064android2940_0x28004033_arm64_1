package com.tencent.mm.plugin.webview.ui.tools;

import android.R;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.widget.MovingImageButton;

@tw4.a(3)
/* loaded from: classes6.dex */
public class TransparentWebViewUI extends GameWebViewUI {
    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void K7() {
        setBackGroundColorResource(0);
        getContentView().setBackgroundResource(0);
        this.f173760g.setBackgroundResource(R.color.transparent);
        this.f173760g.setBackgroundColor(0);
        findViewById(com.tencent.mm.R.id.pil).setBackgroundResource(R.color.transparent);
        findViewById(com.tencent.mm.R.id.m7j).setBackgroundResource(R.color.transparent);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean a7() {
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        MovingImageButton movingImageButton;
        super.initView();
        l7 l7Var = this.P2;
        l7Var.getClass();
        String str = com.tencent.mm.sdk.platformtools.d9.f182035a;
        ga5.a.f236988a.a();
        l7Var.f175597q = true;
        l7Var.f175585e = false;
        l7Var.e(true);
        View view = l7Var.f175593m;
        if (view != null) {
            view.setBackgroundColor(0);
        }
        if (!(getIntent() != null && getIntent().hasExtra("show_full_screen") && getIntent().getBooleanExtra("show_full_screen", false)) || (movingImageButton = this.A) == null) {
            return;
        }
        movingImageButton.setCanMove(false);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI, com.tencent.mm.plugin.webview.ui.tools.game.GameBaseWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i16 = this.B;
        if (i16 == 1001) {
            this.B = 0;
            by0.c cVar = this.E;
            if (cVar != null) {
                cVar.enable();
                return;
            }
            return;
        }
        if (i16 == 1002) {
            this.B = 1;
            by0.c cVar2 = this.E;
            if (cVar2 != null) {
                cVar2.enable();
            }
        }
    }
}
