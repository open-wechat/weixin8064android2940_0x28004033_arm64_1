package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.sm2;

/* loaded from: classes7.dex */
public class j7 extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191559s;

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
            if (r0 != 0) goto L31
        L8:
            com.tencent.mm.ui.chatting.viewitems.zi r4 = new com.tencent.mm.ui.chatting.viewitems.zi
            java.lang.Class<m00.k0> r0 = m00.k0.class
            bv4.m r0 = bv4.n0.c(r0)
            m00.k0 r0 = (m00.k0) r0
            dz0.a7 r0 = (dz0.a7) r0
            int r0 = r0.sa()
            r1 = 1
            if (r0 != r1) goto L1f
            r0 = 2131493712(0x7f0c0350, float:1.8610912E38)
            goto L22
        L1f:
            r0 = 2131493711(0x7f0c034f, float:1.861091E38)
        L22:
            r4.<init>(r3, r0)
            com.tencent.mm.ui.chatting.viewitems.h7 r3 = new com.tencent.mm.ui.chatting.viewitems.h7
            r3.<init>()
            r0 = 0
            r3.a(r4, r0)
            r4.setTag(r3)
        L31:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.j7.B(android.view.LayoutInflater, android.view.View):android.view.View");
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
        if (!com.tencent.mm.sdk.platformtools.i9.SessionChannels.k(cVar.g(), null)) {
            return true;
        }
        m7.b(cVar.g(), i8Var);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        boolean z16 = !((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();
        if (i8Var != null) {
            oq4.l.g("favorite");
            if (!z16) {
                if (!nt0.s9.z(i8Var) && !nt0.s9.w(i8Var)) {
                    g4Var.c(iC, 111, 0, this.f191559s.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
                }
                if (!nt0.s9.z(i8Var)) {
                    g4Var.c(iC, 116, 0, this.f191559s.q().getString(R.string.hjg), R.raw.icons_filled_favorites);
                }
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        pp2.i iVar;
        if (!com.tencent.mm.sdk.platformtools.i9.SessionChannels.k(view.getContext(), null)) {
            return true;
        }
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null && (iVar = (pp2.i) qVarU.x(pp2.i.class)) != null) {
            Intent intent = new Intent();
            if ((iVar.f329481b.getInteger(25) & 4) > 0) {
                intent.putExtra("member_username", iVar.f329481b.getString(1));
            }
            intent.putExtra("feed_object_id", ah0.v.Y(iVar.f329481b.getString(0)));
            intent.putExtra("feed_object_nonceId", iVar.f329481b.getString(8));
            intent.putExtra("business_type", 0);
            intent.putExtra("finder_user_name", iVar.f329481b.getString(1));
            if (com.tencent.mm.storage.d3.E4(i8Var.V0())) {
                intent.putExtra("report_scene", 2);
            } else {
                intent.putExtra("report_scene", 1);
            }
            intent.putExtra("from_user", i8Var.V0());
            intent.putExtra("key_from_user_name", xc0.a.a(i8Var));
            intent.putExtra("key_ec_source", iVar.f329481b.getString(24));
            intent.putExtra("key_to_user_name", xc0.a.b(i8Var));
            intent.putExtra("tab_type", 6);
            intent.putExtra("key_source_comment_scene", iVar.f329481b.getInteger(29));
            if (iVar.f329481b.getByteString(26) != null) {
                intent.putExtra("key_share_byp_data", iVar.f329481b.getByteString(26).f181696a);
            }
            if (((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Qe()) {
                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(26, 2, 162, intent);
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                b32.a1.f11528a.q(cVar.g(), intent);
            } else {
                m7.c(view, cVar, iVar, intent, false, com.tencent.mm.storage.d3.E4(i8Var.V0()), i8Var);
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        this.f191559s = cVar;
        h7 h7Var = (h7) g0Var;
        h7Var.f191369m.animate().cancel();
        h7Var.f191369m.setTag(Long.valueOf(System.currentTimeMillis()));
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null) {
            pp2.i iVar = (pp2.i) qVarU.x(pp2.i.class);
            if (iVar != null) {
                boolean z16 = ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).sa() == 1;
                s65.a1.h(h7Var.convertView, new i7(this, cVar, iVar, str, i8Var));
                oe2.p1 p1Var = oe2.p1.f319052a;
                fj0.d dVarA = p1Var.a();
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                b32.l lVar = b32.l.f11570a;
                dVarA.c(new oe2.z3(iVar.f(), f40.f119622f), h7Var.f191358b, p1Var.h(oe2.o1.f319034p));
                TextView textView = h7Var.f191359c;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG = cVar.g();
                String strG = iVar.g();
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activityG, strG));
                int dimension = (int) h7Var.f191370n.getResources().getDimension(R.dimen.f36506cn);
                int iA = tp2.b.a(iVar.f329481b);
                String strB = tp2.b.b(iVar.f329481b);
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                b32.g1.f11555a.c(h7Var.f191359c, dimension, h7Var.f191370n, iA, strB);
                if (h7Var.f191376t != null) {
                    h7Var.f191376t.setContentDescription(iVar.g() + " " + iVar.f329481b.getString(4));
                }
                LinkedList list = iVar.f329481b.getList(7);
                if (!list.isEmpty()) {
                    sm2 sm2Var = (sm2) list.get(0);
                    String string = sm2Var.getString(6);
                    String string2 = (sm2Var.getString(8) == null || sm2Var.getString(8).isEmpty()) ? sm2Var.getString(2) : sm2Var.getString(8);
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    lVar.d(string2, h7Var.f191360d, oe2.o1.E);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        lVar.d(string, null, oe2.o1.C);
                    }
                    m7.a(h7Var, list, iVar.f329481b);
                }
                if (iVar.f329481b.getInteger(5) == 1) {
                    h7Var.f191361e.setVisibility(8);
                    h7Var.f191360d.setVisibility(8);
                    TextView textView2 = h7Var.f191362f;
                    x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                    Activity activityG2 = cVar.g();
                    String string3 = iVar.f329481b.getString(4);
                    ((w90.e) xVar2).getClass();
                    textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activityG2, string3));
                    h7Var.f191362f.setVisibility(0);
                } else {
                    h7Var.f191361e.setVisibility(8);
                    h7Var.f191360d.setVisibility(0);
                    h7Var.f191362f.setVisibility(8);
                    if (iVar.f329481b.getInteger(5) == 4 || iVar.f329481b.getInteger(5) == 6) {
                        h7Var.f191365i.setVisibility(0);
                        h7Var.f191367k.setVisibility(8);
                    } else if (iVar.f329481b.getInteger(5) == 2) {
                        h7Var.f191365i.setVisibility(8);
                        if (((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).df()) {
                            h7Var.f191367k.setVisibility(8);
                        } else {
                            h7Var.f191367k.setVisibility(0);
                            h7Var.f191367k.f160785e = list.size();
                        }
                    } else {
                        h7Var.f191365i.setVisibility(8);
                    }
                }
                if (z16) {
                    View view = h7Var.f191372p;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderFeed$ChattingItemAppMsgFinderFeedFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderFeed$ChattingItemAppMsgFinderFeedFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    View view2 = h7Var.f191372p;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderFeed$ChattingItemAppMsgFinderFeedFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderFeed$ChattingItemAppMsgFinderFeedFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    com.tencent.mm.ui.oj.o0(h7Var.f191359c.getPaint(), 0.8f);
                }
                LinearLayout linearLayout = h7Var.f191371o;
                if (linearLayout != null) {
                    hn.b.b(linearLayout, R.drawable.aci, z16 ? R.drawable.ach : R.drawable.acg);
                }
                if ((iVar.f329481b.getInteger(25) & 4) > 0) {
                    View view3 = h7Var.f191373q;
                    if (view3 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(0);
                        Collections.reverse(arrayList3);
                        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderFeed$ChattingItemAppMsgFinderFeedFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderFeed$ChattingItemAppMsgFinderFeedFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                } else {
                    View view4 = h7Var.f191373q;
                    if (view4 != null) {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(8);
                        Collections.reverse(arrayList4);
                        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderFeed$ChattingItemAppMsgFinderFeedFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(view4, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderFeed$ChattingItemAppMsgFinderFeedFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
                LinearLayout linearLayout2 = h7Var.f191371o;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                View view5 = h7Var.f191374r;
                if (view5 != null) {
                    if (z16) {
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(8);
                        Collections.reverse(arrayList5);
                        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderFeed$ChattingItemAppMsgFinderFeedFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                        ie0.a.f(view5, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderFeed$ChattingItemAppMsgFinderFeedFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    } else {
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(0);
                        Collections.reverse(arrayList6);
                        ie0.a.d(view5, arrayList6.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderFeed$ChattingItemAppMsgFinderFeedFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view5.setVisibility(((Integer) arrayList6.get(0)).intValue());
                        ie0.a.f(view5, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderFeed$ChattingItemAppMsgFinderFeedFrom", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        TextView textView3 = (TextView) h7Var.f191374r.findViewById(R.id.bnp);
                        x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
                        Activity activityG3 = cVar.g();
                        String strG2 = iVar.g();
                        ((w90.e) xVar3).getClass();
                        textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activityG3, strG2));
                        textView3.setVisibility(0);
                        textView3.setTextSize(1, 14.0f);
                    }
                }
                LinearLayout linearLayout3 = (LinearLayout) h7Var.f191372p.findViewById(R.id.f40347bn3);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout3.getLayoutParams();
                layoutParams.topMargin = com.tencent.mm.ui.lk.a(h7Var.f191358b.getContext(), 8);
                linearLayout3.setLayoutParams(layoutParams);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) h7Var.f191358b.getLayoutParams();
                layoutParams2.width = com.tencent.mm.ui.lk.a(h7Var.f191358b.getContext(), 20);
                layoutParams2.height = com.tencent.mm.ui.lk.a(h7Var.f191358b.getContext(), 20);
                h7Var.f191358b.setLayoutParams(layoutParams2);
                h7Var.f191363g.setVisibility(8);
                FrameLayout frameLayout = h7Var.f191375s;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
            }
            h7Var.f191376t.setOnClickListener(s(cVar));
            h7Var.f191376t.setOnLongClickListener(q(cVar));
            h7Var.f191376t.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
            h7Var.f191376t.setTag(new gt(i8Var, this.f191559s.B(), h7Var, null));
        }
    }
}
