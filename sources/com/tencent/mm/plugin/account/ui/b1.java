package com.tencent.mm.plugin.account.ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class b1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f69422d;

    /* renamed from: e */
    public final /* synthetic */ c1 f69423e;

    public b1(c1 c1Var, Context context) {
        this.f69423e = c1Var;
        this.f69422d = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        rz0.p0.j(false);
        this.f69423e.f69448c.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).edit().putBoolean("upload_contacts_already_displayed", true).commit();
        Context context = this.f69422d;
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }
}
