package com.tencent.mm.ui;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.modelsimple.BindWordingContent;
import com.tencent.mm.plugin.account.bind.ui.BindMobileUI;

/* loaded from: classes9.dex */
public class s6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f196582d;

    /* renamed from: e */
    public final /* synthetic */ u6 f196583e;

    public s6(u6 u6Var, String str) {
        this.f196583e = u6Var;
        this.f196582d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        u6 u6Var = this.f196583e;
        intent.setClass(u6Var.f197705d.f195460a, BindMobileUI.class);
        intent.putExtra("kstyle_bind_wording", new BindWordingContent(this.f196582d, ""));
        MMWizardActivity.O6(u6Var.f197705d.f195460a, intent);
        dialogInterface.dismiss();
    }
}
