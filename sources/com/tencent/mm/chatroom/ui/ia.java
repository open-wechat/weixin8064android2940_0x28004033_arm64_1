package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;
import android.content.Intent;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ia implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ka f61299d;

    public ia(ka kaVar) {
        this.f61299d = kaVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        ka kaVar = this.f61299d;
        SelectDelRoomManagerUI selectDelRoomManagerUI = kaVar.f61345d;
        int i17 = SelectDelRoomManagerUI.f61028y;
        selectDelRoomManagerUI.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(selectDelRoomManagerUI.f61041r);
        intent.putExtra("Select_Contact", com.tencent.mm.sdk.platformtools.x8.c1(arrayList, ","));
        SelectDelRoomManagerUI selectDelRoomManagerUI2 = kaVar.f61345d;
        selectDelRoomManagerUI2.setResult(-1, intent);
        selectDelRoomManagerUI2.finish();
    }
}
