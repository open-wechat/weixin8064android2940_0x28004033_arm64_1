package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class x9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SelectAddRoomManagerUI f61622d;

    public x9(SelectAddRoomManagerUI selectAddRoomManagerUI) {
        this.f61622d = selectAddRoomManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent();
        int i16 = SelectAddRoomManagerUI.f61016x;
        SelectAddRoomManagerUI selectAddRoomManagerUI = this.f61622d;
        selectAddRoomManagerUI.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(selectAddRoomManagerUI.f61041r);
        intent.putExtra("Select_Contact", com.tencent.mm.sdk.platformtools.x8.c1(arrayList, ","));
        selectAddRoomManagerUI.setResult(-1, intent);
        selectAddRoomManagerUI.finish();
        selectAddRoomManagerUI.hideVKB();
        return false;
    }
}
