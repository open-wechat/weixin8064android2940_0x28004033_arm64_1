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
public class sa extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192382s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44656wr);
        qa qaVar = new qa();
        qaVar.a(ziVar, true);
        ziVar.setTag(qaVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (menuItem.getItemId() != 111) {
            return false;
        }
        x1.d(cVar, i8Var, w(cVar, i8Var), -1, null);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        if (i8Var != null) {
            if ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f192382s) && a0.F(i8Var.V0()) && !this.f192382s.y()) {
                g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
            }
            g4Var.c(iC, 111, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        ta.b(cVar, i8Var);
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
        this.f192382s = cVar;
        qa qaVar = (qa) g0Var;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null) {
            lv2.a aVar = (lv2.a) qVarU.x(lv2.a.class);
            if (aVar != null) {
                ta.a(qaVar.f192155b, aVar.f300858b);
                TextView textView = qaVar.f192156c;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG = cVar.g();
                String str2 = aVar.f300859c;
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activityG, str2));
                if (com.tencent.mm.sdk.platformtools.x8.K0(aVar.f300860d)) {
                    qaVar.f192157d.setVisibility(8);
                } else {
                    qaVar.f192157d.setVisibility(0);
                    TextView textView2 = qaVar.f192157d;
                    x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                    Activity activityG2 = cVar.g();
                    String str3 = aVar.f300860d;
                    ((w90.e) xVar2).getClass();
                    textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activityG2, str3));
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(aVar.f300861e)) {
                    qaVar.f192158e.setText(cVar.q().getString(R.string.f48065fo1));
                } else {
                    TextView textView3 = qaVar.f192158e;
                    x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
                    Activity activityG3 = cVar.g();
                    String str4 = aVar.f300861e;
                    ((w90.e) xVar3).getClass();
                    textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activityG3, str4));
                }
            }
            qaVar.clickArea.setOnClickListener(s(cVar));
            qaVar.clickArea.setOnLongClickListener(q(cVar));
            qaVar.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
            qaVar.clickArea.setTag(new gt(i8Var, this.f192382s.B(), qaVar, null));
        }
        ImageView imageView = qaVar.f192159f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        V(qaVar, i8Var.S0() < 2, true);
        R(qaVar, i8Var, cVar.r(), cVar.B(), cVar, this);
    }
}
