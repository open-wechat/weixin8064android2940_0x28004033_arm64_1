package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.ui.tools.l7;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.search.FTSEditTextView;
import com.tencent.mm.ui.search.WebSearchView;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class FTSBaseWebViewUI extends BaseSearchWebViewUI implements q35.x, q35.m, q35.k {

    /* renamed from: o4 */
    public WebSearchView f174232o4;

    /* renamed from: p4 */
    public View f174233p4;

    /* renamed from: q4 */
    public View f174234q4;

    /* renamed from: r4 */
    public int f174235r4;

    /* renamed from: s4 */
    public boolean f174236s4;

    /* renamed from: t4 */
    public int f174237t4;

    /* renamed from: u4 */
    public boolean f174238u4;

    /* renamed from: v4 */
    public boolean f174239v4;

    /* renamed from: w4 */
    public boolean f174240w4;

    /* renamed from: x4 */
    public boolean f174241x4;

    /* renamed from: y4 */
    public final LinkedList f174242y4 = new LinkedList();

    /* renamed from: z4 */
    public boolean f174243z4 = true;
    public int A4 = 0;
    public boolean B4 = true;
    public final l1 C4 = new l1(this, null);

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void E7(int i16, Bundle bundle) throws JSONException {
        if (i16 != 144) {
            if (i16 == 147) {
                this.F2.post(new x0(this, bundle.getInt("ret"), bundle.getLong("reqId"), bundle.getString("json", "")));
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
                                    b9(new h1(this, bundle.getBundle("fts_key_data"), bundle.getString("fts_key_json_data"), bundle.getBoolean("fts_key_new_query", true), bundle.getString("fts_key_req_id")));
                                    return;
                                case 120:
                                    this.F2.post(new i1(this, bundle.getInt("fts_key_ret", 0), bundle.getString("fts_key_data")));
                                    return;
                                case 121:
                                    b9(new t0(this, bundle.getInt("fts_key_teach_request_type", 0), bundle.getString("fts_key_json_data"), bundle.getInt("fts_key_is_cache_data", 0)));
                                    return;
                                case 122:
                                    String string = bundle.getString("fts_key_new_query");
                                    String string2 = bundle.getString("fts_key_custom_query");
                                    boolean z16 = bundle.getBoolean("fts_key_need_keyboard", false);
                                    String string3 = bundle.getString("fts_key_tag_list");
                                    boolean z17 = bundle.getBoolean("fts_key_cache", false);
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSBaseWebViewUI", "onFTSSearchQueryChange: totalQuery: %s isInputChange %b", string, Boolean.valueOf(z16));
                                    ArrayList arrayList = new ArrayList();
                                    try {
                                        if (!x8.K0(string3)) {
                                            JSONArray jSONArray = new JSONArray(string3);
                                            for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                                                JSONObject jSONObject = jSONArray.getJSONObject(i17);
                                                j1 j1Var = new j1(this);
                                                j1Var.f174441d = jSONObject.getString("tagName");
                                                j1Var.f174442e = jSONObject.getInt("tagType");
                                                j1Var.f174443f = jSONObject.getString("userName");
                                                arrayList.add(j1Var);
                                            }
                                        }
                                    } catch (Exception unused) {
                                    }
                                    if (this.f174232o4 != null) {
                                        if (arrayList.size() > 0) {
                                            this.f174232o4.getFtsEditText().n(string2, arrayList);
                                            if (z17) {
                                                n9(0, string2, null);
                                            }
                                        } else {
                                            this.f174232o4.getFtsEditText().n(string, arrayList);
                                            if (z17) {
                                                n9(0, string, null);
                                            }
                                        }
                                    }
                                    if (z16) {
                                        this.F2.post(new u0(this));
                                        return;
                                    }
                                    WebSearchView webSearchView = this.f174232o4;
                                    if (webSearchView != null) {
                                        webSearchView.getFtsEditText().d();
                                        A9(Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                default:
                                    switch (i16) {
                                        case 124:
                                            this.F2.post(new v0(this, bundle.getString("fts_key_json_data")));
                                            break;
                                        case 125:
                                            this.F2.post(new w0(this, bundle.getString("fts_key_sns_id"), bundle.getInt("fts_key_status", 0)));
                                            break;
                                        case 126:
                                            bundle.getString("fts_key_json_data");
                                            bundle.getBoolean("fts_key_new_query", true);
                                            HashMap map = new HashMap();
                                            for (String str : bundle.keySet()) {
                                                map.put(str, bundle.get(str));
                                            }
                                            this.F2.post(new g1(this, map));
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
                    this.f174232o4.getFtsEditText().setRecommendSearchHint("");
                    this.f174232o4.getFtsEditText().setHint(K9());
                } else {
                    this.f174232o4.getFtsEditText().setRecommendSearchHint(string4);
                }
            }
            super.E7(i16, bundle);
        }
    }

    public boolean G0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSBaseWebViewUI", "onSearchKeyDown", null);
        P9();
        return false;
    }

    @Override // ik4.b
    public void I5() {
        this.f174232o4.getFtsEditText().d();
        hideVKB();
    }

    public String K9() {
        return null;
    }

    public String L9() {
        return this.f174232o4.getFtsEditText().getInEditTextQuery();
    }

    public JSONArray M9() throws JSONException {
        List<q35.w> tagList = this.f174232o4.getFtsEditText().getTagList();
        JSONArray jSONArray = new JSONArray();
        Iterator<q35.w> it = tagList.iterator();
        while (it.hasNext()) {
            j1 j1Var = (j1) it.next();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("tagName", j1Var.f174441d);
                jSONObject.put("tagType", j1Var.f174442e);
                jSONObject.put("userName", j1Var.f174443f);
                jSONArray.put(jSONObject);
            } catch (JSONException unused) {
            }
        }
        return jSONArray;
    }

    public String N9() {
        return this.f174232o4.getFtsEditText().getTotalQuery();
    }

    public final boolean O9(boolean z16) throws JSONException {
        LinkedList linkedList = this.f174242y4;
        if (linkedList.size() > 1) {
            linkedList.removeLast();
            this.f174232o4.getFtsEditText().n((String) linkedList.getLast(), null);
            this.f174232o4.getFtsEditText().d();
            this.f174232o4.setCancelBtnVisible(0);
            hideVKB();
            Q9(1);
            return false;
        }
        if (this.f174295w3 && !this.f174232o4.getFtsEditText().getTotalQuery().isEmpty()) {
            if (!linkedList.isEmpty()) {
                linkedList.removeLast();
            }
            this.f174232o4.getFtsEditText().e();
            this.f174232o4.getFtsEditText().d();
            return false;
        }
        hideVKB();
        if (z16) {
            q9(ph4.a.f327353w, ph4.b.f327371w);
        } else {
            q9(ph4.a.f327353w, ph4.b.f327373y);
        }
        finish();
        return true;
    }

    public final void P9() {
        WebSearchView webSearchView = this.f174232o4;
        if (webSearchView != null && webSearchView.getFtsEditText() != null) {
            this.f174232o4.getFtsEditText().d();
            this.f174232o4.getFtsEditText().u(false);
        }
        hideVKB();
        Q9(0);
    }

    public void Q9(int i16) {
        this.F2.post(new f1(this, i16));
    }

    @Override // q35.m
    public void R1(boolean z16) {
        if (z16) {
            this.F2.post(new d1(this));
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
        if (this.f174232o4.getFtsEditText().k()) {
            return;
        }
        this.f174232o4.getFtsEditText().m();
        showVKB();
    }

    @Override // q35.k
    public boolean a4(View view) {
        P9();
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
        O9(false);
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
        return this.f174236s4 ? R.layout.bde : R.layout.bdd;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public void n9(int i16, String str, Map map) {
        LinkedList linkedList = this.f174242y4;
        linkedList.remove(str);
        linkedList.add(str);
        if (linkedList != null) {
            linkedList.size();
            if (linkedList.size() > 1 || this.f174240w4 || this.f174241x4) {
                this.f174232o4.setCancelBtnVisible(0);
            } else {
                this.f174232o4.setCancelBtnVisible(8);
            }
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 800) {
            this.f174232o4.setCancelBtnVisible(0);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (O9(true)) {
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
        O9(false);
    }

    @Override // q35.x
    public void onClickCancelBtn(View view) {
        this.f174232o4.getFtsEditText().n("", null);
        this.F2.post(new y0(this));
        this.f174232o4.getFtsEditText().d();
        hideVKB();
        q9(ph4.a.f327353w, ph4.b.A);
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
        WebSearchView webSearchView = this.f174232o4;
        if (webSearchView != null) {
            if (!webSearchView.getFtsEditText().k()) {
                this.f174232o4.getFtsEditText().m();
            }
            this.f174232o4.getFtsEditText().setHint(K9());
            this.f174232o4.setCancelBtnVisible(8);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean booleanExtra = getIntent().getBooleanExtra("ftsForceShowDarkMode", false);
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_page_support_force_night_mode, 1) == 1;
        this.f174236s4 = booleanExtra && z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSBaseWebViewUI", "isOpenForceNightMode = %s\uff0c showDarkMode = %s", Boolean.valueOf(z16), Boolean.valueOf(booleanExtra));
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().o();
        }
        int i16 = FTSEditTextView.I;
        this.f174243z4 = qy1.d.g().i("clicfg_websearch_input_back_btn", 0, true, true) == 0;
        this.A4 = FTSEditTextView.getSearchInputType();
        this.B4 = qy1.d.g().i("clicfg_websearch_input_cancel_btn", 1, true, true) == 1;
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(this.f174243z4);
        objArr[1] = Boolean.valueOf(this.A4 == 0);
        objArr[2] = Boolean.valueOf(this.B4);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSBaseWebViewUI", "initData, isSearchInputBackLast = %s, isSearchInputTypeOld = %s, isSearchInputShowCancel = %s.", objArr);
        this.f174233p4 = findViewById(R.id.ggf);
        String stringExtra = getIntent().getStringExtra("ftsQuery");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String strTrim = stringExtra.trim();
        this.f174237t4 = getIntent().getIntExtra("ftsbizscene", 0);
        this.f174235r4 = getIntent().getIntExtra("ftsType", 0);
        this.f174238u4 = getIntent().getBooleanExtra("ftscaneditable", true);
        this.f174239v4 = getIntent().getBooleanExtra("key_hide_cancel_btn", false);
        getIntent().getBooleanExtra("key_from_whole_search", true);
        this.f174240w4 = getIntent().getBooleanExtra("ftsismorebutton", false);
        this.f174241x4 = getIntent().getBooleanExtra("ftsisshowcancel", false);
        MMWebView mMWebView = this.f173760g;
        if (mMWebView != null) {
            mMWebView.setOnTouchListener(new z0(this));
        }
        this.f174232o4 = (WebSearchView) findViewById(R.id.phy);
        View viewFindViewById = findViewById(R.id.oc0);
        this.f174234q4 = viewFindViewById;
        if (this.f174238u4) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSBaseWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSBaseWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f174232o4.setSearchViewListener(this);
            this.f174232o4.getFtsEditText().setHint(K9());
            this.f174232o4.getFtsEditText().setFtsEditTextListener(this);
            this.f174232o4.getFtsEditText().setActionSearchDoneListener(this);
            if (this.f174239v4) {
                this.f174232o4.getCancelBtn().setVisibility(8);
            }
            if (!x8.K0(strTrim)) {
                this.f174232o4.getFtsEditText().n(strTrim, null);
                LinkedList linkedList = this.f174242y4;
                linkedList.remove(strTrim);
                linkedList.add(strTrim);
            }
            if (this.D3) {
                this.f174232o4.getFtsEditText().m();
                this.f174232o4.getFtsEditText().s();
            }
            if (getIntent().getBooleanExtra("key_change_search_icon", false)) {
                this.f174232o4.getFtsEditText().getIconView().setImageDrawable(w9(this.f174235r4));
                this.f174232o4.getFtsEditText().getIconView().setIconColor(getResources().getColor(R.color.FG_2));
            }
            if (this.f174240w4 || this.f174241x4) {
                this.f174232o4.setCancelBtnVisible(0);
            }
        } else {
            this.f174232o4.setVisibility(8);
            if (this.f174237t4 == 130) {
                View view = this.f174234q4;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSBaseWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSBaseWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f173805x.getLayoutParams();
                marginLayoutParams.topMargin = 0;
                this.f173805x.setLayoutParams(marginLayoutParams);
            } else {
                String stringExtra2 = getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                if (!x8.K0(stringExtra2)) {
                    ((TextView) findViewById(R.id.aaf)).setText(stringExtra2);
                }
                findViewById(R.id.aa8).setOnClickListener(new a1(this));
            }
        }
        if (this.f174236s4) {
            View view2 = this.f174233p4;
            if (view2 != null) {
                view2.setBackgroundColor(view2.getContext().getResources().getColor(R.color.u));
            }
            WebSearchView webSearchView = this.f174232o4;
            View view3 = webSearchView.webActionbarSearchviewContainer;
            if (view3 != null) {
                view3.setBackgroundColor(webSearchView.getContext().getResources().getColor(R.color.u));
            }
            if (this.f174232o4.getFtsEditText() != null) {
                this.f174232o4.getFtsEditText().setTextColor(this.f174232o4.getContext().getResources().getColor(R.color.by));
                this.f174232o4.getFtsEditText().setHintColor(this.f174232o4.getContext().getResources().getColor(R.color.hv));
                this.f174232o4.getFtsEditText().getTagPanel().setBackgroundResource(R.drawable.ae3);
            }
            if (this.f174232o4.getCancelBtn() != null) {
                this.f174232o4.getCancelBtn().setTextColor(this.f174232o4.getContext().getResources().getColor(R.color.ai));
            }
        }
        showOptionMenu(false);
        l7 l7Var = this.P2;
        if (l7Var != null) {
            l7Var.e(true);
        }
        MMWebView mMWebView2 = this.f173760g;
        if (mMWebView2 != null) {
            mMWebView2.setOnLongClickListener(new b1(this));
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
        l1 l1Var = this.C4;
        c3Var.N0(l1Var);
        this.C1.L0(l1Var.f174468b);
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

    public void p2(String str, String str2, List list, q35.n nVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSBaseWebViewUI", "onEditTextChange %s %s %s", str, str2, nVar);
        if (nVar == q35.n.UserInput || nVar == q35.n.ClearText) {
            this.F2.post(new c1(this));
        }
    }
}
