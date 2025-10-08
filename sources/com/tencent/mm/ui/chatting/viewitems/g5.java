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
public class g5 extends a0 {
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44626vt);
        f5 f5Var = new f5();
        f5Var.a(ziVar, true);
        ziVar.setTag(f5Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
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

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean X() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean Y(nx4.c cVar) {
        return cVar.B();
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        rn0.q qVarU;
        int iT;
        f5 f5Var = (f5) g0Var;
        String strJ = i8Var.j();
        String strV = cVar.v();
        com.tencent.mm.ui.chatting.manager.i iVar = cVar.f315255c;
        hx4.g gVar = (hx4.g) iVar.a(hx4.g.class);
        if (cVar.B() && !((com.tencent.mm.ui.chatting.component.biz.a) gVar).f187075r && (iT = nt0.g9.t(strJ)) != -1) {
            String strTrim = strJ.substring(0, iT).trim();
            if (strTrim != null && strTrim.length() > 0) {
                strV = strTrim;
            }
            strJ = strJ.substring(iT + 1).trim();
        }
        try {
            qVarU = rn0.q.u(strJ);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemTextFrom", "getMsgContent error: %s", e16.getMessage());
        }
        String strDecode = qVarU != null ? URLDecoder.decode(qVarU.f347451m, rv.f32703b) : "";
        l(f5Var, cVar, i8Var, strV);
        k(f5Var, cVar, strV, i8Var);
        f5Var.f191006b.setText(strDecode);
        MMTextView mMTextView = f5Var.f191006b;
        int type = i8Var.getType();
        String strV2 = cVar.v();
        if (type != 301989937) {
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            com.tencent.mm.pluginsdk.ui.span.a0.p(mMTextView, 1, true, strV2);
        }
        mMTextView.getText();
        boolean zB = cVar.B();
        gt gtVar = new gt();
        gtVar.f180291a = i8Var;
        gtVar.f191145c = zB;
        gtVar.f191146d = f5Var;
        f5Var.f191006b.setTag(gtVar);
        f5Var.f191006b.setOnLongClickListener(q(cVar));
        f5Var.f191006b.setOnDoubleClickLitsener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) iVar.a(hx4.w.class))).f186786u1);
    }
}
