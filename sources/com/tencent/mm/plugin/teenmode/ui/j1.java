package com.tencent.mm.plugin.teenmode.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class j1 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BindGuardianUI f163133a;

    public j1(BindGuardianUI bindGuardianUI) {
        this.f163133a = bindGuardianUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            BindGuardianUI bindGuardianUI = this.f163133a;
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(bindGuardianUI, "", bindGuardianUI.getContext().getString(R.string.ggd), true, false, null);
            r3VarP.show();
            ((TextView) bindGuardianUI.findViewById(R.id.dhj)).setVisibility(8);
            com.tencent.mm.storage.d3 d3Var = bindGuardianUI.f162931h;
            kotlin.jvm.internal.o.d(d3Var);
            String strH1 = d3Var.h1();
            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
            ma5.g gVarJ = new m44.g1(strH1).j();
            gVarJ.m(bindGuardianUI);
            gVarJ.s(new f1(r3VarP, bindGuardianUI));
        }
    }
}
