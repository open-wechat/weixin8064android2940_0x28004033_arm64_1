package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;

/* loaded from: classes7.dex */
public final class y7 extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f193101s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater inflater, View view) {
        kotlin.jvm.internal.o.g(inflater, "inflater");
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(inflater, R.layout.f44651wl);
        w7 w7Var = new w7();
        w7Var.a(ziVar, true);
        ziVar.setTag(w7Var);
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
        z7 z7Var = z7.f193179a;
        Activity activityG = ui6.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        z7.a(z7Var, activityG, msg);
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
            if ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f193101s) && a0.F(i8Var.V0())) {
                nx4.c cVar = this.f193101s;
                kotlin.jvm.internal.o.d(cVar);
                if (!cVar.y()) {
                    menu.c(iC, 123, 0, v16.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
                }
            }
            if (!nt0.s9.z(i8Var) && !nt0.s9.w(i8Var)) {
                menu.c(iC, 111, 0, v16.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View v16, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        z7.f193179a.b(ui6, msg);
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

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 tag, nx4.c ui6, com.tencent.mm.storage.i8 msg, String userName) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f193101s = ui6;
        w7 w7Var = (w7) tag;
        rn0.q qVarU = rn0.q.u(msg.X1());
        if (qVarU != null) {
            pp2.h hVar = (pp2.h) qVarU.x(pp2.h.class);
            if (hVar != null) {
                oe2.p1 p1Var = oe2.p1.f319052a;
                fj0.d dVarA = p1Var.a();
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                oe2.z3 z3Var = new oe2.z3(hVar.f329464d, f40.f119622f);
                ImageView imageView = w7Var.f192941b;
                kotlin.jvm.internal.o.d(imageView);
                dVarA.c(z3Var, imageView, p1Var.h(oe2.o1.f319034p));
                TextView textView = w7Var.f192942c;
                kotlin.jvm.internal.o.d(textView);
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG = ui6.g();
                String str = hVar.f329465e;
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activityG, str));
            }
            w7Var.clickArea.setOnClickListener(s(ui6));
            w7Var.clickArea.setOnLongClickListener(q(ui6));
            w7Var.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) ui6.f315255c.a(hx4.w.class))).f186784s1);
            nx4.c cVar = this.f193101s;
            kotlin.jvm.internal.o.d(cVar);
            w7Var.clickArea.setTag(new gt(msg, cVar.B(), w7Var, null));
        }
        ImageView imageView2 = w7Var.f192943d;
        if (imageView2 != null) {
            kotlin.jvm.internal.o.d(imageView2);
            imageView2.setVisibility(8);
        }
        V(w7Var, msg.S0() < 2, true);
        R(w7Var, msg, ui6.r(), ui6.B(), ui6, this);
    }
}
