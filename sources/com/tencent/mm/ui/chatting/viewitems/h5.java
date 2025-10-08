package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMTextView;
import java.net.URLDecoder;

/* loaded from: classes7.dex */
public class h5 extends a0 implements com.tencent.mm.ui.chatting.a6 {
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44679xc);
        f5 f5Var = new f5();
        f5Var.a(ziVar, false);
        ziVar.setTag(f5Var);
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
        g4Var.c(((gt) view.getTag()).c(), 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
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
        rn0.q qVarU;
        f5 f5Var = (f5) g0Var;
        V(f5Var, i8Var.S0() < 2, true);
        try {
            qVarU = rn0.q.u(i8Var.j());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemTextTo", "getMsgContent error: %s", e16.getMessage());
        }
        String strDecode = qVarU != null ? URLDecoder.decode(qVarU.f347451m, rv.f32703b) : "";
        if (com.tencent.mm.sdk.platformtools.x8.K0(strDecode)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemTextTo", "[carl] text to, content is null! why?? localid : %s, svrid : %s", Long.valueOf(i8Var.getMsgId()), Long.valueOf(i8Var.P0()));
        }
        f5Var.f191006b.setMinWidth(0);
        f5Var.f191006b.setText(strDecode);
        MMTextView mMTextView = f5Var.f191006b;
        int type = i8Var.getType();
        String strV = cVar.v();
        if (type != 301989937) {
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            com.tencent.mm.pluginsdk.ui.span.a0.p(mMTextView, 1, true, strV);
        }
        mMTextView.getText();
        boolean zB = cVar.B();
        gt gtVar = new gt();
        gtVar.f180291a = i8Var;
        gtVar.f191145c = zB;
        gtVar.f191146d = f5Var;
        f5Var.f191006b.setTag(gtVar);
        f5Var.f191006b.setOnLongClickListener(q(cVar));
        f5Var.f191006b.setOnDoubleClickLitsener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186786u1);
        R(f5Var, i8Var, cVar.r(), cVar.B(), cVar, this);
    }
}
