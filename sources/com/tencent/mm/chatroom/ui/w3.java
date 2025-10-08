package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;
import wq4.wg5;

/* loaded from: classes4.dex */
public class w3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wg5 f61594d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f61595e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ManageChatroomUI f61596f;

    public w3(ManageChatroomUI manageChatroomUI, wg5 wg5Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f61596f = manageChatroomUI;
        this.f61594d = wg5Var;
        this.f61595e = i1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            r53.w2 w2Var = new r53.w2();
            w2Var.f342445d = this.f61594d.f413379d;
            ManageChatroomUI manageChatroomUI = this.f61596f;
            w2Var.f342451m = manageChatroomUI.f60859p;
            w2Var.f342453o = 1;
            ((hm.s) ((r53.y2) bv4.n0.c(r53.y2.class))).aa(manageChatroomUI.getContext(), w2Var, new v3(this));
            this.f61595e.t();
        }
    }
}
