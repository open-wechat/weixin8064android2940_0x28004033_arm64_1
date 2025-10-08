package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import java.util.Map;

/* loaded from: classes7.dex */
public final class c7 extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f190706s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.dzy);
        y6 y6Var = new y6();
        y6Var.a(ziVar, true);
        ziVar.setTag(y6Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem item, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (item.getItemId() != 111) {
            return false;
        }
        d7 d7Var = d7.f190786a;
        Activity activityG = ui6.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        d7.a(d7Var, activityG, msg);
        String strW = w(ui6, msg);
        kotlin.jvm.internal.o.f(strW, "getUserName(...)");
        Map mapB = d7Var.b(msg, strW);
        if (mapB == null) {
            return true;
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("long_press_forward", "view_exp", mapB, 1, false);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 menu, View v16, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        Object tag = v16.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag");
        int iC = ((gt) tag).c();
        if (i8Var != null) {
            rn0.q qVarU = rn0.q.u(i8Var.X1());
            d7 d7Var = d7.f190786a;
            String strW = w(this.f190706s, i8Var);
            kotlin.jvm.internal.o.f(strW, "getUserName(...)");
            Map mapB = d7Var.b(i8Var, strW);
            if ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f190706s) && a0.F(i8Var.V0())) {
                nx4.c cVar = this.f190706s;
                kotlin.jvm.internal.o.d(cVar);
                if (!cVar.y()) {
                    menu.c(iC, 123, 0, v16.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
                }
            }
            if (!nt0.s9.z(i8Var) && !nt0.s9.w(i8Var)) {
                menu.c(iC, 111, 0, v16.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
                if (mapB != null) {
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("long_press_forward", "view_exp", mapB, 1, false);
                }
            }
            if (!nt0.s9.z(i8Var) && qVarU.f347435i != 119) {
                nx4.c cVar2 = this.f190706s;
                kotlin.jvm.internal.o.d(cVar2);
                menu.c(iC, 116, 0, cVar2.q().getString(R.string.hjg), R.raw.icons_filled_favorites);
                if (mapB != null) {
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("long_press_fav", "view_exp", mapB, 1, false);
                }
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View v16, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        d7 d7Var = d7.f190786a;
        d7Var.c(ui6, msg);
        String strW = w(ui6, msg);
        kotlin.jvm.internal.o.f(strW, "getUserName(...)");
        d7Var.d(msg, strW);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View v16, nx4.c ui6, com.tencent.mm.storage.i8 msg) throws Throwable {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (msg.n2()) {
            com.tencent.mm.pluginsdk.model.app.t0.z(msg);
            nt0.g9.f(msg.getMsgId(), msg.V0());
            ui6.H(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 r6, nx4.c r7, com.tencent.mm.storage.i8 r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.c7.j(com.tencent.mm.ui.chatting.viewitems.g0, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }
}
