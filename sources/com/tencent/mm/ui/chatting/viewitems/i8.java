package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;

/* loaded from: classes9.dex */
public final class i8 extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public final l8 f191475s = new l8(true);

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        return this.f191475s.b(layoutInflater, view);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return !this.f191475s.f191704a;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f191475s.getClass();
        if (menuItem == null || cVar == null) {
            return false;
        }
        menuItem.getItemId();
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return this.f191475s.c(this, g4Var, view, contextMenuInfo, msg);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f191475s.d(view, cVar, msg);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View v16, nx4.c ui6, com.tencent.mm.storage.i8 msg) throws Throwable {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f191475s.e(v16, ui6, msg);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c ui6, com.tencent.mm.storage.i8 msg, String str) throws Exception {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f191475s.a(this, g0Var instanceof ChattingItemAppMsgFinderOrder$AppMsgFinderOrderHolder ? (ChattingItemAppMsgFinderOrder$AppMsgFinderOrderHolder) g0Var : null, g0Var, ui6, msg, str);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean y() {
        return false;
    }
}
