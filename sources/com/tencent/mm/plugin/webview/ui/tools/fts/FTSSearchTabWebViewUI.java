package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.animation.ObjectAnimator;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.method.TextKeyListener;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.search.RepairerConfigVoiceSearchNewStyle;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.search.FTSEditTextView;
import com.tencent.mm.ui.search.WebSearchView;
import com.tencent.mm.ui.widget.MMWebView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class FTSSearchTabWebViewUI extends FTSBaseWebViewUI implements com.tencent.mm.ui.tools.w3 {
    public static final /* synthetic */ int K4 = 0;
    public boolean D4;
    public View E4;
    public l3 F4;
    public com.tencent.mm.ui.tools.z3 I4;
    public int G4 = 0;
    public ObjectAnimator H4 = null;
    public boolean J4 = true;

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSBaseWebViewUI, q35.m
    public boolean G0() {
        ArrayList<String> stringArrayListExtra;
        WebSearchView webSearchView = this.f174232o4;
        if (webSearchView != null) {
            webSearchView.getFtsEditText().d();
        }
        int intExtra = getIntent().getIntExtra(com.tencent.mm.ui.x2.f199145n, 0);
        if (intExtra != 0 && (stringArrayListExtra = getIntent().getStringArrayListExtra(com.tencent.mm.ui.x2.f199146o)) != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(intExtra, stringArrayListExtra);
        }
        super.G0();
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public void H9(String str) {
        if (this.f174232o4.getFtsEditText() != null) {
            this.f174232o4.getFtsEditText().o(str, null, q35.n.UserInput, false, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00ab  */
    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSBaseWebViewUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String K9() {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.fts.FTSSearchTabWebViewUI.K9():java.lang.String");
    }

    public void R9(int i16) {
        View view = this.E4;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSearchTabWebViewUI", "setFtsVoiceBtnsLayoutVisibile", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSearchTabWebViewUI", "setFtsVoiceBtnsLayoutVisibile", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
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
        if (this.f174236s4) {
            return 1;
        }
        return super.getForceUIMode();
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        ObjectAnimator objectAnimator = this.H4;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.H4.cancel();
        }
        View view = this.E4;
        if (view == null) {
            return;
        }
        this.G4 = i16;
        if (i16 > 0) {
            if (view.getTranslationY() != 0.0f) {
                view.setTranslationY(0.0f);
            }
            this.H4 = ObjectAnimator.ofFloat(view, "translationY", 0.0f, -i16);
            if (x8.K0(this.f174232o4.getFtsEditText().getTotalQuery())) {
                R9(0);
            }
        } else {
            this.H4 = ObjectAnimator.ofFloat(view, "translationY", view.getTranslationY(), 0.0f);
            R9(8);
        }
        this.H4.setDuration(200L);
        this.H4.setInterpolator(new r4.b());
        this.H4.addUpdateListener(new FTSSearchTabWebViewUI$$a());
        this.H4.start();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSBaseWebViewUI, q35.x
    public void onClickCancelBtn(View view) throws JSONException {
        boolean zK0 = x8.K0(this.O3);
        HashMap map = this.f174203b4;
        if (zK0) {
            map.put("query", L9());
        } else {
            map.put("query", this.O3);
        }
        map.put("exittype", "5");
        super.onClickCancelBtn(view);
        finish();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSBaseWebViewUI, q35.m
    public void onClickClearTextBtn(View view) {
        l3 l3Var;
        super.onClickClearTextBtn(view);
        if (!this.D4 || (l3Var = this.F4) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var = l3Var.B;
        q3Var.removeMessages(1);
        q3Var.sendEmptyMessageDelayed(1, 0L);
        l3Var.D = "";
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSBaseWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        boolean z16 = false;
        if (eo.h.c(23)) {
            if (this.f174236s4) {
                C8(getResources().getColor(R.color.u), false);
            } else {
                C8(getResources().getColor(R.color.aaw), !oj.C());
            }
        }
        if (this.f174236s4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSearchTabWebViewUI", "isforceShowNightMode.", null);
            WebSearchView webSearchView = this.f174232o4;
            if (webSearchView != null && webSearchView.getFtsEditText() != null) {
                this.f174232o4.getFtsEditText().f196599f.getDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
            }
        }
        if (qy1.d.g().c(new RepairerConfigVoiceSearchNewStyle()) == 1 && !oj.T()) {
            z16 = true;
        }
        this.D4 = z16;
        if (z16) {
            com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3(this);
            this.I4 = z3Var;
            z3Var.f197543b = this;
            this.E4 = findViewById(R.id.rq1);
            if (oj.C()) {
                this.E4.setBackgroundColor(-13619152);
            } else {
                this.E4.setBackgroundColor(-855310);
            }
            l3 l3Var = new l3(getContext(), new WeakReference(this));
            this.F4 = l3Var;
            l3Var.e(getContext(), this.E4);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSBaseWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        l3 l3Var;
        gw0.d dVar;
        if (this.D4 && (l3Var = this.F4) != null && (dVar = l3Var.A) != null) {
            dVar.cancel(true);
            l3Var.A = null;
        }
        com.tencent.mm.ui.tools.z3 z3Var = this.I4;
        if (z3Var != null) {
            z3Var.d();
            this.I4.f197543b = null;
        }
        ((sb0.w1) ((mh4.v0) bv4.n0.c(mh4.v0.class))).Na(this.f174237t4, this.f174290r3, new JSONObject(this.f174203b4));
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSBaseWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        mh4.e3.l();
        com.tencent.mm.ui.tools.z3 z3Var = this.I4;
        if (z3Var != null) {
            z3Var.d();
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSBaseWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        MMWebView mMWebView;
        if (this.f174236s4 && (mMWebView = this.f173760g) != null) {
            mMWebView.getSettings().B(2);
        }
        super.onResume();
        mh4.e3.f305125a.f305103c = System.currentTimeMillis();
        com.tencent.mm.ui.tools.z3 z3Var = this.I4;
        if (z3Var != null) {
            z3Var.e();
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        com.tencent.mm.ui.tools.z3 z3Var = this.I4;
        if (z3Var == null || !z16) {
            return;
        }
        z3Var.e();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.FTSBaseWebViewUI, q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        super.p2(str, str2, list, nVar);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public void p9() {
        FTSEditTextView ftsEditText = this.f174232o4.getFtsEditText();
        if (ftsEditText != null) {
            ftsEditText.e();
            ftsEditText.getEditText().setEllipsize(null);
            ftsEditText.getEditText().setKeyListener(new TextKeyListener(TextKeyListener.Capitalize.NONE, false));
            if (!ftsEditText.k()) {
                ftsEditText.m();
                showVKB();
            }
            ftsEditText.setHint(K9());
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public void s9() {
        G0();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public String u9() {
        return this.f174232o4.getFtsEditText().getTotalQuery();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public int v9() {
        return this.G4;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public Drawable w9(int i16) {
        return this.X3 ? getResources().getDrawable(R.raw.icons_outlined_wechat_search_one_search) : super.w9(i16);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public void y9() {
        R9(8);
    }
}
