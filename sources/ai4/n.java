package ai4;

import ah0.v;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WCTopicSearchShareActionReportStruct;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.plugin.websearch.webview.WebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.search.FTSEditTextView;
import java.util.List;
import mh4.e3;
import nt0.kc;
import q35.w;
import ti4.q;
import ti4.r;
import ti4.s;
import ti4.t;
import ti4.y;
import wk5.n0;
import wq4.be3;
import wq4.u66;

/* loaded from: classes9.dex */
public final class n implements b, q35.m {

    /* renamed from: d */
    public final l f3689d;

    /* renamed from: e */
    public final u66 f3690e;

    /* renamed from: f */
    public final a f3691f;

    /* renamed from: g */
    public final String f3692g;

    /* renamed from: h */
    public final FTSEditTextView f3693h;

    /* renamed from: i */
    public final zh4.a f3694i;

    /* renamed from: m */
    public final zh4.e f3695m;

    /* renamed from: n */
    public final WebSearchWebView f3696n;

    public n(l dialog, u66 homeContext, a listener, View dialogView) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(dialog, "dialog");
        kotlin.jvm.internal.o.g(homeContext, "homeContext");
        kotlin.jvm.internal.o.g(listener, "listener");
        kotlin.jvm.internal.o.g(dialogView, "dialogView");
        this.f3689d = dialog;
        this.f3690e = homeContext;
        this.f3691f = listener;
        this.f3692g = "MicroMsg.WebSearch.TagSearchMainTab";
        View viewFindViewById = dialogView.findViewById(R.id.j9b);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = dialogView.findViewById(R.id.gfl);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        FTSEditTextView fTSEditTextView = (FTSEditTextView) viewFindViewById2;
        this.f3693h = fTSEditTextView;
        zh4.a aVar = new zh4.a(this);
        this.f3694i = aVar;
        this.f3695m = new zh4.e(this);
        WebSearchWebView webSearchWebView = new WebSearchWebView(I());
        this.f3696n = webSearchWebView;
        fTSEditTextView.g();
        fTSEditTextView.setFtsEditTextListener(this);
        fTSEditTextView.m();
        fTSEditTextView.s();
        fTSEditTextView.setHint(fTSEditTextView.getContext().getResources().getString(R.string.y8));
        webSearchWebView.U0(new q(), new r(6));
        webSearchWebView.addJavascriptInterface(aVar, "tagWebSearchJSApi");
        ((FrameLayout) viewFindViewById).addView(webSearchWebView);
        m2.j("MicroMsg.WebSearch.TagSearchMainTab", "start to load url %s", homeContext.f411375g);
        webSearchWebView.loadUrl(homeContext.f411375g);
    }

    @Override // ti4.n
    public void D4(String query, boolean z16) {
        kotlin.jvm.internal.o.g(query, "query");
        FTSEditTextView fTSEditTextView = this.f3693h;
        fTSEditTextView.n(query, null);
        if (!z16) {
            fTSEditTextView.d();
            fTSEditTextView.h();
            return;
        }
        fTSEditTextView.m();
        fTSEditTextView.r();
        String totalQuery = fTSEditTextView.getTotalQuery();
        kotlin.jvm.internal.o.f(totalQuery, "getTotalQuery(...)");
        String inEditTextQuery = fTSEditTextView.getInEditTextQuery();
        kotlin.jvm.internal.o.f(inEditTextQuery, "getInEditTextQuery(...)");
        this.f3694i.r(totalQuery, inEditTextQuery);
    }

    @Override // ai4.b
    public void E(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        this.f3689d.y(id6);
    }

    @Override // q35.m
    public boolean G0() {
        FTSEditTextView fTSEditTextView = this.f3693h;
        String totalQuery = fTSEditTextView.getTotalQuery();
        if (totalQuery != null) {
            String string = n0.q0(totalQuery).toString();
            if (!(!(string == null || string.length() == 0))) {
                totalQuery = null;
            }
            if (totalQuery != null) {
                String inEditTextQuery = fTSEditTextView.getInEditTextQuery();
                kotlin.jvm.internal.o.f(inEditTextQuery, "getInEditTextQuery(...)");
                this.f3694i.s(totalQuery, inEditTextQuery, 0);
                fTSEditTextView.h();
            }
        }
        return false;
    }

    @Override // ti4.o
    public Context I() {
        Context context = this.f3689d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return context;
    }

    @Override // q35.m
    public void R1(boolean z16) {
        if (z16) {
            FTSEditTextView fTSEditTextView = this.f3693h;
            String totalQuery = fTSEditTextView.getTotalQuery();
            kotlin.jvm.internal.o.f(totalQuery, "getTotalQuery(...)");
            String inEditTextQuery = fTSEditTextView.getInEditTextQuery();
            kotlin.jvm.internal.o.f(inEditTextQuery, "getInEditTextQuery(...)");
            this.f3694i.r(totalQuery, inEditTextQuery);
        }
    }

    @Override // q35.m
    public void X4(int i16, w wVar) {
    }

    @Override // ai4.b
    public void Y4(String tag, String sessionId, String searchId, String requestId) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(searchId, "searchId");
        kotlin.jvm.internal.o.g(requestId, "requestId");
        v.V(new m(this, tag));
        WCTopicSearchShareActionReportStruct wCTopicSearchShareActionReportStruct = new WCTopicSearchShareActionReportStruct();
        wCTopicSearchShareActionReportStruct.f59234d = 4L;
        wCTopicSearchShareActionReportStruct.f59235e = kc.e();
        wCTopicSearchShareActionReportStruct.f59236f = 2L;
        wCTopicSearchShareActionReportStruct.f59237g = wCTopicSearchShareActionReportStruct.b("ResultQuery", tag, true);
        u66 u66Var = this.f3690e;
        wCTopicSearchShareActionReportStruct.f59238h = d3.E4(u66Var.f411380o) ? 2L : 1L;
        wCTopicSearchShareActionReportStruct.f59239i = wCTopicSearchShareActionReportStruct.b("ShareSceneId", u66Var.f411380o, true);
        wCTopicSearchShareActionReportStruct.f59240j = wCTopicSearchShareActionReportStruct.b("ShareSessionId", sessionId, true);
        wCTopicSearchShareActionReportStruct.f59241k = wCTopicSearchShareActionReportStruct.b("ShareSearchId", searchId, true);
        wCTopicSearchShareActionReportStruct.f59242l = wCTopicSearchShareActionReportStruct.b("ShareRequestId", requestId, true);
        wCTopicSearchShareActionReportStruct.f59243m = wCTopicSearchShareActionReportStruct.b("ShareDocId", "", true);
        wCTopicSearchShareActionReportStruct.k();
        e3.m(wCTopicSearchShareActionReportStruct);
    }

    @Override // ai4.b
    public void Z0(u66 moreContext) {
        kotlin.jvm.internal.o.g(moreContext, "moreContext");
        l lVar = this.f3689d;
        lVar.getClass();
        v.V(new k(lVar, moreContext));
    }

    @Override // ti4.o
    public ti4.l c() {
        return this.f3694i;
    }

    @Override // ti4.o
    public ti4.a d() {
        return this.f3695m;
    }

    @Override // vh4.c
    public BaseWebSearchWebView getWebView() {
        return this.f3696n;
    }

    @Override // ti4.o
    public void hideVKB() {
        FTSEditTextView fTSEditTextView = this.f3693h;
        fTSEditTextView.m();
        fTSEditTextView.h();
    }

    @Override // ti4.o
    public Object o4() {
        return this.f3690e;
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
        FTSEditTextView fTSEditTextView = this.f3693h;
        fTSEditTextView.m();
        fTSEditTextView.r();
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        if (nVar == q35.n.UserInput || nVar == q35.n.ClearText) {
            FTSEditTextView fTSEditTextView = this.f3693h;
            String totalQuery = fTSEditTextView.getTotalQuery();
            kotlin.jvm.internal.o.f(totalQuery, "getTotalQuery(...)");
            String inEditTextQuery = fTSEditTextView.getInEditTextQuery();
            kotlin.jvm.internal.o.f(inEditTextQuery, "getInEditTextQuery(...)");
            this.f3694i.r(totalQuery, inEditTextQuery);
        }
    }

    @Override // ti4.o
    public void showVKB() {
        this.f3693h.r();
    }

    @Override // ai4.b
    public void u2(be3 shareContent, Bitmap bitmap, String str) {
        kotlin.jvm.internal.o.g(shareContent, "shareContent");
        this.f3689d.w(shareContent, bitmap, str);
    }

    @Override // ti4.m, ti4.o
    public t c() {
        return this.f3694i;
    }

    @Override // ti4.m, ti4.o
    public s d() {
        return this.f3695m;
    }

    @Override // ti4.n, ti4.m, ti4.o
    public y c() {
        return this.f3694i;
    }

    @Override // ti4.n, ti4.m, ti4.o
    public ti4.v d() {
        return this.f3695m;
    }

    @Override // ai4.b, ti4.n, ti4.m, ti4.o
    public zh4.a c() {
        return this.f3694i;
    }

    @Override // ai4.b, ti4.n, ti4.m, ti4.o
    public zh4.e d() {
        return this.f3695m;
    }
}
