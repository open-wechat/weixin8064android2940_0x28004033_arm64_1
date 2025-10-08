package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class zr extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f193223s;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f193224t;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44688xl);
        tt ttVar = new tt();
        ttVar.a(ziVar, true);
        ziVar.setTag(ttVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (menuItem.getItemId() != 111) {
            return false;
        }
        Intent intent = new Intent(cVar.g(), (Class<?>) MsgRetransmitUI.class);
        intent.putExtra("Retr_Msg_content", nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()));
        intent.putExtra("Retr_Msg_Type", 2);
        intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
        intent.putExtra("Retr_MsgTalker", i8Var.V0());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemVoiceRemindRemind", "onContextItemSelected", "(Landroid/view/MenuItem;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        cVar.W((Intent) arrayList.get(0));
        ie0.a.f(cVar, "com/tencent/mm/ui/chatting/viewitems/ChattingItemVoiceRemindRemind", "onContextItemSelected", "(Landroid/view/MenuItem;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        int iR = com.tencent.mm.pluginsdk.model.app.t0.r(nt0.g9.l(this.f193223s.B(), i8Var.j(), i8Var.J0()));
        long j16 = rn0.q.u(nt0.g9.l(this.f193223s.B(), i8Var.j(), i8Var.J0())).f347447l;
        if (j16 <= 0 || (j16 > 0 && iR >= 100)) {
            g4Var.c(iC, 111, 0, this.f193223s.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
        }
        if (this.f193223s.D()) {
            return true;
        }
        g4Var.c(iC, 100, 0, this.f193223s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean Y(nx4.c cVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        String str2;
        String str3;
        tt ttVar = (tt) g0Var;
        this.f193223s = cVar;
        String strX1 = i8Var.X1();
        rn0.q qVarU = rn0.q.u(strX1);
        q24.o oVarA = q24.o.a(strX1);
        if (oVarA != null && oVarA.f332709a != 0) {
            try {
                String strH = qp4.m1.h(cVar.g(), oVarA.f332709a);
                if (strH == null || strH.length() <= 0) {
                    str3 = "";
                } else {
                    String[] strArrSplit = strH.split(";");
                    str3 = "" + strArrSplit[0].replace(" ", "");
                    if (strArrSplit.length > 1) {
                        str3 = str3 + strArrSplit[1];
                    }
                }
                if (qVarU != null && qVarU.f347427g != null) {
                    str3 = str3 + " " + qVarU.f347427g;
                }
                ttVar.f192747b.setText(str3);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingItemVoiceRemindRemind", e16, "", new Object[0]);
            }
        }
        com.tencent.mm.sdk.platformtools.x8.G1(i8Var.j());
        if (com.tencent.mm.sdk.platformtools.x8.K0(i8Var.I0()) && oVarA.f332713e > 0) {
            com.tencent.mm.storage.i8 i8VarH2 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).H2(i8Var.V0(), oVarA.f332713e);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(i8VarH2.I0())) {
                String strX0 = q24.b0.x0(nt0.w1.s());
                if (com.tencent.mm.vfs.w6.d(q24.r.b(i8VarH2.I0(), false), q24.r.b(strX0, false), false) >= 0) {
                    i8Var.m1(strX0);
                    ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
                }
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(i8Var.I0()) && oVarA != null && (str2 = oVarA.f332714f) != null && str2.length() > 0 && oVarA.f332715g > 0 && this.f193224t == null) {
            String strX02 = q24.b0.x0(nt0.w1.s());
            String strB = q24.r.b(strX02, false);
            if (com.tencent.mm.sdk.platformtools.x8.K0(i8Var.I0())) {
                i8Var.m1(strX02);
                ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
                String str4 = qVarU.f347459o;
                com.tencent.mm.pluginsdk.model.app.d dVarH = com.tencent.mm.pluginsdk.model.app.t0.h(strB, i8Var.getMsgId(), i8Var.V0(), qVarU.f347419e, qVarU.f347415d, qVarU.f347459o, qVarU.f347447l, false);
                if (dVarH.field_mediaSvrId != null) {
                    com.tencent.mm.modelbase.s1 s1VarE = nt0.n8.e();
                    xr xrVar = new xr(this);
                    this.f193224t = xrVar;
                    s1VarE.a(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, xrVar);
                    nt0.n8.e().g(new oh3.l0(dVarH, true));
                }
            }
        }
        ttVar.f192748c.setOnClickListener(new yr(this, i8Var, ttVar));
        if (((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) cVar.f315255c.a(hx4.e2.class))).o0(i8Var.getMsgId())) {
            ttVar.f192748c.setImageResource(R.drawable.as6);
        } else {
            ttVar.f192748c.setImageResource(R.drawable.as8);
        }
        ttVar.clickArea.setTag(new gt(i8Var, cVar.B(), ttVar, null));
        if (nt0.n8.b().F()) {
            ttVar.clickArea.setOnLongClickListener(q(cVar));
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public String w(nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return cVar.v();
    }
}
