package com.tencent.mm.plugin.qqmail.ui;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import bh3.a3;
import bh3.b3;
import bh3.w2;
import bh3.x2;
import bh3.y2;
import bh3.z2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMWebView;
import is4.a;
import or4.k;
import ug3.j;
import y45.d2;

/* loaded from: classes6.dex */
public class MailWebViewUI extends MMActivity {

    /* renamed from: m */
    public static final /* synthetic */ int f145694m = 0;

    /* renamed from: e */
    public MMWebView f145695e;

    /* renamed from: f */
    public String f145696f;

    /* renamed from: g */
    public q3 f145697g;

    /* renamed from: h */
    public final j f145698h = new w2(this);

    /* renamed from: i */
    public final k f145699i = new k(this);

    public static void K6(MailWebViewUI mailWebViewUI, String str) {
        mailWebViewUI.getClass();
        if (x8.K0(str)) {
            m2.e("MicroMsg.QQMail.WebViewUI", "dealGetContentWidthScheme fail, url is null", null);
        } else {
            mailWebViewUI.f145695e.post(new b3(mailWebViewUI, x8.O(str.substring(33), 480)));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cbi;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        Boolean boolValueOf = Boolean.valueOf(getIntent().getBooleanExtra("singleColumn", false));
        MMWebView mMWebViewA = d2.a(getContext());
        this.f145695e = mMWebViewA;
        mMWebViewA.setBackgroundDrawable(a.i(this, R.color.zy));
        ((FrameLayout) findViewById(R.id.cg7)).addView(this.f145695e);
        this.f145695e.getSettings().E(true);
        if (boolValueOf.booleanValue()) {
            this.f145695e.getSettings().F(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        }
        this.f145695e.getSettings().v(8);
        this.f145695e.getSettings().N(true);
        this.f145695e.getSettings().r(true);
        this.f145695e.setWebViewClient(new y2(this));
        this.f145695e.setWebChromeClient(new z2(this));
        this.f145695e.R0();
        setBackBtn(new a3(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f145697g = new q3();
        initView();
        String stringExtra = getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (stringExtra != null) {
            setMMTitle(stringExtra);
        }
        this.f145699i.a(new x2(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f145695e.setVisibility(8);
        this.f145695e.destroy();
        this.f145695e = null;
        this.f145699i.d();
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

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        this.f145695e.stopLoading();
        super.onStop();
    }
}
