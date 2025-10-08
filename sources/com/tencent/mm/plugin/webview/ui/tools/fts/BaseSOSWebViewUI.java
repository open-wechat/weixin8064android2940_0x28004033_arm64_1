package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.common.internal.ImagesContract;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.MMSearchBoxActionKvReportStruct;
import com.tencent.mm.plugin.websearch.widget.SOSEditTextView;
import com.tencent.mm.plugin.webview.ui.tools.l7;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class BaseSOSWebViewUI extends BaseSearchWebViewUI implements q35.m {
    public List A4;
    public boolean D4;
    public boolean F4;

    /* renamed from: o4 */
    public View f174189o4;

    /* renamed from: p4 */
    public View f174190p4;

    /* renamed from: q4 */
    public View f174191q4;

    /* renamed from: r4 */
    public View f174192r4;

    /* renamed from: s4 */
    public SOSEditTextView f174193s4;

    /* renamed from: t4 */
    public boolean f174194t4;

    /* renamed from: u4 */
    public boolean f174195u4;

    /* renamed from: v4 */
    public boolean f174196v4;

    /* renamed from: w4 */
    public boolean f174197w4;

    /* renamed from: x4 */
    public ImageView f174198x4;

    /* renamed from: y4 */
    public ImageView f174199y4;

    /* renamed from: z4 */
    public boolean f174200z4 = false;
    public int B4 = 0;
    public boolean C4 = false;
    public boolean E4 = false;
    public final e0 G4 = new e0(this, null);

    public static void L9(String str, String str2, String str3, int i16, int i17, int i18, String str4, long j16, String str5) {
        ((rd5.t0) rd5.t0.f344539d).g(new s(str, str2, str3, i16, i17, i18, str4, j16, str5));
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void E7(int i16, Bundle bundle) {
        if (i16 == 138) {
            String string = bundle.getString("fts_key_data");
            if (x8.K0(string)) {
                this.B4 = 0;
            } else if (oa.b.INDEX.equals(string)) {
                this.B4 = 1;
            } else if ("result".equals(string)) {
                this.B4 = 2;
            } else if ("suggestion".equals(string)) {
                this.B4 = 3;
            } else if ("teach".equals(string)) {
                this.B4 = 4;
            } else if (ImagesContract.LOCAL.equals(string)) {
                this.B4 = 5;
            } else if ("history".equals(string)) {
                this.B4 = 6;
            } else {
                this.B4 = 0;
            }
            this.V3 = this.B4;
        }
        if (i16 == 147) {
            this.F2.post(new r(this, bundle.getInt("ret"), bundle.getLong("reqId"), bundle.getString("json", "")));
            return;
        }
        if (i16 != 100001) {
            if (i16 == 143) {
                this.F2.post(new k(this, bundle.getString("data")));
                return;
            }
            if (i16 != 144) {
                switch (i16) {
                    case 60:
                        if (!K9()) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebSearch.BaseSOSWebViewUI", "current state is not search", null);
                            break;
                        }
                        break;
                    case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                    case 62:
                        break;
                    default:
                        switch (i16) {
                            case 119:
                                String string2 = bundle.getString("fts_key_req_id");
                                String string3 = bundle.getString("fts_key_json_data");
                                boolean z16 = bundle.getBoolean("fts_key_new_query", true);
                                this.F2.post(new i(this, bundle.getBundle("fts_key_data"), string3, z16, string2));
                                break;
                            case 120:
                                this.F2.post(new l(this, bundle.getInt("fts_key_ret", 0), bundle.getString("fts_key_data")));
                                break;
                            case 121:
                                b9(new n(this, bundle.getInt("fts_key_teach_request_type", 0), bundle.getString("fts_key_json_data"), bundle.getInt("fts_key_is_cache_data", 0)));
                                break;
                            case 122:
                                String string4 = bundle.getString("fts_key_new_query");
                                String string5 = bundle.getString("fts_key_custom_query");
                                boolean z17 = bundle.getBoolean("fts_key_need_keyboard", false);
                                String string6 = bundle.getString("fts_key_tag_list");
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "onFTSSearchQueryChange: totalQuery: %s isInputChange %b, needSosEditTextToBeTouchOnly %b, isFromVoice %b", string4, Boolean.valueOf(z17), Boolean.valueOf(this.C4), Boolean.valueOf(this.P3));
                                ArrayList arrayList = new ArrayList();
                                try {
                                    if (!x8.K0(string6)) {
                                        JSONArray jSONArray = new JSONArray(string6);
                                        for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                                            JSONObject jSONObject = jSONArray.getJSONObject(i17);
                                            b0 b0Var = new b0(this);
                                            b0Var.f174343d = jSONObject.getString("tagName");
                                            b0Var.f174344e = jSONObject.getInt("tagType");
                                            b0Var.f174345f = jSONObject.getString("userName");
                                            arrayList.add(b0Var);
                                        }
                                    }
                                } catch (Exception unused) {
                                }
                                if (this.f174193s4 != null) {
                                    if (arrayList.size() > 0) {
                                        this.f174193s4.n(string5, arrayList);
                                    } else {
                                        this.f174193s4.n(string4, arrayList);
                                    }
                                }
                                if (z17) {
                                    this.F2.post(new o(this));
                                    break;
                                } else {
                                    SOSEditTextView sOSEditTextView = this.f174193s4;
                                    if (sOSEditTextView != null) {
                                        sOSEditTextView.d();
                                        break;
                                    }
                                }
                                break;
                            default:
                                switch (i16) {
                                    case 124:
                                        this.F2.post(new p(this, bundle.getString("fts_key_json_data")));
                                        break;
                                    case 125:
                                        this.F2.post(new q(this, bundle.getString("fts_key_sns_id"), bundle.getInt("fts_key_status", 0)));
                                        break;
                                    case 126:
                                        bundle.getString("fts_key_json_data");
                                        bundle.getBoolean("fts_key_new_query", true);
                                        HashMap map = new HashMap();
                                        for (String str : bundle.keySet()) {
                                            map.put(str, bundle.get(str));
                                        }
                                        this.F2.post(new g(this, map));
                                        break;
                                    case 127:
                                        b9(new j(this, bundle.getString("fts_key_json_data"), bundle.getString("fts_key_req_id")));
                                        break;
                                    default:
                                        super.E7(i16, bundle);
                                        break;
                                }
                        }
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public boolean E9() {
        return false;
    }

    @Override // q35.m
    public boolean G0() {
        ca(true);
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public void G9() throws UnsupportedEncodingException {
        super.G9();
        try {
            String strEncode = URLEncoder.encode(N9(), ProtocolPackage.ServerEncoding);
            MMSearchBoxActionKvReportStruct mMSearchBoxActionKvReportStruct = new MMSearchBoxActionKvReportStruct();
            mMSearchBoxActionKvReportStruct.f55993d = mMSearchBoxActionKvReportStruct.b("Query", strEncode, true);
            mMSearchBoxActionKvReportStruct.f55995f = this.K3;
            mMSearchBoxActionKvReportStruct.f56000k = 6010L;
            mMSearchBoxActionKvReportStruct.f56005p = mMSearchBoxActionKvReportStruct.b("SessionId", this.f174290r3, true);
            mMSearchBoxActionKvReportStruct.f56009t = System.currentTimeMillis();
            mMSearchBoxActionKvReportStruct.k();
            mMSearchBoxActionKvReportStruct.o();
        } catch (Exception unused) {
        }
    }

    @Override // ik4.b
    public void I5() {
        this.f174193s4.d();
        hideVKB();
    }

    public boolean K9() {
        return true;
    }

    public String M9() {
        return null;
    }

    public String N9() {
        return this.f174193s4.getInEditTextQuery();
    }

    public int O9() {
        return 0;
    }

    public String P9() {
        return "";
    }

    public JSONArray Q9() throws JSONException {
        List<q35.w> tagList = this.f174193s4.getTagList();
        JSONArray jSONArray = new JSONArray();
        Iterator<q35.w> it = tagList.iterator();
        while (it.hasNext()) {
            b0 b0Var = (b0) it.next();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("tagName", b0Var.f174343d);
                jSONObject.put("tagType", b0Var.f174344e);
                jSONObject.put("userName", b0Var.f174345f);
                jSONArray.put(jSONObject);
            } catch (JSONException unused) {
            }
        }
        return jSONArray;
    }

    @Override // q35.m
    public void R1(boolean z16) {
        if (!z16 || x8.K0(R9())) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "needSosEditTextToBeTouchOnly = %s, isFromVoice = %s.", Boolean.valueOf(this.C4), Boolean.valueOf(this.P3));
        if (this.C4) {
            return;
        }
        this.F2.post(new e(this));
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean R7() {
        return true;
    }

    public String R9() {
        SOSEditTextView sOSEditTextView = this.f174193s4;
        return sOSEditTextView != null ? sOSEditTextView.getTotalQuery() : "";
    }

    public void S9(List list) {
    }

    public boolean T9() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "isBackToHistory isHomePage = %s", Boolean.valueOf(this.f174197w4));
        List list = this.A4;
        return list != null && ((ArrayList) list).size() > 1;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public com.tencent.mm.plugin.webview.core.c3 U6() {
        com.tencent.mm.plugin.webview.core.c3 c3VarU6 = super.U6();
        c3VarU6.F(this.G4);
        return c3VarU6;
    }

    public void U9() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "onClickBackBtn isHomePage = %s", Boolean.valueOf(this.f174197w4));
        ba(false);
    }

    public void V9() {
        if (!this.f174194t4) {
            this.f174193s4.n("", null);
        }
        hideVKB();
        this.E4 = true;
        this.F2.post(new c(this));
        this.A4 = null;
        this.D4 = false;
        q9(ph4.a.f327353w, ph4.b.A);
    }

    public void W9() {
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
        if (this.f174193s4.k()) {
            return;
        }
        this.f174193s4.m();
        showVKB();
    }

    public void X9() {
    }

    public void Y9() {
    }

    public void Z9() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "onWebViewPageLoaded %b", Boolean.valueOf(this.f174289q3));
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void a8() {
        U9();
    }

    public void aa() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "onWebViewPageStartLoad", null);
    }

    public void ba(boolean z16) throws JSONException {
        hideVKB();
        x9();
        if (T9()) {
            ((ArrayList) this.A4).remove(0);
            f0 f0Var = (f0) ((ArrayList) this.A4).get(0);
            this.f174193s4.n(f0Var.f174384b, f0Var.f174385c);
            this.F2.post(new a(this, f0Var));
            return;
        }
        List list = this.A4;
        if ((list == null || ((ArrayList) list).size() <= 1) && this.f174295w3 && !this.f174193s4.getTotalQuery().isEmpty()) {
            List list2 = this.A4;
            if (list2 != null && !((ArrayList) list2).isEmpty()) {
                ((ArrayList) this.A4).clear();
            }
            this.f174193s4.e();
            this.f174193s4.d();
            return;
        }
        if (!this.D4) {
            if (z16) {
                q9(ph4.a.f327353w, ph4.b.f327371w);
            } else {
                q9(ph4.a.f327353w, ph4.b.f327373y);
            }
            finish();
            return;
        }
        boolean zK0 = x8.K0(this.O3);
        HashMap map = this.f174203b4;
        if (zK0) {
            map.put("query", N9());
        } else {
            map.put("query", this.O3);
        }
        map.put("exittype", "3");
        V9();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean c7() {
        return false;
    }

    public void ca(boolean z16) {
        int i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "shouldReturnStartSearch, isKeyBoardSearch: ".concat(z16 ? "YES" : "NO"), null);
        this.f174193s4.d();
        hideVKB();
        if (x8.K0(this.f174193s4.getRecommendSearchHint()) || R9().length() > 0) {
            i16 = 0;
        } else {
            SOSEditTextView sOSEditTextView = this.f174193s4;
            sOSEditTextView.n(sOSEditTextView.getRecommendSearchHint(), this.f174193s4.getTagList());
            i16 = 1;
        }
        if (R9().length() > 0) {
            this.F2.post(new f(this, i16, z16));
            hideVKB();
            this.D4 = true;
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public void n9(int i16, String str, Map map) {
        int i17 = this.N3;
        this.N3 = i16;
        if (i17 != i16) {
            Y9();
        }
        if (this.A4 == null) {
            this.A4 = new ArrayList();
        }
        boolean z16 = false;
        if (R9().length() > 0) {
            f0 f0Var = new f0(this);
            f0Var.f174386d = this.N3;
            f0Var.f174385c = new ArrayList(this.f174193s4.getTagList());
            f0Var.f174384b = this.f174193s4.getInEditTextQuery();
            f0Var.f174383a = this.f174193s4.getTotalQuery();
            if (this.A4.size() == 0) {
                this.A4.add(f0Var);
            } else if (!f0Var.equals((f0) this.A4.get(0))) {
                this.A4.add(0, f0Var);
            }
            S9(this.A4);
        }
        List list = this.A4;
        if (list == null || list.isEmpty()) {
            return;
        }
        f0 f0Var2 = (f0) this.A4.get(0);
        f0 f0Var3 = new f0(this);
        f0Var3.f174386d = i16;
        f0Var3.f174383a = str;
        f0Var3.f174387e = map;
        if (f0Var2 != null) {
            boolean z17 = true;
            if (f0Var2 != f0Var3) {
                if (i16 == f0Var2.f174386d && str.trim().equals(f0Var2.f174383a.trim())) {
                    z16 = true;
                }
                z17 = z16;
            }
            if (z17) {
                f0Var2.f174387e = map;
            }
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        boolean zK0 = x8.K0(this.O3);
        HashMap map = this.f174203b4;
        if (zK0) {
            map.put("query", N9());
        } else {
            map.put("query", this.O3);
        }
        map.put("exittype", "4");
        ba(true);
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
        SOSEditTextView sOSEditTextView = this.f174193s4;
        if (sOSEditTextView != null) {
            if (!sOSEditTextView.k()) {
                this.f174193s4.m();
                showVKB();
            }
            this.f174193s4.setHint(M9());
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f174194t4 = getIntent().getBooleanExtra("ftsInitToSearch", false);
        this.f174195u4 = getIntent().getBooleanExtra("ftsNeedShowCamera", true);
        this.f174196v4 = getIntent().getBooleanExtra("need_show_query_first", false);
        this.f174197w4 = "1".equals(i9().get("isHomePage"));
        this.C4 = getIntent().getBooleanExtra("fts_need_sos_edittext_tobe_touch_only", false);
        getSupportActionBar().o();
        this.f174190p4 = findViewById(R.id.mfi);
        this.f174191q4 = findViewById(R.id.mek);
        this.f174192r4 = findViewById(R.id.mde);
        this.f174189o4 = findViewById(R.id.mel);
        SOSEditTextView sOSEditTextView = (SOSEditTextView) findViewById(R.id.ndt);
        this.f174193s4 = sOSEditTextView;
        sOSEditTextView.setFtsEditTextListener(this);
        this.f174193s4.setHint(M9());
        this.f174193s4.setCancelTextViewClickListener(new m(this));
        if (this.f174193s4.getEditText() != null) {
            this.f174193s4.getEditText().setText(this.O3);
        }
        this.f174198x4 = (ImageView) findViewById(R.id.aa8);
        this.f174199y4 = (ImageView) findViewById(R.id.msh);
        if (this.C4) {
            View view = this.f174192r4;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/BaseSOSWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/BaseSOSWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f174193s4.setFocusable(false);
            this.f174193s4.d();
            View view2 = this.f174191q4;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/BaseSOSWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/fts/BaseSOSWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = this.f174190p4;
            if (view3 != null) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/BaseSOSWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/webview/ui/tools/fts/BaseSOSWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f174190p4.setOnClickListener(new t(this));
                this.f174193s4.setCancelTextViewCallback(new u(this));
            }
            this.f174193s4.setForceDisable(true);
            this.f174193s4.f();
            View view4 = this.f174189o4;
            if (view4 != null) {
                view4.setBackgroundDrawable(getResources().getDrawable(R.drawable.b3b));
            }
            if (this.f174193s4.getSearchBarCancelTextContainer() != null) {
                this.f174193s4.getSearchBarCancelTextContainer().postDelayed(new v(this), 200L);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "searchInputLayout = " + this.f174189o4 + ", searchSosEditTextMask = " + this.f174190p4, null);
        } else {
            View view5 = this.f174190p4;
            if (view5 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/BaseSOSWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/webview/ui/tools/fts/BaseSOSWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        this.f174198x4.setOnClickListener(new w(this));
        this.f173760g.setOnTouchListener(new x(this));
        if (this.D3) {
            getContentView().postDelayed(new y(this), 128L);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "oncreate isNeedShowCamera = " + this.f174195u4, null);
        if (!this.f174195u4) {
            this.f174193s4.setNeedForceHideCameraIcon(true);
            this.f174193s4.setCommonRightImageButtonVisibile(8);
        }
        l7 l7Var = this.P2;
        if (l7Var != null) {
            l7Var.e(true);
        }
        int i16 = this.f174296x3;
        if (i16 == 1) {
            this.f174193s4.getEditText().setHintTextColor(is4.a.d(this, R.color.BW_100_Alpha_0_3));
            this.f174193s4.getEditText().setTextColor(is4.a.d(this, R.color.BW_100_Alpha_0_8));
        } else if (i16 == 2) {
            this.f174193s4.getEditText().setHintTextColor(is4.a.d(this, R.color.UN_BW_0_Alpha_0_3));
            this.f174193s4.getEditText().setTextColor(is4.a.d(this, R.color.UN_BW_0_Alpha_0_9));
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
        e0 e0Var = this.G4;
        c3Var.N0(e0Var);
        this.C1.L0(e0Var.f174372b);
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "onEditTextChange %s %s %s %s %s %s", str, str2, this.Q3, nVar, Boolean.valueOf(this.C4), Boolean.valueOf(this.P3));
        if (this.P3 && (x8.K0(this.Q3) || !this.Q3.contentEquals(str))) {
            this.P3 = false;
        }
        if (nVar == q35.n.UserInput || nVar == q35.n.ClearText) {
            this.F2.post(new d(this));
        } else if (nVar == q35.n.SetText && this.f174193s4.k()) {
            this.f174193s4.q();
        }
    }
}
