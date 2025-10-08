package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class b7 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c7 f68394d;

    public b7(c7 c7Var) {
        this.f68394d = c7Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        PaylistAAUI paylistAAUI = this.f68394d.f68404d.f68424e;
        int i17 = PaylistAAUI.S;
        paylistAAUI.hideLoading();
        Dialog dialog = paylistAAUI.f68358o;
        if (dialog != null && dialog.isShowing()) {
            paylistAAUI.f68358o.dismiss();
        }
        if (paylistAAUI.f68358o == null) {
            paylistAAUI.f68358o = tw4.e1.N(paylistAAUI, null, 3, R.style.i6, paylistAAUI.getString(R.string.ggc), true, true, new b6(paylistAAUI));
        }
        lz0.r rVar = paylistAAUI.f68354h.f301467f;
        rVar.getClass();
        ((e65.q) ((e65.q) e65.u.d()).u(rVar).s(new d6(paylistAAUI))).p(new c6(paylistAAUI));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 4, 6, Integer.valueOf(paylistAAUI.R));
    }
}
