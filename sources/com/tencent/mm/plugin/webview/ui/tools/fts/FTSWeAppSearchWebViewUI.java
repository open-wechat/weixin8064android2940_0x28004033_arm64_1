package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class FTSWeAppSearchWebViewUI extends FTSWeAppBaseWebViewUI {
    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSWeAppBaseWebViewUI, q35.m
    public boolean G0() {
        ArrayList<String> stringArrayListExtra;
        q35.y yVar = this.f174277o4;
        if (yVar != null) {
            yVar.getFtsEditText().d();
        }
        int intExtra = getIntent().getIntExtra(com.tencent.mm.ui.x2.f199145n, 0);
        if (intExtra != 0 && (stringArrayListExtra = getIntent().getStringArrayListExtra(com.tencent.mm.ui.x2.f199146o)) != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(intExtra, stringArrayListExtra);
        }
        super.G0();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0092  */
    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSWeAppBaseWebViewUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String K9() {
        /*
            r5 = this;
            java.lang.String r0 = r5.Y3
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto Lb
            java.lang.String r0 = r5.Y3
            return r0
        Lb:
            boolean r0 = r5.X3
            r1 = 2131780466(0x7f106372, float:1.9192518E38)
            r2 = 8
            r3 = 2131756278(0x7f1004f6, float:1.914346E38)
            if (r0 == 0) goto L44
            int r0 = r5.f174280r4
            if (r0 == r2) goto L26
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r0 = r0.getString(r3)
            return r0
        L26:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r2 = r2.getResources()
            java.lang.String r2 = r2.getString(r3)
            r0.append(r2)
            java.lang.String r1 = r5.getString(r1)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        L44:
            android.content.Intent r0 = r5.getIntent()
            java.lang.String r4 = "key_search_input_hint"
            java.lang.String r0 = r0.getStringExtra(r4)
            boolean r4 = android.text.TextUtils.isEmpty(r0)
            if (r4 != 0) goto L55
            return r0
        L55:
            int r0 = r5.f174280r4
            r4 = 1
            if (r0 == r4) goto L9e
            r4 = 2
            if (r0 == r4) goto L9a
            if (r0 == r2) goto La1
            r1 = 16
            if (r0 == r1) goto L96
            r1 = 64
            if (r0 == r1) goto L92
            r1 = 128(0x80, float:1.8E-43)
            if (r0 == r1) goto L8e
            r1 = 256(0x100, float:3.59E-43)
            if (r0 == r1) goto L8a
            r1 = 384(0x180, float:5.38E-43)
            if (r0 == r1) goto L8a
            r1 = 512(0x200, float:7.17E-43)
            if (r0 == r1) goto L86
            r1 = 1024(0x400, float:1.435E-42)
            if (r0 == r1) goto L82
            r1 = 262208(0x40040, float:3.67432E-40)
            if (r0 == r1) goto L92
            r1 = -1
            goto La1
        L82:
            r1 = 2131768699(0x7f10357b, float:1.9168652E38)
            goto La1
        L86:
            r1 = 2131768698(0x7f10357a, float:1.916865E38)
            goto La1
        L8a:
            r1 = 2131768687(0x7f10356f, float:1.9168627E38)
            goto La1
        L8e:
            r1 = 2131768688(0x7f103570, float:1.916863E38)
            goto La1
        L92:
            r1 = 2131755637(0x7f100275, float:1.9142159E38)
            goto La1
        L96:
            r1 = 2131768700(0x7f10357c, float:1.9168654E38)
            goto La1
        L9a:
            r1 = 2131775062(0x7f104e56, float:1.9181557E38)
            goto La1
        L9e:
            r1 = 2131775063(0x7f104e57, float:1.918156E38)
        La1:
            int r2 = r5.f174282t4
            r4 = 56
            if (r2 != r4) goto Laa
            r1 = 2131775101(0x7f104e7d, float:1.9181637E38)
        Laa:
            if (r0 != 0) goto Lbb
            r0 = 135(0x87, float:1.89E-43)
            if (r2 == r0) goto Lb8
            r0 = 136(0x88, float:1.9E-43)
            if (r2 == r0) goto Lb8
            r0 = 137(0x89, float:1.92E-43)
            if (r2 != r0) goto Lbb
        Lb8:
            r1 = 2131775102(0x7f104e7e, float:1.9181639E38)
        Lbb:
            if (r1 >= 0) goto Lc8
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r0 = r0.getString(r3)
            return r0
        Lc8:
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r0 = r0.getResources()
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r2 = r2.getResources()
            java.lang.String r1 = r2.getString(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r2 = 2131775061(0x7f104e55, float:1.9181555E38)
            java.lang.String r0 = r0.getString(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.fts.FTSWeAppSearchWebViewUI.K9():java.lang.String");
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void c8(int i16) {
        MMWebView mMWebView = this.f173760g;
        if (mMWebView == null || mMWebView.getSettings() == null) {
            return;
        }
        getContext().getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0);
        float fB = js4.b.b(getContext());
        if (fB >= is4.a.v(getContext())) {
            this.f173760g.getSettings().O(140);
            return;
        }
        if (fB >= is4.a.u(getContext())) {
            this.f173760g.getSettings().O(140);
            return;
        }
        if (fB >= is4.a.t(getContext())) {
            this.f173760g.getSettings().O(140);
            return;
        }
        if (fB >= is4.a.s(getContext())) {
            this.f173760g.getSettings().O(130);
            return;
        }
        if (fB >= is4.a.z(getContext())) {
            this.f173760g.getSettings().O(120);
            return;
        }
        if (fB >= is4.a.w(getContext())) {
            this.f173760g.getSettings().O(110);
            return;
        }
        is4.a.x(getContext());
        if (fB >= 1.0f) {
            this.f173760g.getSettings().O(100);
        } else if (fB >= is4.a.y(getContext())) {
            this.f173760g.getSettings().O(90);
        } else {
            this.f173760g.getSettings().O(80);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceUIMode() {
        if (this.f174281s4) {
            return 1;
        }
        return super.getForceUIMode();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSWeAppBaseWebViewUI, q35.x
    public void onClickCancelBtn(View view) {
        boolean zK0 = x8.K0(this.O3);
        HashMap map = this.f174203b4;
        if (zK0) {
            map.put("query", L9());
        } else {
            map.put("query", this.O3);
        }
        map.put("exittype", "5");
        super.onClickCancelBtn(view);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSWeAppBaseWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        if (eo.h.c(23)) {
            if (oj.C()) {
                C8(getResources().getColor(R.color.ael), false);
            } else {
                C8(getResources().getColor(R.color.aem), false);
            }
        }
        if (this.f174281s4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWeAppSearchWebViewUI", "isforceShowNightMode.", null);
            q35.y yVar = this.f174277o4;
            if (yVar == null || yVar.getFtsEditText() == null) {
                return;
            }
            this.f174277o4.getFtsEditText().f196599f.getDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSWeAppBaseWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        mh4.e3.l();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSWeAppBaseWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        MMWebView mMWebView;
        if (this.f174281s4 && (mMWebView = this.f173760g) != null) {
            mMWebView.getSettings().B(2);
        }
        super.onResume();
        mh4.e3.f305125a.f305103c = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public Drawable w9(int i16) {
        return this.X3 ? getResources().getDrawable(R.raw.icons_outlined_wechat_search_one_search) : super.w9(i16);
    }
}
