package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.thumbplayer.api.TPOptionalID;

/* loaded from: classes7.dex */
public final class cs extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f190771s;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f190772t;

    /* renamed from: u, reason: collision with root package name */
    public bs f190773u;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44689xm);
        ut utVar = new ut();
        utVar.a(ziVar, true);
        ziVar.setTag(utVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        menuItem.getItemId();
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        if (this.f190771s.D()) {
            return true;
        }
        g4Var.c(iC, 100, 0, this.f190771s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        String str2;
        ut utVar = (ut) g0Var;
        this.f190771s = cVar;
        String strX1 = i8Var.X1();
        rn0.q qVarU = rn0.q.u(strX1);
        if (qVarU != null) {
            utVar.f192838b.setText(qVarU.f347427g);
        }
        com.tencent.mm.sdk.platformtools.x8.G1(i8Var.j());
        q24.o oVarA = q24.o.a(strX1);
        if (oVarA != null && (str2 = oVarA.f332711c) != null && str2.length() > 0 && oVarA.f332712d > 0 && this.f190772t == null && qVarU != null && com.tencent.mm.sdk.platformtools.x8.K0(i8Var.I0())) {
            String strX0 = q24.b0.x0(nt0.w1.s());
            String strB = q24.r.b(strX0, false);
            i8Var.m1(strX0);
            ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
            long msgId = i8Var.getMsgId();
            String strV0 = i8Var.V0();
            int i16 = qVarU.f347419e;
            String str3 = qVarU.f347415d;
            String str4 = oVarA.f332711c;
            com.tencent.mm.pluginsdk.model.app.t0.t(strB, msgId, strV0, i16, str3, str4, oVarA.f332712d, qVarU.f347435i, qVarU.S, qVarU.f347479t);
            if (str4 != null) {
                com.tencent.mm.modelbase.s1 s1VarE = nt0.n8.e();
                as asVar = new as(this, i8Var, str4, utVar);
                this.f190772t = asVar;
                s1VarE.a(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, asVar);
                oh3.l0 l0Var = new oh3.l0(str4, (com.tencent.mm.modelbase.v0) null);
                l0Var.f319754z = true;
                com.tencent.mm.vfs.w6.a(l0Var.f319738g.field_fileFullPath, "#!AMR\n".getBytes());
                nt0.n8.e().g(l0Var);
            }
        }
        utVar.f192838b.setTag(new gt(i8Var, cVar.B(), utVar, null));
        TextView textView = utVar.f192838b;
        if (this.f190773u == null) {
            this.f190773u = new bs(this, this.f190771s);
        }
        textView.setOnClickListener(this.f190773u);
        if (nt0.n8.b().F()) {
            utVar.f192838b.setOnLongClickListener(q(cVar));
        }
    }
}
