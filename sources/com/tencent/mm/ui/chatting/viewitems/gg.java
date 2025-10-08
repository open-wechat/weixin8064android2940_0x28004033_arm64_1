package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class gg extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191098s;

    /* renamed from: t, reason: collision with root package name */
    public View f191099t;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if ((view != null ? view.getTag() : null) == null) {
            view = new zi(layoutInflater, R.layout.f44617vi);
            ng ngVar = new ng();
            ngVar.a(view, true);
            view.setTag(ngVar);
        }
        this.f191099t = view.findViewById(R.id.q3t);
        return view;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem item, nx4.c ui6, com.tencent.mm.storage.i8 msg) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        pg.a(pg.f192071a, this, item, ui6, msg, this.f191099t);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 menu, View v16, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(msg, "msg");
        pg.b(pg.f192071a, this, this.f191098s, menu, v16, contextMenuInfo, msg, true);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        pg.c(pg.f192071a, this, ui6, msg);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c ui6, com.tencent.mm.storage.i8 msg, String str) throws Exception {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f191098s = ui6;
        ng.f191876h.a(this, (ng) g0Var, msg, true, g0Var, ui6, str);
    }
}
