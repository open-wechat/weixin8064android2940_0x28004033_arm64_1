package com.tencent.mm.plugin.finder.ui;

import android.app.ProgressDialog;
import com.tencent.mm.R;
import wq4.ta2;

/* loaded from: classes9.dex */
public final class ca implements com.tencent.mm.plugin.finder.assist.r8 {

    /* renamed from: a */
    public final /* synthetic */ FinderModifyNameUI f121310a;

    /* renamed from: b */
    public final /* synthetic */ String f121311b;

    public ca(FinderModifyNameUI finderModifyNameUI, String str) {
        this.f121310a = finderModifyNameUI;
        this.f121311b = str;
    }

    @Override // com.tencent.mm.plugin.finder.assist.r8
    public void b() {
        FinderModifyNameUI finderModifyNameUI = this.f121310a;
        ProgressDialog progressDialog = finderModifyNameUI.F;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        finderModifyNameUI.F = null;
    }

    @Override // com.tencent.mm.plugin.finder.assist.r8
    public void c(com.tencent.mm.plugin.finder.assist.m9 result) {
        kotlin.jvm.internal.o.g(result, "result");
        boolean z16 = result.f96919a;
        FinderModifyNameUI finderModifyNameUI = this.f121310a;
        boolean z17 = result.f96920b;
        if (!z16) {
            if (z17) {
                return;
            }
            ProgressDialog progressDialog = finderModifyNameUI.F;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            finderModifyNameUI.F = null;
            return;
        }
        if (z17) {
            String str = FinderModifyNameUI.M;
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(finderModifyNameUI, "", finderModifyNameUI.getString(R.string.z_), true, false, null);
            finderModifyNameUI.F = r3VarP;
            if (r3VarP != null) {
                r3VarP.show();
            }
        }
        String str2 = FinderModifyNameUI.M;
        finderModifyNameUI.getClass();
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        k32.q0 q0Var = k32.q0.f286042e;
        String str3 = finderModifyNameUI.K;
        q0Var.getClass();
        String signature = this.f121311b;
        kotlin.jvm.internal.o.g(signature, "signature");
        ta2 ta2Var = new ta2();
        ta2Var.set(1, signature);
        if (str3 != null) {
            k32.u0.b(q0Var, str3, ta2Var, finderModifyNameUI, false, false, 24, null);
        }
    }
}
