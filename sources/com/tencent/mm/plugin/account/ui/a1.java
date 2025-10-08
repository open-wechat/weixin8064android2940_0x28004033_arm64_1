package com.tencent.mm.plugin.account.ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class a1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f69395d;

    /* renamed from: e */
    public final /* synthetic */ String f69396e;

    /* renamed from: f */
    public final /* synthetic */ c1 f69397f;

    public a1(c1 c1Var, Context context, String str) {
        this.f69397f = c1Var;
        this.f69395d = context;
        this.f69396e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        rz0.p0.j(true);
        c1 c1Var = this.f69397f;
        c1Var.f69448c.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).edit().putBoolean("upload_contacts_already_displayed", true).commit();
        Context context = this.f69395d;
        c1Var.b(context, this.f69396e);
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }
}
