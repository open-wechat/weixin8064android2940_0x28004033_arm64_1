package com.tencent.mm.ui.contact;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes.dex */
public class p9 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f194155d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f194156e;

    public p9(SelectContactUI selectContactUI, String str) {
        this.f194156e = selectContactUI;
        this.f194155d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "return the result,and create new label", null);
        Intent intent = new Intent();
        String str = this.f194155d;
        intent.putExtra("Select_Contact", str);
        intent.putExtra("Select_Conv_User", str);
        intent.putExtra("Select_Contact", str);
        intent.putExtra("Select_Contacts_To_Create_New_Label", str);
        SelectContactUI selectContactUI = this.f194156e;
        selectContactUI.setResult(-1, intent);
        selectContactUI.finish();
    }
}
