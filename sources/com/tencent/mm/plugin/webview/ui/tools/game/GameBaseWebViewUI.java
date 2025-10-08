package com.tencent.mm.plugin.webview.ui.tools.game;

import android.os.Bundle;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import kk4.a;
import kk4.q;
import kk4.v;

/* loaded from: classes6.dex */
public class GameBaseWebViewUI extends WebViewUI {

    /* renamed from: q3, reason: collision with root package name */
    public q f174713q3;

    /* renamed from: r3, reason: collision with root package name */
    public final v f174714r3 = new a(this);

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean V6() {
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        this.f174714r3.f291108f.a();
        q qVar = this.f174713q3;
        if (qVar != null) {
            qVar.a();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f174714r3.f291108f.b();
        q qVar = this.f174713q3;
        if (qVar != null) {
            qVar.f291093o.f291108f.b();
            qVar.f291089k.I += System.currentTimeMillis() - qVar.f291091m;
            qVar.f291091m = System.currentTimeMillis();
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        this.f174714r3.f291108f.d();
        q qVar = this.f174713q3;
        if (qVar != null) {
            qVar.f291093o.f291108f.d();
            qVar.f291091m = System.currentTimeMillis();
        }
        super.onResume();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void z8(Bundle bundle) {
        this.f174714r3.f291108f.c(bundle);
    }
}
