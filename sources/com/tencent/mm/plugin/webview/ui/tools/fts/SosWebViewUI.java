package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import com.tencent.mm.autogen.mmdata.rpt.FTSRelatedSugH5ReportStruct;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.xweb.WebView;
import nt0.kc;

/* loaded from: classes6.dex */
public class SosWebViewUI extends WebViewUI {
    public static final /* synthetic */ int A3 = 0;

    /* renamed from: q3, reason: collision with root package name */
    public boolean f174299q3 = false;

    /* renamed from: r3, reason: collision with root package name */
    public int f174300r3 = 0;

    /* renamed from: s3, reason: collision with root package name */
    public int f174301s3 = 0;

    /* renamed from: t3, reason: collision with root package name */
    public int f174302t3 = 0;

    /* renamed from: u3, reason: collision with root package name */
    public String f174303u3 = "";

    /* renamed from: v3, reason: collision with root package name */
    public final FTSRelatedSugH5ReportStruct f174304v3 = new FTSRelatedSugH5ReportStruct();

    /* renamed from: w3, reason: collision with root package name */
    public boolean f174305w3 = false;

    /* renamed from: x3, reason: collision with root package name */
    public int f174306x3 = 0;

    /* renamed from: y3, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f174307y3 = new m5(this, Looper.getMainLooper());

    /* renamed from: z3, reason: collision with root package name */
    public final o5 f174308z3 = new o5(this);

    public static void Z8(SosWebViewUI sosWebViewUI, String str, int i16) {
        String[] strArrSplit;
        if (sosWebViewUI.f174299q3 || sosWebViewUI.f174300r3 == 0) {
            return;
        }
        sosWebViewUI.f174299q3 = true;
        if (x8.K0(sosWebViewUI.P) || !sosWebViewUI.P.startsWith("wes") || (strArrSplit = sosWebViewUI.P.split("#")) == null || strArrSplit.length < 5) {
            return;
        }
        if (sosWebViewUI.f174302t3 == 0) {
            sosWebViewUI.f174302t3 = 200;
        }
        StringBuffer stringBuffer = new StringBuffer("deadlinks=1&scene=");
        stringBuffer.append(sosWebViewUI.f174300r3);
        stringBuffer.append("&searchid=");
        stringBuffer.append(strArrSplit[1]);
        stringBuffer.append("&businesstype=");
        stringBuffer.append(strArrSplit[2]);
        stringBuffer.append("&docid=");
        stringBuffer.append(strArrSplit[3]);
        stringBuffer.append("&subtype=");
        stringBuffer.append(sosWebViewUI.f174301s3);
        stringBuffer.append("&contentlength=");
        stringBuffer.append(str.length());
        stringBuffer.append("&status=");
        stringBuffer.append(sosWebViewUI.f174302t3);
        stringBuffer.append("&httpstatus=");
        stringBuffer.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.SosWebViewUI", "reportHtmlStatus %s", stringBuffer.toString());
        Bundle bundle = new Bundle();
        bundle.putString("reportString", stringBuffer.toString());
        try {
            sosWebViewUI.B1.q6(8, bundle);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.SosWebViewUI", e16, "reportHtmlStatus", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public com.tencent.mm.plugin.webview.core.c3 U6() {
        com.tencent.mm.plugin.webview.core.c3 c3VarU6 = super.U6();
        c3VarU6.F(this.f174308z3);
        return c3VarU6;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean a7() {
        return !getIntent().getBooleanExtra("disable_minimize", false);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void j8(WebView webView, String str) {
        super.j8(webView, str);
        if (this.f174305w3) {
            this.f174306x3++;
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f173760g.addJavascriptInterface(new p5(this), "SosJSApi");
        this.f174300r3 = getIntent().getIntExtra("from_scence", 0);
        this.f174301s3 = getIntent().getIntExtra("subtype", 0);
        this.f174303u3 = getIntent().getStringExtra("rawUrl");
        String stringExtra = getIntent().getStringExtra("key_init_url");
        boolean z16 = stringExtra != null;
        this.f174305w3 = z16;
        if (z16) {
            long jC = kc.c();
            FTSRelatedSugH5ReportStruct fTSRelatedSugH5ReportStruct = this.f174304v3;
            fTSRelatedSugH5ReportStruct.f53364e = jC;
            fTSRelatedSugH5ReportStruct.f53366g = fTSRelatedSugH5ReportStruct.b("InitUrl", stringExtra.replace(",", "!"), true);
            String stringExtra2 = getIntent().getStringExtra("key_search_query");
            fTSRelatedSugH5ReportStruct.f53363d = fTSRelatedSugH5ReportStruct.b("Query", stringExtra2 == null ? "" : stringExtra2.replace(",", "!"), true);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        this.f173760g.removeJavascriptInterface("SosJSApi");
        com.tencent.mm.plugin.webview.core.c3 c3Var = this.C1;
        o5 o5Var = this.f174308z3;
        c3Var.N0(o5Var);
        this.C1.L0(o5Var.f174530b);
        if (this.f174305w3) {
            long activityBrowseTimeMs = getActivityBrowseTimeMs();
            FTSRelatedSugH5ReportStruct fTSRelatedSugH5ReportStruct = this.f174304v3;
            fTSRelatedSugH5ReportStruct.f53365f = activityBrowseTimeMs;
            fTSRelatedSugH5ReportStruct.f53367h = this.f174306x3;
            fTSRelatedSugH5ReportStruct.k();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.SosWebViewUI", "FTSRelatedSugH5ReportStruct.report url : %s, enterTime : %d, stayTime : %d, getQuery : %s ,id : %d, pageChangeCount : %d.", fTSRelatedSugH5ReportStruct.f53366g, Long.valueOf(fTSRelatedSugH5ReportStruct.f53364e), Long.valueOf(fTSRelatedSugH5ReportStruct.f53365f), fTSRelatedSugH5ReportStruct.f53363d, 22251, Integer.valueOf(this.f174306x3));
        }
        super.onDestroy();
    }
}
