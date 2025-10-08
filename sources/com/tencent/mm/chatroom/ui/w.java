package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;
import android.view.View;

/* loaded from: classes7.dex */
public class w implements tw4.r4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61590a;

    public w(ChatroomInfoUI chatroomInfoUI) {
        this.f61590a = chatroomInfoUI;
    }

    @Override // tw4.r4
    public void a(View view, int i16, MenuItem menuItem) {
        if (menuItem.getItemId() == 0) {
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.Wc(view);
            aVar.pe(view, "delete_group_after_quit_confirm_button");
            aVar.da(view, new v(this));
            aVar.ae(view, 8, 26501);
        }
    }
}
