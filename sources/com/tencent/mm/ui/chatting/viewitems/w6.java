package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.nm2;
import wq4.q04;

/* loaded from: classes7.dex */
public class w6 extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192940s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44645wf);
        s6 s6Var = new s6();
        s6Var.a(ziVar, true);
        ziVar.setTag(s6Var);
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
        x6.c(cVar.g(), i8Var);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        boolean z16 = !((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();
        if (i8Var != null && !z16) {
            if (!nt0.s9.z(i8Var) && !nt0.s9.w(i8Var)) {
                g4Var.c(iC, 111, 0, this.f192940s.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
            }
            oq4.l.g("favorite");
            if ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f192940s) && a0.F(i8Var.V0()) && !this.f192940s.y()) {
                g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) throws JSONException {
        nm2 nm2VarA;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null || (nm2VarA = x6.a(qVarU)) == null) {
            return false;
        }
        x6.b(cVar.g(), i8Var, nm2VarA);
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
        this.f192940s = cVar;
        s6 s6Var = (s6) g0Var;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null) {
            nm2 nm2VarA = x6.a(qVarU);
            if (nm2VarA != null) {
                TextView textView = s6Var.f192373b;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG = cVar.g();
                String string = nm2VarA.getString(1);
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activityG, string));
                ArrayList arrayList = new ArrayList(nm2VarA.getList(3).size() + 2);
                for (int i16 = 0; i16 < nm2VarA.getList(3).size() && i16 < 4; i16++) {
                    q04 q04Var = new q04();
                    q04Var.set(0, (String) nm2VarA.getList(3).get(i16));
                    q04Var.set(18, (String) nm2VarA.getList(4).get(i16));
                    q04Var.set(19, q04Var.getString(18));
                    q04Var.set(1, q04Var.getString(0));
                    arrayList.add(q04Var);
                }
                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
                on2.e eVar = new on2.e(arrayList, false);
                s6Var.f192374c.setAdapter(eVar);
                eVar.f321100c = new v6(this, i8Var, nm2VarA);
            }
            View view = s6Var.clickArea;
            if (view != null) {
                view.setOnClickListener(s(cVar));
                s6Var.clickArea.setOnLongClickListener(q(cVar));
                s6Var.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
                s6Var.clickArea.setTag(new gt(i8Var, this.f192940s.B(), s6Var, null));
            }
        }
        ImageView imageView = s6Var.f192375d;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        V(s6Var, i8Var.S0() < 2, true);
        R(s6Var, i8Var, cVar.r(), cVar.B(), cVar, this);
    }
}
