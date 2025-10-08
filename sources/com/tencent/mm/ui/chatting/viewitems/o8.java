package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;

/* loaded from: classes9.dex */
public final class o8 extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public final v8 f191977s = new v8(false);

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        return this.f191977s.d(layoutInflater, view);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return !this.f191977s.f192853a;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return this.f191977s.e(menuItem, cVar, msg);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return this.f191977s.f(this, g4Var, view, contextMenuInfo, msg);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f191977s.getClass();
        w8.f192944a.a(view, cVar, msg);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View v16, nx4.c ui6, com.tencent.mm.storage.i8 msg) throws Throwable {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f191977s.g(v16, ui6, msg);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        return new r8(i8Var);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c ui6, com.tencent.mm.storage.i8 msg, String str) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f191977s.b(this, g0Var instanceof ChattingItemAppMsgFinderProduct$AppMsgFinderProductHolder ? (ChattingItemAppMsgFinderProduct$AppMsgFinderProductHolder) g0Var : null, g0Var, ui6, msg, str);
    }
}
