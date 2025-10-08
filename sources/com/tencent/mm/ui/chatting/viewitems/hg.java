package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class hg extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191407s;

    /* renamed from: t, reason: collision with root package name */
    public View f191408t;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if ((view != null ? view.getTag() : null) == null) {
            view = new zi(layoutInflater, R.layout.f44669x3);
            ng ngVar = new ng();
            ngVar.a(view, false);
            view.setTag(ngVar);
        }
        this.f191408t = view.findViewById(R.id.q3t);
        return view;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem item, nx4.c ui6, com.tencent.mm.storage.i8 msg) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        pg.a(pg.f192071a, this, item, ui6, msg, this.f191408t);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 menu, View v16, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(msg, "msg");
        pg.b(pg.f192071a, this, this.f191407s, menu, v16, contextMenuInfo, msg, false);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        pg.c(pg.f192071a, this, ui6, msg);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        hx4.u0 u0Var;
        if (i8Var != null) {
            i8Var.unsetOmittedFailResend();
        }
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8Var != null ? i8Var.getMsgId() : 0L, i8Var, true);
        if (cVar == null || (u0Var = (hx4.u0) cVar.f315255c.a(hx4.u0.class)) == null) {
            return;
        }
        ((com.tencent.mm.ui.chatting.component.sd) u0Var).i0(i8Var);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 tag, nx4.c ui6, com.tencent.mm.storage.i8 msg, String str) throws Exception {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f191407s = ui6;
        ng ngVar = (ng) tag;
        ng.f191876h.a(this, ngVar, msg, false, tag, ui6, str);
        R(ngVar, msg, ui6.r(), ui6.B(), ui6, this);
    }
}
