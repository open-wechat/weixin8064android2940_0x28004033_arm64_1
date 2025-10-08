package com.tencent.mm.ui.contact;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes.dex */
public class q9 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f194195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f194196e;

    public q9(SelectContactUI selectContactUI, String str) {
        this.f194196e = selectContactUI;
        this.f194195d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "return the result", null);
        Intent intent = new Intent();
        String str = this.f194195d;
        intent.putExtra("Select_Contact", str);
        intent.putExtra("Select_Conv_User", str);
        intent.putExtra("Select_Contact", str);
        SelectContactUI selectContactUI = this.f194196e;
        selectContactUI.setResult(-1, intent);
        selectContactUI.finish();
    }
}
