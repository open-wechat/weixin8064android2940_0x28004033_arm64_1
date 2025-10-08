package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class g2 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupAdminManagerUI f61248d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f61249e;

    public g2(GroupAdminManagerUI groupAdminManagerUI, String str) {
        this.f61248d = groupAdminManagerUI;
        this.f61249e = str;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        int i17 = GroupAdminManagerUI.f60814r;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            GroupAdminManagerUI groupAdminManagerUI = this.f61248d;
            groupAdminManagerUI.f60820m = tw4.e1.P(groupAdminManagerUI.getContext(), groupAdminManagerUI.getString(R.string.f46545yv), groupAdminManagerUI.getString(R.string.i49), true, false, null);
            String str = this.f61249e;
            LinkedList linkedListM6 = groupAdminManagerUI.M6(str, ",");
            if (com.tencent.mm.storage.d3.A4(groupAdminManagerUI.f60816f)) {
                ma5.g gVarJ = new km.e(groupAdminManagerUI.f60816f, linkedListM6).j();
                gVarJ.m(groupAdminManagerUI);
                gVarJ.s(new h2(groupAdminManagerUI, str));
            } else {
                ma5.g gVarJ2 = new km.g(groupAdminManagerUI.f60816f, linkedListM6).j();
                gVarJ2.m(groupAdminManagerUI);
                gVarJ2.s(new i2(groupAdminManagerUI, str));
            }
        }
    }
}
