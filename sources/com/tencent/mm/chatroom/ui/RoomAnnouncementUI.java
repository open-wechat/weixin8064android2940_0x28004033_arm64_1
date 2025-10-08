package com.tencent.mm.chatroom.ui;

import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;

@Deprecated
/* loaded from: classes6.dex */
public class RoomAnnouncementUI extends MMActivity {

    /* renamed from: e */
    public WebView f60903e;

    /* renamed from: f */
    public boolean f60904f;

    /* renamed from: g */
    public String f60905g;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.s_;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.i74);
        MMWebView mMWebView = (MMWebView) findViewById(R.id.phz);
        mMWebView.getClass();
        this.f60903e = mMWebView;
        mMWebView.getSettings().E(true);
        this.f60903e.getSettings().z(true);
        this.f60903e.getSettings().r(true);
        this.f60903e.getSettings().P(true);
        this.f60903e.getSettings().G(true);
        this.f60903e.getSettings().M(false);
        this.f60903e.getSettings().L(false);
        this.f60903e.getSettings().C(false);
        this.f60903e.getSettings().D(false);
        this.f60903e.setWebChromeClient(new c6(this));
        this.f60903e.setWebViewClient(new d6(this));
        setBackBtn(new e6(this));
        this.f60903e.loadUrl(getString(R.string.b03, com.tencent.mm.sdk.platformtools.k2.d()));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f60904f = getIntent().getBooleanExtra("need_bind_mobile", false);
        this.f60905g = getIntent().getStringExtra("RoomInfo_Id");
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        WebView webView = this.f60903e;
        if (webView != null) {
            webView.setVisibility(8);
            ((ViewGroup) this.f60903e.getParent()).removeView(this.f60903e);
            this.f60903e.removeAllViews();
            this.f60903e.destroy();
            this.f60903e = null;
            System.gc();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
