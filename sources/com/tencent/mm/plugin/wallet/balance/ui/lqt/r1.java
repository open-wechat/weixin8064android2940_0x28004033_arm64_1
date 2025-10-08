package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes10.dex */
public class r1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s1 f168331d;

    public r1(s1 s1Var) {
        this.f168331d = s1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws ClassNotFoundException {
        s1 s1Var = this.f168331d;
        s1Var.f168345d.f168353d.f167931p0 = false;
        s1Var.f168345d.f168353d.startActivityForResult(new Intent(s1Var.f168345d.f168353d, (Class<?>) WalletLqtSimpleCheckPwdUI.class), 123);
    }
}
