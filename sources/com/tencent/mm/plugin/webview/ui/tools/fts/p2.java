package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.Message;
import android.text.TextUtils;
import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class p2 extends gt4.b {

    /* renamed from: e */
    public final /* synthetic */ q2 f174544e;

    public p2(q2 q2Var, w1 w1Var) {
        this.f174544e = q2Var;
    }

    @Override // gt4.b, gt4.c
    public void a() {
        super.a();
        q2 q2Var = this.f174544e;
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = q2Var.f174560n;
        int i16 = FTSSOSHomeWebViewUI.f174244y5;
        fTSSOSHomeWebViewUI.wa(true);
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI2 = q2Var.f174560n;
        fTSSOSHomeWebViewUI2.f174189o4.setPadding(fTSSOSHomeWebViewUI2.Y4, 0, 0, 0);
        q2Var.f174560n.f174189o4.setX(0.0f);
        q2Var.f174560n.f174189o4.setY(0.0f);
        q2Var.f174560n.f174193s4.setSearchBarCancelTextContainerVisibile(8);
        q2Var.f174560n.f174193s4.setCommonRightImageButtonVisibile(8);
        q2Var.f174560n.pa(0);
        q2Var.f174560n.ua(0);
        if (!q2Var.f174560n.f174193s4.k()) {
            q2Var.f174560n.f174193s4.m();
            q2Var.f174560n.showVKB();
        }
        if (eo.h.c(23)) {
            qt4.d.f();
            FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI3 = q2Var.f174560n;
            fTSSOSHomeWebViewUI3.o9(fTSSOSHomeWebViewUI3.getResources().getColor(R.color.aaw));
        }
        if (TextUtils.isEmpty(q2Var.f174560n.N9())) {
            return;
        }
        q2Var.f174560n.f174193s4.q();
    }

    @Override // gt4.b, gt4.c
    public void b() {
        super.b();
        q2 q2Var = this.f174544e;
        q2Var.f174560n.A9(Boolean.FALSE);
        q2Var.f174560n.pa(8);
    }

    @Override // gt4.c
    public boolean c(Message message) throws JSONException {
        int i16 = message.what;
        q2 q2Var = this.f174544e;
        if (i16 == 0 || i16 == 11) {
            com.tencent.mm.sdk.platformtools.m2.j("LogStateTransitionState", "SearchWithFocusState processMessage = %d.", Integer.valueOf(i16));
            if (q2Var.f174560n.R9().length() <= 0) {
                return false;
            }
            q2Var.p(q2Var.f174558i);
            return false;
        }
        if (i16 == 2) {
            FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = q2Var.f174560n;
            if (fTSSOSHomeWebViewUI.f174194t4) {
                fTSSOSHomeWebViewUI.finish();
                return false;
            }
            h5 h5Var = fTSSOSHomeWebViewUI.N4;
            z4 z4Var = z4.Init;
            h5Var.a(z4Var);
            FTSSOSHomeWebViewUI.da(q2Var.f174560n, z4Var);
            return false;
        }
        if (i16 == 3 || i16 == 4) {
            q2Var.p(q2Var.f174556g);
            return false;
        }
        if (i16 != 5) {
            return false;
        }
        if (q2Var.f174560n.f174193s4.getEditText().hasFocus()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15521, Integer.valueOf(q2Var.f174560n.K3), 2, q2Var.f174560n.f174193s4.getInEditTextQuery(), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(q2Var.f174560n.N3));
            return false;
        }
        q2Var.p(q2Var.f174558i);
        return false;
    }

    @Override // gt4.c, gt4.a
    public String getName() {
        return "SearchWithFocusState";
    }
}
