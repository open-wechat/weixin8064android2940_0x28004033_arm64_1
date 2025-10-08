package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class b7 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoomSpecialFollowMemberManagerUI f61116d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f61117e;

    public b7(RoomSpecialFollowMemberManagerUI roomSpecialFollowMemberManagerUI, String str) {
        this.f61116d = roomSpecialFollowMemberManagerUI;
        this.f61117e = str;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            s6 s6Var = RoomSpecialFollowMemberManagerUI.f60918v;
            RoomSpecialFollowMemberManagerUI roomSpecialFollowMemberManagerUI = this.f61116d;
            roomSpecialFollowMemberManagerUI.f60927p = tw4.e1.P(roomSpecialFollowMemberManagerUI.getContext(), roomSpecialFollowMemberManagerUI.getString(R.string.f46545yv), roomSpecialFollowMemberManagerUI.getString(R.string.gga), true, false, null);
            LinkedList linkedList = new LinkedList();
            Iterator it = roomSpecialFollowMemberManagerUI.f60925n.iterator();
            while (it.hasNext()) {
                linkedList.add((String) it.next());
            }
            linkedList.remove(this.f61117e);
            ma5.g gVarJ = new km.c(roomSpecialFollowMemberManagerUI.f60920f, linkedList).j();
            gVarJ.m(roomSpecialFollowMemberManagerUI);
            gVarJ.s(new c7(roomSpecialFollowMemberManagerUI, linkedList));
        }
    }
}
