package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.Message;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class o2 extends gt4.b {

    /* renamed from: e */
    public final /* synthetic */ q2 f174526e;

    public o2(q2 q2Var, w1 w1Var) {
        this.f174526e = q2Var;
    }

    @Override // gt4.b, gt4.c
    public void a() {
        super.a();
        q2 q2Var = this.f174526e;
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = q2Var.f174560n;
        fTSSOSHomeWebViewUI.f174189o4.setPadding(fTSSOSHomeWebViewUI.Y4, 0, 0, 0);
        q2Var.f174560n.f174189o4.setX(0.0f);
        q2Var.f174560n.f174189o4.setY(0.0f);
        q2Var.f174560n.f174193s4.f();
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI2 = q2Var.f174560n;
        if (!fTSSOSHomeWebViewUI2.f174248d5) {
            View view = fTSSOSHomeWebViewUI2.R4;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$SosHomeStateMachine$SearchWithFocusNoResultState", "enter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$SosHomeStateMachine$SearchWithFocusNoResultState", "enter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        q2Var.f174560n.ua(0);
        q2Var.f174560n.f174193s4.setSearchBarCancelTextContainerVisibile(0);
        q2Var.f174560n.f174193s4.setCommonRightImageButtonVisibile(0);
        q2Var.f174560n.pa(8);
    }

    @Override // gt4.b, gt4.c
    public void b() {
        super.b();
        this.f174526e.f174560n.A9(Boolean.FALSE);
    }

    @Override // gt4.c
    public boolean c(Message message) throws JSONException {
        int i16 = message.what;
        q2 q2Var = this.f174526e;
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("LogStateTransitionState", "SearchWithFocusState processMessage = MSG_SEARCH_KEY_DOWN.", null);
            if (q2Var.f174560n.R9().length() <= 0) {
                return false;
            }
            q2Var.f174560n.f174193s4.f();
            q2Var.f174560n.f174193s4.d();
            q2Var.p(q2Var.f174558i);
            return false;
        }
        if (i16 == 2) {
            FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = q2Var.f174560n;
            if (fTSSOSHomeWebViewUI.f174194t4) {
                fTSSOSHomeWebViewUI.finish();
                return false;
            }
            j5 j5Var = fTSSOSHomeWebViewUI.O4;
            z4 z4Var = z4.Init;
            if (z4Var != j5Var.f174334q) {
                j5Var.a();
                j5Var.f174334q = z4Var;
            }
            FTSSOSHomeWebViewUI.da(q2Var.f174560n, z4Var);
            return false;
        }
        if (i16 == 5) {
            if (!q2Var.f174560n.f174193s4.getEditText().hasFocus()) {
                return false;
            }
            q2Var.p(q2Var.f174557h);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15521, Integer.valueOf(q2Var.f174560n.K3), 2, q2Var.f174560n.f174193s4.getInEditTextQuery(), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(q2Var.f174560n.N3));
            return false;
        }
        if (i16 == 9) {
            q2Var.p(q2Var.f174556g);
            return false;
        }
        if (i16 != 10 || q2Var.f174560n.R9().length() <= 0) {
            return false;
        }
        q2Var.p(q2Var.f174558i);
        return false;
    }

    @Override // gt4.c, gt4.a
    public String getName() {
        return "SearchWithFocusNoResultState";
    }
}
