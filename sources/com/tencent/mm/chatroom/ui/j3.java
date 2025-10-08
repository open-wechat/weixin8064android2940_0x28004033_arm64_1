package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class j3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ManageChatroomUI f61312d;

    public j3(ManageChatroomUI manageChatroomUI) {
        this.f61312d = manageChatroomUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ManageChatroomUI manageChatroomUI = this.f61312d;
        if (i16 != 0) {
            manageChatroomUI.N6(2L, -1L);
            return;
        }
        manageChatroomUI.N6(3L, -1L);
        i3 i3Var = new i3(this);
        String str = manageChatroomUI.f60859p;
        km.l lVar = new km.l(manageChatroomUI, new n3(manageChatroomUI, manageChatroomUI, i3Var));
        lVar.f291388g = true;
        km.j jVar = new km.j(lVar);
        lVar.f291390i = jVar;
        com.tencent.mm.sdk.platformtools.x3.i(jVar, 200L);
        km.h hVar = new km.h(lVar);
        lVar.f291389h = hVar;
        com.tencent.mm.sdk.platformtools.x3.i(hVar, 60000L);
        rg0.j1.n().f345592b.a(6217, lVar);
        rg0.j1.n().f345592b.g(new km.q(str));
    }
}
