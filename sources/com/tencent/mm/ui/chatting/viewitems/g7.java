package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class g7 extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191073s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44646wg);
        e7 e7Var = new e7();
        e7Var.a(ziVar, true);
        ziVar.setTag(e7Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        if (i8Var != null && ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f191073s) && a0.F(i8Var.V0()) && !this.f191073s.y())) {
            g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        pp2.f4 f4Var;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null || (f4Var = (pp2.f4) qVarU.x(pp2.f4.class)) == null) {
            return false;
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        Activity context = cVar.g();
        String appId = f4Var.f329449f;
        String enterPath = f4Var.f329447d;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(enterPath, "enterPath");
        ((com.tencent.mm.plugin.finder.assist.j0) ((dz0.na) bv4.n0.c(dz0.na.class))).rh(context, appId, enterPath, 1201, "");
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) throws Throwable {
        if (i8Var.n2()) {
            com.tencent.mm.pluginsdk.model.app.t0.z(i8Var);
            nt0.g9.f(i8Var.getMsgId(), i8Var.V0());
            cVar.H(true);
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        this.f191073s = cVar;
        e7 e7Var = (e7) g0Var;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null) {
            pp2.f4 f4Var = (pp2.f4) qVarU.x(pp2.f4.class);
            if (f4Var != null) {
                e7Var.f190870b.setImageDrawable(com.tencent.mm.ui.gk.e(cVar.g(), R.raw.icons_outlined_finder_guarantee, cVar.q().getColor(R.color.f35367a7)));
                e7Var.f190871c.setText(R.string.f47272cu0);
                if (com.tencent.mm.sdk.platformtools.x8.K0(f4Var.f329446c)) {
                    e7Var.f190872d.setVisibility(8);
                } else {
                    e7Var.f190872d.setVisibility(0);
                    TextView textView = e7Var.f190872d;
                    x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                    Activity activityG = cVar.g();
                    String str2 = f4Var.f329446c;
                    ((w90.e) xVar).getClass();
                    textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activityG, str2));
                }
                TextView textView2 = e7Var.f190873e;
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG2 = cVar.g();
                String str3 = f4Var.f329445b;
                ((w90.e) xVar2).getClass();
                textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activityG2, str3));
            }
            e7Var.clickArea.setOnClickListener(s(cVar));
            e7Var.clickArea.setOnLongClickListener(q(cVar));
            e7Var.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
            e7Var.clickArea.setTag(new gt(i8Var, this.f191073s.B(), e7Var, null));
        }
        ImageView imageView = e7Var.f190874f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        V(e7Var, i8Var.S0() < 2, true);
        R(e7Var, i8Var, cVar.r(), cVar.B(), cVar, this);
    }
}
