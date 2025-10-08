package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class cb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SelectRoomFollowMemberManagerUI f61174d;

    public cb(SelectRoomFollowMemberManagerUI selectRoomFollowMemberManagerUI) {
        this.f61174d = selectRoomFollowMemberManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent();
        int i16 = SelectRoomFollowMemberManagerUI.f61046x;
        SelectRoomFollowMemberManagerUI selectRoomFollowMemberManagerUI = this.f61174d;
        selectRoomFollowMemberManagerUI.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(selectRoomFollowMemberManagerUI.f61041r);
        intent.putExtra("Select_Contact", com.tencent.mm.sdk.platformtools.x8.c1(arrayList, ","));
        selectRoomFollowMemberManagerUI.setResult(-1, intent);
        selectRoomFollowMemberManagerUI.finish();
        return false;
    }
}
