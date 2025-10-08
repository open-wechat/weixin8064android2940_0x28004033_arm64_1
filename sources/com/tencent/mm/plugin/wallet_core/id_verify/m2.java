package com.tencent.mm.plugin.wallet_core.id_verify;

import wq4.l75;

/* loaded from: classes10.dex */
public class m2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169400d;

    public m2(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169400d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        l75 l75Var = (l75) obj;
        if (l75Var == null) {
            return;
        }
        WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = this.f169400d;
        aa5.b logicDelegate = wcPayRealnameVerifyIdInputUI.f169264g.getLogicDelegate();
        if (logicDelegate instanceof z95.n) {
            ((z95.n) logicDelegate).f(l75Var.f403820d.f413185d);
        }
        int i16 = l75Var.f403820d.f413185d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "change cre type: %s", Integer.valueOf(i16));
        wcPayRealnameVerifyIdInputUI.f169264g.setText("");
        aa5.b logicDelegate2 = wcPayRealnameVerifyIdInputUI.f169264g.getLogicDelegate();
        if (logicDelegate2 instanceof z95.n) {
            ((z95.n) logicDelegate2).f(i16);
        }
        p3 p3Var = wcPayRealnameVerifyIdInputUI.B;
        p3Var.f169452s.setValue("");
        p3Var.f169453t.setValue("");
        p3Var.f169454u.setValue(0);
        p3Var.f169455v.setValue("");
        p3Var.f169456w.setValue("");
        p3Var.f169457x.setValue("");
        wcPayRealnameVerifyIdInputUI.f169263f.setText(l75Var.f403820d.f413186e);
        if (l75Var.f403827n) {
            wcPayRealnameVerifyIdInputUI.f169267m.setVisibility(0);
        } else {
            wcPayRealnameVerifyIdInputUI.f169267m.setVisibility(8);
        }
        if (l75Var.f403825i) {
            wcPayRealnameVerifyIdInputUI.f169271q.setVisibility(0);
        } else {
            wcPayRealnameVerifyIdInputUI.f169271q.setVisibility(8);
        }
        if (l75Var.f403824h) {
            wcPayRealnameVerifyIdInputUI.f169269o.setVisibility(0);
        } else {
            wcPayRealnameVerifyIdInputUI.f169269o.setVisibility(8);
        }
        if (l75Var.f403826m) {
            wcPayRealnameVerifyIdInputUI.f169270p.setVisibility(0);
        } else {
            wcPayRealnameVerifyIdInputUI.f169270p.setVisibility(8);
        }
        if (l75Var.f403821e) {
            wcPayRealnameVerifyIdInputUI.f169265h.setVisibility(0);
        } else {
            wcPayRealnameVerifyIdInputUI.f169265h.setVisibility(8);
        }
        if (l75Var.f403823g) {
            wcPayRealnameVerifyIdInputUI.f169268n.setVisibility(0);
        } else {
            wcPayRealnameVerifyIdInputUI.f169268n.setVisibility(8);
        }
        if (l75Var.f403828o) {
            wcPayRealnameVerifyIdInputUI.f169272r.setVisibility(0);
        } else {
            wcPayRealnameVerifyIdInputUI.f169272r.setVisibility(8);
        }
        if (l75Var.f403829p) {
            wcPayRealnameVerifyIdInputUI.f169273s.setVisibility(0);
        } else {
            wcPayRealnameVerifyIdInputUI.f169273s.setVisibility(8);
        }
        if (l75Var.f403822f) {
            wcPayRealnameVerifyIdInputUI.A = true;
            wcPayRealnameVerifyIdInputUI.f169266i.setVisibility(0);
        } else {
            wcPayRealnameVerifyIdInputUI.f169266i.setVisibility(8);
        }
        if (i16 == 1) {
            wcPayRealnameVerifyIdInputUI.setEditFocusListener(wcPayRealnameVerifyIdInputUI.f169264g, 1, false, false, false);
            return;
        }
        if (i16 == 2) {
            wcPayRealnameVerifyIdInputUI.setEditFocusListener(wcPayRealnameVerifyIdInputUI.f169264g, 1, true, false, false);
            return;
        }
        if (i16 == 5) {
            wcPayRealnameVerifyIdInputUI.setEditFocusListener(wcPayRealnameVerifyIdInputUI.f169264g, 1, true, false, false);
        } else if (i16 != 9) {
            wcPayRealnameVerifyIdInputUI.setEditFocusListener(wcPayRealnameVerifyIdInputUI.f169264g, 1, true, false, false);
        } else {
            wcPayRealnameVerifyIdInputUI.setEditFocusListener(wcPayRealnameVerifyIdInputUI.f169264g, 1, true, false, false);
        }
    }
}
