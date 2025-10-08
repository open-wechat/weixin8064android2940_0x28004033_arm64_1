package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.text.format.Time;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.model.OfflineScanContext;
import com.tencent.mm.ui.chatting.view.ServiceNotifyHeaderView;

/* loaded from: classes7.dex */
public class fe extends a0 {

    /* renamed from: s */
    public final View.OnClickListener f191024s;

    /* renamed from: t */
    public nx4.c f191025t;

    /* renamed from: u */
    public final go3.l f191026u;

    /* renamed from: v */
    public final go3.k f191027v;

    public fe() {
        ((v80.s2) ((w80.o2) bv4.n0.c(w80.o2.class))).getClass();
        this.f191026u = new go3.p();
        ((v80.s2) ((w80.o2) bv4.n0.c(w80.o2.class))).getClass();
        this.f191027v = new go3.f(null);
        this.f191024s = new de(this);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.w4);
        ee eeVar = new ee(this);
        eeVar.a(ziVar);
        ziVar.setTag(eeVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean J() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        gt gtVar = (gt) view.getTag();
        if (gtVar == null) {
            return false;
        }
        g4Var.c(gtVar.c(), 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean X() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        com.tencent.mm.storage.d8 d8Var;
        if (!pz4.l0.f331997a.a() || i8Var == null || (d8Var = i8Var.W1) == null) {
            return null;
        }
        return d8Var;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        ServiceNotifyHeaderView serviceNotifyHeaderView;
        this.f191025t = cVar;
        ee eeVar = (ee) g0Var;
        String strJ = i8Var.j();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strJ)) {
            return;
        }
        OfflineScanContext offlineScanContextA = OfflineScanContext.CREATOR.a(strJ);
        boolean zA = pz4.l0.f331997a.a();
        long j16 = offlineScanContextA.f149438n;
        if (zA && (serviceNotifyHeaderView = eeVar.f190926d) != null) {
            serviceNotifyHeaderView.a(cVar, i8Var, w55.j.c(i8Var));
            hx4.o1 o1Var = (hx4.o1) cVar.f315255c.a(hx4.o1.class);
            if (o1Var != null) {
                com.tencent.mm.ui.chatting.component.fh fhVar = (com.tencent.mm.ui.chatting.component.fh) o1Var;
                if (!fhVar.f187381e.contains(Long.valueOf(i8Var.getMsgId()))) {
                    fhVar.f187381e.add(Long.valueOf(i8Var.getMsgId()));
                    ix4.l0.c(cVar, i8Var, null, ix4.l0.a(eeVar.f190924b.getResources().getString(R.string.he9), j16), 1);
                }
            }
        }
        offlineScanContextA.toString();
        TextView textView = eeVar.f190924b;
        Time time = new Time();
        time.set(j16);
        textView.setText(String.format(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.he6), qp4.s.a("yyyy-MM-dd kk:mm", time).toString()));
        gt gtVar = new gt(i8Var, cVar.B(), eeVar, null);
        eeVar.clickArea.setTag(gtVar);
        eeVar.clickArea.setOnLongClickListener(q(cVar));
        View view = eeVar.clickArea;
        View.OnClickListener onClickListener = this.f191024s;
        view.setOnClickListener(onClickListener);
        eeVar.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
        eeVar.f190925c.setTag(gtVar);
        eeVar.f190925c.setOnClickListener(onClickListener);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean y() {
        return false;
    }
}
