package com.tencent.mm.ui;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.modelsimple.BindWordingContent;
import com.tencent.mm.plugin.account.bind.ui.BindMobileUI;

/* loaded from: classes9.dex */
public class r6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f196417d;

    /* renamed from: e */
    public final /* synthetic */ u6 f196418e;

    public r6(u6 u6Var, String str) {
        this.f196418e = u6Var;
        this.f196417d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        u6 u6Var = this.f196418e;
        intent.setClass(u6Var.f197705d.f195460a, BindMobileUI.class);
        intent.putExtra("kstyle_bind_wording", new BindWordingContent(this.f196417d, ""));
        MMWizardActivity.O6(u6Var.f197705d.f195460a, intent);
        dialogInterface.dismiss();
    }
}
