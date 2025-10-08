package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class m2 extends gt4.b {

    /* renamed from: e */
    public final /* synthetic */ q2 f174502e;

    public m2(q2 q2Var, w1 w1Var) {
        this.f174502e = q2Var;
    }

    @Override // gt4.b, gt4.c
    public void a() {
        super.a();
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174502e.f174560n;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "setInitStatus originInputX:%f, currentInputX:%f isPageLoadFinish:%b isWebViewPreloaded:%b", Float.valueOf(fTSSOSHomeWebViewUI.P4), Float.valueOf(fTSSOSHomeWebViewUI.f174189o4.getX()), Boolean.valueOf(fTSSOSHomeWebViewUI.F4), Boolean.valueOf(fTSSOSHomeWebViewUI.f174289q3));
        float f16 = fTSSOSHomeWebViewUI.P4;
        if (f16 > 0.0f) {
            fTSSOSHomeWebViewUI.f174189o4.setX(f16);
        }
        float f17 = fTSSOSHomeWebViewUI.Q4;
        if (f17 > 0.0f) {
            fTSSOSHomeWebViewUI.f174189o4.setY(f17);
        }
        View view = fTSSOSHomeWebViewUI.f174189o4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "setInitStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "setInitStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        fTSSOSHomeWebViewUI.S4.setBackgroundColor(fTSSOSHomeWebViewUI.getResources().getColor(R.color.aac));
        View view2 = fTSSOSHomeWebViewUI.H4;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "setInitStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "setInitStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        fTSSOSHomeWebViewUI.ua(8);
        if (eo.h.c(23)) {
            fTSSOSHomeWebViewUI.o9(fTSSOSHomeWebViewUI.getResources().getColor(R.color.aac));
        }
        fTSSOSHomeWebViewUI.f174193s4.setClearBtnVisable(8);
        fTSSOSHomeWebViewUI.f174193s4.g();
        fTSSOSHomeWebViewUI.f174189o4.setPadding(0, 0, 0, 0);
        fTSSOSHomeWebViewUI.N3 = 0;
        fTSSOSHomeWebViewUI.f174253i5 = "";
        fTSSOSHomeWebViewUI.Y9();
        fTSSOSHomeWebViewUI.f174193s4.d();
        fTSSOSHomeWebViewUI.f174193s4.setHint(fTSSOSHomeWebViewUI.M9());
        fTSSOSHomeWebViewUI.f174193s4.setSearchBarCancelTextContainerVisibile(8);
        fTSSOSHomeWebViewUI.f174193s4.setCommonRightImageButtonVisibile(0);
        fTSSOSHomeWebViewUI.pa(8);
        MMWebView mMWebView = fTSSOSHomeWebViewUI.f173760g;
        if (mMWebView != null) {
            View view3 = mMWebView.getView();
            view3.setOnTouchListener(new m1(fTSSOSHomeWebViewUI, view3));
        }
        fTSSOSHomeWebViewUI.wa(true);
    }

    @Override // gt4.b, gt4.c
    public void b() {
        super.b();
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174502e.f174560n;
        fTSSOSHomeWebViewUI.S4.setBackgroundColor(fTSSOSHomeWebViewUI.getResources().getColor(R.color.a9e));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00f4  */
    @Override // gt4.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(android.os.Message r8) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.fts.m2.c(android.os.Message):boolean");
    }

    @Override // gt4.c, gt4.a
    public String getName() {
        return "InitSate";
    }
}
