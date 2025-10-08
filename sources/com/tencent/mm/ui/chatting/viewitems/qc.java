package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.k94;

/* loaded from: classes7.dex */
public class qc extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192161s;

    /* JADX WARN: Removed duplicated region for block: B:5:0x0008  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View B(android.view.LayoutInflater r3, android.view.View r4) {
        /*
            r2 = this;
            if (r4 == 0) goto L8
            java.lang.Object r0 = r4.getTag()
            if (r0 != 0) goto L30
        L8:
            com.tencent.mm.ui.chatting.viewitems.zi r4 = new com.tencent.mm.ui.chatting.viewitems.zi
            java.lang.Class<m00.k0> r0 = m00.k0.class
            bv4.m r0 = bv4.n0.c(r0)
            m00.k0 r0 = (m00.k0) r0
            dz0.a7 r0 = (dz0.a7) r0
            int r0 = r0.sa()
            r1 = 1
            if (r0 != r1) goto L1f
            r0 = 2131493795(0x7f0c03a3, float:1.861108E38)
            goto L22
        L1f:
            r0 = 2131493794(0x7f0c03a2, float:1.8611078E38)
        L22:
            r4.<init>(r3, r0)
            com.tencent.mm.ui.chatting.viewitems.mc r3 = new com.tencent.mm.ui.chatting.viewitems.mc
            r3.<init>()
            r3.a(r4, r1)
            r4.setTag(r3)
        L30:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.qc.B(android.view.LayoutInflater, android.view.View):android.view.View");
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
        lc.b(cVar.g(), i8Var);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        boolean z16 = !((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();
        if (i8Var != null && !z16) {
            g4Var.c(iC, 111, 0, this.f192161s.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
            oq4.l.g("favorite");
            if ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f192161s) && a0.F(i8Var.V0()) && !this.f192161s.y()) {
                g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        pp2.o oVar;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null && (oVar = (pp2.o) qVarU.x(pp2.o.class)) != null) {
            Intent intent = new Intent();
            intent.putExtra("feed_object_id", ah0.v.Y(oVar.f329520b.getString(0)));
            intent.putExtra("feed_object_nonceId", oVar.f329520b.getString(7));
            intent.putExtra("business_type", 1);
            intent.putExtra("finder_user_name", oVar.f329520b.getString(1));
            if (com.tencent.mm.storage.d3.E4(i8Var.V0())) {
                intent.putExtra("report_scene", 2);
                intent.putExtra("key_finder_teen_mode_scene", 2);
            } else {
                intent.putExtra("report_scene", 1);
                intent.putExtra("key_finder_teen_mode_scene", 1);
            }
            intent.putExtra("key_finder_teen_mode_check", true);
            intent.putExtra("key_finder_teen_mode_user_name", oVar.f329520b.getString(2));
            intent.putExtra("key_finder_teen_mode_user_id", oVar.f329520b.getString(1));
            intent.putExtra("from_user", i8Var.V0());
            intent.putExtra("key_from_user_name", xc0.a.a(i8Var));
            intent.putExtra("key_to_user_name", xc0.a.b(i8Var));
            intent.putExtra("tab_type", 6);
            lc.c(view, cVar, oVar, intent, true, com.tencent.mm.storage.d3.E4(i8Var.V0()));
        }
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
        boolean z16;
        this.f192161s = cVar;
        mc mcVar = (mc) g0Var;
        mcVar.f191785l.animate().cancel();
        mcVar.f191785l.setTag(Long.valueOf(System.currentTimeMillis()));
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        boolean z17 = false;
        if (qVarU != null) {
            pp2.o oVar = (pp2.o) qVarU.x(pp2.o.class);
            if (oVar != null) {
                s65.a1.h(mcVar.convertView, new pc(this, cVar, oVar));
                oe2.p1 p1Var = oe2.p1.f319052a;
                fj0.d dVarA = p1Var.a();
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                b32.l lVar = b32.l.f11570a;
                String string = oVar.f329520b.getString(3);
                if (string == null) {
                    string = "";
                }
                dVarA.c(new oe2.z3(string, f40.f119622f), mcVar.f191775b, p1Var.h(oe2.o1.f319034p));
                TextView textView = mcVar.f191776c;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG = cVar.g();
                String string2 = oVar.f329520b.getString(2);
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activityG, string2));
                LinkedList list = oVar.f329520b.getList(6);
                if (!list.isEmpty()) {
                    if (com.tencent.mm.sdk.platformtools.x8.K0(((k94) list.get(0)).getString(4))) {
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        lVar.d(((k94) list.get(0)).getString(1), mcVar.f191777d, oe2.o1.C);
                    } else {
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        lVar.d(((k94) list.get(0)).getString(4), mcVar.f191777d, oe2.o1.C);
                    }
                    lc.a(mcVar, list);
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(oVar.f329520b.getString(4))) {
                    mcVar.f191778e.setVisibility(8);
                } else {
                    TextView textView2 = mcVar.f191778e;
                    x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                    Activity activityG2 = cVar.g();
                    String string3 = oVar.f329520b.getString(4);
                    ((w90.e) xVar2).getClass();
                    textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activityG2, string3));
                    mcVar.f191778e.setVisibility(8);
                }
                mcVar.f191777d.setVisibility(0);
                mcVar.f191779f.setVisibility(8);
                mcVar.f191781h.setVisibility(0);
                mcVar.f191783j.setVisibility(8);
                if (((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).sa() == 1) {
                    View view = mcVar.f191786m;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMegaVideo$ChattingItemAppMsgMegaVideoTo", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMegaVideo$ChattingItemAppMsgMegaVideoTo", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    View view2 = mcVar.f191786m;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMegaVideo$ChattingItemAppMsgMegaVideoTo", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMegaVideo$ChattingItemAppMsgMegaVideoTo", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    com.tencent.mm.ui.oj.o0(mcVar.f191776c.getPaint(), 0.8f);
                }
            }
            mcVar.clickArea.setOnClickListener(s(cVar));
            mcVar.clickArea.setOnLongClickListener(q(cVar));
            mcVar.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
            mcVar.clickArea.setTag(new gt(i8Var, this.f192161s.B(), mcVar, null));
        }
        ProgressBar progressBar = mcVar.uploadingPB;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        ImageView imageView = mcVar.f191782i;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (i8Var.S0() < 2) {
            z16 = true;
            z17 = true;
        } else {
            z16 = true;
        }
        V(mcVar, z17, z16);
        R(mcVar, i8Var, cVar.r(), cVar.B(), cVar, this);
    }
}
