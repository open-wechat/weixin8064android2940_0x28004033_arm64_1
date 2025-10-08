package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.ui.tools.l7;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.search.FTSEditTextView;
import com.tencent.mm.ui.search.WeAppWebSearchView;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.chromium.net.NetError;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class FTSWeAppBaseWebViewUI extends BaseSearchWebViewUI implements q35.x, q35.m, q35.k {

    /* renamed from: o4 */
    public q35.y f174277o4;

    /* renamed from: p4 */
    public View f174278p4;

    /* renamed from: q4 */
    public View f174279q4;

    /* renamed from: r4 */
    public int f174280r4;

    /* renamed from: s4 */
    public boolean f174281s4;

    /* renamed from: t4 */
    public int f174282t4;

    /* renamed from: u4 */
    public boolean f174283u4;

    /* renamed from: v4 */
    public boolean f174284v4;

    /* renamed from: w4 */
    public boolean f174285w4;

    /* renamed from: x4 */
    public boolean f174286x4;

    /* renamed from: y4 */
    public final LinkedList f174287y4 = new LinkedList();

    /* renamed from: z4 */
    public boolean f174288z4 = true;
    public int A4 = 0;
    public boolean B4 = true;
    public final h4 C4 = new h4(this, null);
    public boolean D4 = false;

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void E7(int i16, Bundle bundle) throws JSONException {
        if (i16 != 144) {
            if (i16 == 147) {
                this.F2.post(new q3(this, bundle.getInt("ret"), bundle.getLong("reqId"), bundle.getString("json", "")));
                return;
            }
            if (i16 != 154) {
                if (i16 != 100001) {
                    switch (i16) {
                        case 60:
                        case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                        case 62:
                            return;
                        default:
                            switch (i16) {
                                case 119:
                                    b9(new d4(this, bundle.getBundle("fts_key_data"), bundle.getString("fts_key_json_data"), bundle.getBoolean("fts_key_new_query", true), bundle.getString("fts_key_req_id")));
                                    return;
                                case 120:
                                    this.F2.post(new e4(this, bundle.getInt("fts_key_ret", 0), bundle.getString("fts_key_data")));
                                    return;
                                case 121:
                                    b9(new m3(this, bundle.getInt("fts_key_teach_request_type", 0), bundle.getString("fts_key_json_data"), bundle.getInt("fts_key_is_cache_data", 0)));
                                    return;
                                case 122:
                                    String string = bundle.getString("fts_key_new_query");
                                    String string2 = bundle.getString("fts_key_custom_query");
                                    boolean z16 = bundle.getBoolean("fts_key_need_keyboard", false);
                                    String string3 = bundle.getString("fts_key_tag_list");
                                    boolean z17 = bundle.getBoolean("fts_key_cache", false);
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWeAppBaseWebViewUI", "onFTSSearchQueryChange: totalQuery: %s isInputChange %b", string, Boolean.valueOf(z16));
                                    ArrayList arrayList = new ArrayList();
                                    try {
                                        if (!x8.K0(string3)) {
                                            JSONArray jSONArray = new JSONArray(string3);
                                            for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                                                JSONObject jSONObject = jSONArray.getJSONObject(i17);
                                                f4 f4Var = new f4(this);
                                                f4Var.f174392d = jSONObject.getString("tagName");
                                                f4Var.f174393e = jSONObject.getInt("tagType");
                                                f4Var.f174394f = jSONObject.getString("userName");
                                                arrayList.add(f4Var);
                                            }
                                        }
                                    } catch (Exception unused) {
                                    }
                                    if (this.f174277o4 != null) {
                                        if (arrayList.size() > 0) {
                                            this.f174277o4.getFtsEditText().n(string2, arrayList);
                                            if (z17) {
                                                n9(0, string2, null);
                                            }
                                        } else {
                                            this.f174277o4.getFtsEditText().n(string, arrayList);
                                            if (z17) {
                                                n9(0, string, null);
                                            }
                                        }
                                    }
                                    if (z16) {
                                        this.F2.post(new n3(this));
                                        return;
                                    }
                                    q35.y yVar = this.f174277o4;
                                    if (yVar != null) {
                                        yVar.getFtsEditText().d();
                                        A9(Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                default:
                                    switch (i16) {
                                        case 124:
                                            this.F2.post(new o3(this, bundle.getString("fts_key_json_data")));
                                            break;
                                        case 125:
                                            this.F2.post(new p3(this, bundle.getString("fts_key_sns_id"), bundle.getInt("fts_key_status", 0)));
                                            break;
                                        case 126:
                                            bundle.getString("fts_key_json_data");
                                            bundle.getBoolean("fts_key_new_query", true);
                                            HashMap map = new HashMap();
                                            for (String str : bundle.keySet()) {
                                                map.put(str, bundle.get(str));
                                            }
                                            this.F2.post(new c4(this, map));
                                            break;
                                    }
                                    return;
                            }
                    }
                }
                return;
            }
            if (bundle.getString("fts_key_data", "").equals("configNavBar")) {
                String string4 = bundle.getString("recommendSearchQuery", "");
                if (x8.K0(string4)) {
                    this.f174277o4.getFtsEditText().setRecommendSearchHint("");
                    this.f174277o4.getFtsEditText().setHint(K9());
                } else {
                    this.f174277o4.getFtsEditText().setRecommendSearchHint(string4);
                }
            }
            super.E7(i16, bundle);
        }
    }

    @Override // q35.m
    public boolean G0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWeAppBaseWebViewUI", "onSearchKeyDown", null);
        Q9();
        return false;
    }

    @Override // ik4.b
    public void I5() {
        this.f174277o4.getFtsEditText().d();
        hideVKB();
    }

    public String K9() {
        return null;
    }

    public String L9() {
        return this.f174277o4.getFtsEditText().getInEditTextQuery();
    }

    public JSONArray M9() throws JSONException {
        List<q35.w> tagList = this.f174277o4.getFtsEditText().getTagList();
        JSONArray jSONArray = new JSONArray();
        Iterator<q35.w> it = tagList.iterator();
        while (it.hasNext()) {
            f4 f4Var = (f4) it.next();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("tagName", f4Var.f174392d);
                jSONObject.put("tagType", f4Var.f174393e);
                jSONObject.put("userName", f4Var.f174394f);
                jSONArray.put(jSONObject);
            } catch (JSONException unused) {
            }
        }
        return jSONArray;
    }

    public String N9() {
        return this.f174277o4.getFtsEditText().getTotalQuery();
    }

    public final boolean O9() throws JSONException {
        LinkedList linkedList = this.f174287y4;
        if (linkedList.size() > 1) {
            linkedList.removeLast();
            this.f174277o4.getFtsEditText().n((String) linkedList.getLast(), null);
            this.f174277o4.getFtsEditText().d();
            this.f174277o4.setCancelBtnVisible(0);
            hideVKB();
            this.F2.post(new b4(this, 1));
            return false;
        }
        if (!this.f174295w3 || this.f174277o4.getFtsEditText().getTotalQuery().isEmpty()) {
            hideVKB();
            finish();
            return true;
        }
        if (!linkedList.isEmpty()) {
            linkedList.removeLast();
        }
        this.f174277o4.getFtsEditText().e();
        this.f174277o4.getFtsEditText().d();
        return false;
    }

    public void P9() {
        this.f174277o4.getFtsEditText().n("", null);
        this.F2.post(new r3(this));
        this.f174277o4.getFtsEditText().d();
        hideVKB();
        q9(ph4.a.f327353w, ph4.b.A);
    }

    public final void Q9() {
        q35.y yVar = this.f174277o4;
        if (yVar != null && yVar.getFtsEditText() != null) {
            this.f174277o4.getFtsEditText().d();
            this.f174277o4.getFtsEditText().u(false);
        }
        hideVKB();
        this.F2.post(new b4(this, 0));
    }

    @Override // q35.m
    public void R1(boolean z16) {
        if (z16) {
            this.F2.post(new z3(this));
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean R7() {
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public com.tencent.mm.plugin.webview.core.c3 U6() {
        com.tencent.mm.plugin.webview.core.c3 c3VarU6 = super.U6();
        c3VarU6.F(this.C4);
        return c3VarU6;
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
        if (this.f174277o4.getFtsEditText().k()) {
            return;
        }
        this.f174277o4.getFtsEditText().m();
        showVKB();
    }

    @Override // q35.k
    public boolean a4(View view) {
        Q9();
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void a8() throws JSONException {
        boolean zK0 = x8.K0(this.O3);
        HashMap map = this.f174203b4;
        if (zK0) {
            map.put("query", L9());
        } else {
            map.put("query", this.O3);
        }
        map.put("exittype", "4");
        O9();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public int f7() {
        return R.raw.actionbar_icon_dark_back;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return this.f174281s4 ? R.layout.bde : R.layout.bdd;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public void n9(int i16, String str, Map map) {
        LinkedList linkedList = this.f174287y4;
        linkedList.remove(str);
        linkedList.add(str);
        if (linkedList != null) {
            linkedList.size();
            if (linkedList.size() > 1 || this.f174285w4 || this.f174286x4) {
                this.f174277o4.setCancelBtnVisible(0);
            }
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 800) {
            this.f174277o4.setCancelBtnVisible(0);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (O9()) {
            boolean zK0 = x8.K0(this.O3);
            HashMap map = this.f174203b4;
            if (zK0) {
                map.put("query", L9());
            } else {
                map.put("query", this.O3);
            }
            map.put("exittype", "4");
            super.onBackPressed();
        }
    }

    @Override // q35.x
    public void onClickBackBtn(View view) throws JSONException {
        boolean zK0 = x8.K0(this.O3);
        HashMap map = this.f174203b4;
        if (zK0) {
            map.put("query", L9());
        } else {
            map.put("query", this.O3);
        }
        map.put("exittype", "3");
        O9();
    }

    @Override // q35.x
    public void onClickCancelBtn(View view) {
        if (this.D4) {
            return;
        }
        this.D4 = true;
        WeAppWebSearchView weAppWebSearchView = (WeAppWebSearchView) this.f174277o4;
        float x16 = weAppWebSearchView.getX();
        float y16 = weAppWebSearchView.getY();
        float scaleX = weAppWebSearchView.getScaleX();
        float scaleY = weAppWebSearchView.getScaleY();
        float translationX = weAppWebSearchView.getTranslationX();
        float translationY = weAppWebSearchView.getTranslationY();
        int measuredWidth = weAppWebSearchView.getMeasuredWidth();
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(weAppWebSearchView, "scaleY", 1.0f, 0.7f);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(measuredWidth, 200);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWeAppBaseWebViewUI", "ljd x:%f, transX:%f, originalWidth:%d", Float.valueOf(x16), Float.valueOf(translationX), Integer.valueOf(measuredWidth));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(weAppWebSearchView, "translationX", measuredWidth + NetError.ERR_CERT_COMMON_NAME_INVALID);
        arrayList.add(objectAnimatorOfFloat);
        arrayList.add(valueAnimatorOfInt);
        arrayList.add(objectAnimatorOfFloat2);
        valueAnimatorOfInt.addUpdateListener(new s3(this, measuredWidth, weAppWebSearchView));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(300L);
        animatorSet.addListener(new u3(this, weAppWebSearchView, scaleX, scaleY, x16, y16, translationX, translationY, measuredWidth));
        animatorSet.start();
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
        q35.y yVar = this.f174277o4;
        if (yVar != null) {
            if (!yVar.getFtsEditText().k()) {
                this.f174277o4.getFtsEditText().m();
            }
            this.f174277o4.getFtsEditText().setHint(K9());
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        boolean booleanExtra = getIntent().getBooleanExtra("ftsForceShowDarkMode", false);
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_page_support_force_night_mode, 1) == 1;
        this.f174281s4 = booleanExtra && z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWeAppBaseWebViewUI", "isOpenForceNightMode = %s\uff0c showDarkMode = %s", Boolean.valueOf(z16), Boolean.valueOf(booleanExtra));
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().o();
        }
        int i16 = FTSEditTextView.I;
        this.f174288z4 = qy1.d.g().i("clicfg_websearch_input_back_btn", 0, true, true) == 0;
        this.A4 = FTSEditTextView.getSearchInputType();
        this.B4 = qy1.d.g().i("clicfg_websearch_input_cancel_btn", 1, true, true) == 1;
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(this.f174288z4);
        objArr[1] = Boolean.valueOf(this.A4 == 0);
        objArr[2] = Boolean.valueOf(this.B4);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWeAppBaseWebViewUI", "initData, isSearchInputBackLast = %s, isSearchInputTypeOld = %s, isSearchInputShowCancel = %s.", objArr);
        this.f174278p4 = findViewById(R.id.ggf);
        String stringExtra = getIntent().getStringExtra("ftsQuery");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String strTrim = stringExtra.trim();
        this.f174282t4 = getIntent().getIntExtra("ftsbizscene", 0);
        this.f174280r4 = getIntent().getIntExtra("ftsType", 0);
        this.f174283u4 = getIntent().getBooleanExtra("ftscaneditable", true);
        this.f174284v4 = getIntent().getBooleanExtra("key_hide_cancel_btn", false);
        getIntent().getBooleanExtra("key_from_whole_search", true);
        this.f174285w4 = getIntent().getBooleanExtra("ftsismorebutton", false);
        this.f174286x4 = getIntent().getBooleanExtra("ftsisshowcancel", false);
        MMWebView mMWebView = this.f173760g;
        if (mMWebView != null) {
            mMWebView.setOnTouchListener(new v3(this));
        }
        q35.y yVar = (q35.y) findViewById(R.id.phy);
        this.f174277o4 = yVar;
        yVar.setVisible(8);
        WeAppWebSearchView weAppWebSearchView = new WeAppWebSearchView(this, !oj.C());
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.ajj);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dimensionPixelOffset);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.addView(weAppWebSearchView, layoutParams);
        ((RelativeLayout) this.f174278p4).addView(linearLayout, new RelativeLayout.LayoutParams(-1, dimensionPixelOffset));
        if (oj.C()) {
            this.f173760g.setBackgroundColor(getResources().getColor(R.color.ael));
            weAppWebSearchView.setBackgroundColor(getResources().getColor(R.color.ael));
            linearLayout.setBackgroundColor(getResources().getColor(R.color.ael));
            weAppWebSearchView.searchContainer.setBackgroundResource(R.drawable.cqc);
        } else {
            this.f173760g.setBackgroundColor(getResources().getColor(R.color.a9e));
            this.f174278p4.setBackgroundColor(getResources().getColor(R.color.aem));
            weAppWebSearchView.setBackgroundColor(getResources().getColor(R.color.aem));
            linearLayout.setBackgroundColor(getResources().getColor(R.color.aem));
            weAppWebSearchView.searchContainer.setBackgroundResource(R.drawable.cqd);
        }
        weAppWebSearchView.mCancelBtn.setTextColor(getResources().getColorStateList(R.color.aek));
        this.f174277o4 = weAppWebSearchView;
        View viewFindViewById = findViewById(R.id.oc0);
        this.f174279q4 = viewFindViewById;
        if (this.f174283u4) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSWeAppBaseWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSWeAppBaseWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f174277o4.setSearchViewListener(this);
            this.f174277o4.getFtsEditText().setHint(K9());
            this.f174277o4.getFtsEditText().setFtsEditTextListener(this);
            this.f174277o4.getFtsEditText().setActionSearchDoneListener(this);
            if (this.f174284v4) {
                this.f174277o4.setCancelBtnVisible(8);
            }
            if (!x8.K0(strTrim)) {
                this.f174277o4.getFtsEditText().n(strTrim, null);
                LinkedList linkedList = this.f174287y4;
                linkedList.remove(strTrim);
                linkedList.add(strTrim);
            }
            if (this.D3) {
                this.f174277o4.getFtsEditText().m();
                this.f174277o4.getFtsEditText().s();
            }
            if (getIntent().getBooleanExtra("key_change_search_icon", false)) {
                this.f174277o4.getFtsEditText().getIconView().setImageDrawable(w9(this.f174280r4));
                this.f174277o4.getFtsEditText().getIconView().setIconColor(getResources().getColor(R.color.FG_2));
            }
            if (this.f174285w4 || this.f174286x4) {
                this.f174277o4.setCancelBtnVisible(0);
            }
        } else {
            this.f174277o4.setVisible(8);
            if (this.f174282t4 == 130) {
                View view = this.f174279q4;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSWeAppBaseWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSWeAppBaseWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f173805x.getLayoutParams();
                marginLayoutParams.topMargin = 0;
                this.f173805x.setLayoutParams(marginLayoutParams);
            } else {
                String stringExtra2 = getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                if (!x8.K0(stringExtra2)) {
                    ((TextView) findViewById(R.id.aaf)).setText(stringExtra2);
                }
                findViewById(R.id.aa8).setOnClickListener(new w3(this));
            }
        }
        if (this.f174281s4) {
            View view2 = this.f174278p4;
            if (view2 != null) {
                view2.setBackgroundColor(getContext().getResources().getColor(R.color.u));
            }
            if (this.f174277o4.getFtsEditText() != null) {
                this.f174277o4.getFtsEditText().setTextColor(getResources().getColor(R.color.by));
                this.f174277o4.getFtsEditText().setHintColor(getResources().getColor(R.color.hv));
                this.f174277o4.getFtsEditText().getTagPanel().setBackgroundResource(R.drawable.ae3);
            }
            if (this.f174277o4.getCancelBtn() != null) {
                this.f174277o4.getCancelBtn().setTextColor(getResources().getColor(R.color.ai));
            }
        }
        showOptionMenu(false);
        l7 l7Var = this.P2;
        if (l7Var != null) {
            l7Var.e(true);
        }
        MMWebView mMWebView2 = this.f173760g;
        if (mMWebView2 != null) {
            mMWebView2.setOnLongClickListener(new x3(this));
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        try {
            if (this.B1 != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("webview_id", hashCode());
                this.B1.q6(1, bundle);
            }
        } catch (RemoteException unused) {
        }
        hideVKB();
        com.tencent.mm.plugin.webview.core.c3 c3Var = this.C1;
        h4 h4Var = this.C4;
        c3Var.N0(h4Var);
        this.C1.L0(h4Var.f174421b);
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWeAppBaseWebViewUI", "onEditTextChange %s %s %s", str, str2, nVar);
        if (nVar == q35.n.UserInput || nVar == q35.n.ClearText) {
            this.F2.post(new y3(this));
        }
    }
}
