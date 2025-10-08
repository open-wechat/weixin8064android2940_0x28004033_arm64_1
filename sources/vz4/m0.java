package vz4;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.a6;
import com.tencent.mm.ui.chatting.viewitems.zi;
import tw4.g4;

/* loaded from: classes7.dex */
public class m0 extends com.tencent.mm.ui.chatting.viewitems.a0 implements tz4.a, a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f387705s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.dzz);
        h0 h0Var = new h0();
        h0Var.a(ziVar);
        ziVar.setTag(h0Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, i8 i8Var) {
        if (menuItem == null || cVar == null || i8Var == null) {
            return false;
        }
        return q0.c(r0.f387744a, menuItem, cVar, i8Var);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(g4 menu, View v16, ContextMenu.ContextMenuInfo contextMenuInfo, i8 msg) {
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(msg, "msg");
        nx4.c cVar = this.f387705s;
        if (cVar == null) {
            return false;
        }
        q0.b(r0.f387744a, menu, v16, contextMenuInfo, msg, cVar);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, i8 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View view, nx4.c cVar, i8 i8Var) {
        kotlin.jvm.internal.o.d(cVar);
        tw4.e1.z(cVar.g(), cVar.q().getString(R.string.b5h), "", cVar.q().getString(R.string.f46515y2), cVar.q().getString(R.string.f46319sg), new k0(i8Var, cVar), new l0());
    }

    @Override // tz4.a
    public boolean b() {
        return true;
    }

    @Override // tz4.a
    public py4.c c(nx4.c ui6, i8 msg) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        return new g0(ui6, msg);
    }

    @Override // tz4.a
    public void d(nx4.c ui6, i8 msg, String str, tz4.w0 uiBlock) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(uiBlock, "uiBlock");
        this.f387705s = ui6;
        q0.a(r0.f387744a, this, ui6, msg, str, uiBlock, false);
        uiBlock.c(new j0(this, msg, ui6));
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 g0Var, nx4.c ui6, i8 msg, String str) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.e(g0Var, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.mvvmitem.ChattingItemAppMsgNoteMvvm.AppMsgNoteViewHolder");
        d(ui6, msg, str, new tz4.w0(new tz4.s0((h0) g0Var)));
    }
}
