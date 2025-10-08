package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;
import android.content.Intent;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class fa implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ha f61242d;

    public fa(ha haVar) {
        this.f61242d = haVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        ha haVar = this.f61242d;
        SelectDelMemberUI selectDelMemberUI = haVar.f61279d;
        int i17 = SelectDelMemberUI.f61027w;
        selectDelMemberUI.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(selectDelMemberUI.f61041r);
        intent.putExtra("Select_Contact", com.tencent.mm.sdk.platformtools.x8.c1(arrayList, ","));
        SelectDelMemberUI selectDelMemberUI2 = haVar.f61279d;
        selectDelMemberUI2.setResult(-1, intent);
        selectDelMemberUI2.finish();
    }
}
