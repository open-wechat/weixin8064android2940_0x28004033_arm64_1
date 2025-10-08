package com.tencent.mm.ui.contact;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes7.dex */
public class e9 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f9 f193759d;

    public e9(f9 f9Var) {
        this.f193759d = f9Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        f9 f9Var = this.f193759d;
        intent.putExtra("Select_Contact", f9Var.f193783f);
        intent.putExtra("App_MsgId", "fromSns");
        f9Var.f193784g.setResult(-1, intent);
        f9Var.f193784g.finish();
    }
}
