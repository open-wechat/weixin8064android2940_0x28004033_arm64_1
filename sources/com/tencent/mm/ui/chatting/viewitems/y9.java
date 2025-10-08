package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public final class y9 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f193103a;

    /* renamed from: b, reason: collision with root package name */
    public nx4.c f193104b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f193105c = true;

    public y9(boolean z16) {
        this.f193103a = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(com.tencent.mm.ui.chatting.viewitems.y9 r4, java.lang.String r5, com.tencent.mm.storage.i8 r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r4.getClass()
            boolean r0 = r8 instanceof com.tencent.mm.ui.chatting.viewitems.s9
            if (r0 == 0) goto L16
            r0 = r8
            com.tencent.mm.ui.chatting.viewitems.s9 r0 = (com.tencent.mm.ui.chatting.viewitems.s9) r0
            int r1 = r0.f192381f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f192381f = r1
            goto L1b
        L16:
            com.tencent.mm.ui.chatting.viewitems.s9 r0 = new com.tencent.mm.ui.chatting.viewitems.s9
            r0.<init>(r4, r8)
        L1b:
            java.lang.Object r4 = r0.f192379d
            uh5.a r8 = uh5.a.f373049d
            int r1 = r0.f192381f
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            kotlin.ResultKt.throwOnFailure(r4)
            goto L64
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r4)
            java.lang.Class<ox.o1> r4 = ox.o1.class
            bv4.m r1 = bv4.n0.c(r4)
            ox.o1 r1 = (ox.o1) r1
            nx.l r1 = (nx.l) r1
            r3 = 0
            int r6 = r1.Fa(r6, r7, r3)
            bv4.m r4 = bv4.n0.c(r4)
            ox.o1 r4 = (ox.o1) r4
            gf5.p40 r7 = new gf5.p40
            r7.<init>()
            r7.f243257d = r5
            boolean[] r5 = r7.f243258e
            r5[r2] = r2
            java.util.List r5 = ph5.b0.c(r7)
            r0.f192381f = r2
            nx.l r4 = (nx.l) r4
            java.lang.Object r4 = r4.da(r5, r6, r3, r0)
            if (r4 != r8) goto L64
            goto L71
        L64:
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L6f
            java.lang.Object r4 = ph5.n0.X(r4)
            gf5.r40 r4 = (gf5.r40) r4
            goto L70
        L6f:
            r4 = 0
        L70:
            r8 = r4
        L71:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.y9.a(com.tencent.mm.ui.chatting.viewitems.y9, java.lang.String, com.tencent.mm.storage.i8, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void j(float f16, View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = (int) (layoutParams.width * f16);
        layoutParams.height = (int) (layoutParams.height * f16);
        view.setLayoutParams(layoutParams);
    }

    public final void b(ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder chattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder, List list) {
        String str = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgFinderShopWindowNew", "fill with imgList = " + list, null);
        if (list.size() < 3) {
            ViewGroup productsContainder = chattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder.getProductsContainder();
            if (productsContainder != null) {
                productsContainder.setVisibility(8);
            }
            View bottomDivider = chattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder.getBottomDivider();
            if (bottomDivider == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(bottomDivider, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindowNew$FinderShopWindowDelegate", "fillProductImg", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            bottomDivider.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(bottomDivider, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindowNew$FinderShopWindowDelegate", "fillProductImg", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ViewGroup productsContainder2 = chattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder.getProductsContainder();
        if (productsContainder2 != null) {
            productsContainder2.setVisibility(0);
        }
        View bottomDivider2 = chattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder.getBottomDivider();
        if (bottomDivider2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(bottomDivider2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindowNew$FinderShopWindowDelegate", "fillProductImg", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            bottomDivider2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(bottomDivider2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindowNew$FinderShopWindowDelegate", "fillProductImg", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ViewGroup productsContainder3 = chattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder.getProductsContainder();
        if (productsContainder3 != null) {
            g4.w1 w1Var = new g4.w1(productsContainder3);
            int i16 = 0;
            while (w1Var.hasNext()) {
                Object next = w1Var.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                View view = (View) next;
                z9 z9Var = (z9) ph5.n0.Y(list, i16);
                String str2 = z9Var != null ? z9Var.f193183a : str;
                if (str2 == null || str2.length() == 0) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(4);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindowNew$FinderShopWindowDelegate", "fillProductImg", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindowNew$FinderShopWindowDelegate", "fillProductImg", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(0);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindowNew$FinderShopWindowDelegate", "fillProductImg", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindowNew$FinderShopWindowDelegate", "fillProductImg", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    boolean z16 = view instanceof ViewGroup;
                    ViewGroup viewGroup = z16 ? (ViewGroup) view : null;
                    ImageView imageView = viewGroup != null ? (ImageView) viewGroup.findViewById(R.id.f42748l74) : null;
                    ViewGroup viewGroup2 = z16 ? (ViewGroup) view : null;
                    View viewFindViewById = viewGroup2 != null ? viewGroup2.findViewById(R.id.l7v) : null;
                    if (imageView != null) {
                        gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(((dz0.p7) ((v52.d5) bv4.n0.c(v52.d5.class))).aa(str2, f40.f119622f));
                        u9 u9Var = new u9(imageView, z9Var, viewFindViewById, str2);
                        cVarA.getClass();
                        cVarA.f247285d = u9Var;
                        cVarA.f();
                    }
                }
                i16 = i17;
                str = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0168  */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(com.tencent.mm.ui.chatting.viewitems.a0 r32, com.tencent.mm.ui.chatting.viewitems.ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder r33, com.tencent.mm.ui.chatting.adapter.q r34, nx4.c r35, com.tencent.mm.storage.i8 r36, java.lang.String r37) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.y9.c(com.tencent.mm.ui.chatting.viewitems.a0, com.tencent.mm.ui.chatting.viewitems.ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder, com.tencent.mm.ui.chatting.adapter.q, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }

    public final View d(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        boolean z16 = this.f193103a;
        zi ziVar = z16 ? new zi(layoutInflater, R.layout.f44605v5) : new zi(layoutInflater, R.layout.f44654wp);
        ziVar.setTag(new ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder().build(ziVar, !z16));
        return ziVar;
    }

    public final boolean e(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 msg) {
        rn0.q qVarU;
        kotlin.jvm.internal.o.g(msg, "msg");
        if (menuItem == null || cVar == null || menuItem.getItemId() != 111) {
            return false;
        }
        Activity activityG = cVar.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(msg.j()) && (qVarU = rn0.q.u(msg.j())) != null) {
            Intent intent = new Intent(activityG, (Class<?>) MsgRetransmitUI.class);
            intent.putExtra("Retr_Msg_Id", msg.getMsgId());
            intent.putExtra("Retr_MsgTalker", msg.V0());
            intent.putExtra("Retr_Msg_Type", 37);
            intent.putExtra("Multi_Retr", true);
            intent.putExtra("Retr_Msg_content", rn0.q.t(qVarU, null, null));
            intent.putExtra("Retr_go_to_chattingUI", false);
            intent.putExtra("Retr_show_success_tips", true);
            intent.putExtra("scene_from", 17);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activityG, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindowNew$FinderShopWindowDelegate", "retransmit", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activityG.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activityG, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindowNew$FinderShopWindowDelegate", "retransmit", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return true;
    }

    public final boolean f(a0 chattingItem, tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        kotlin.jvm.internal.o.g(chattingItem, "chattingItem");
        if (g4Var == null || view == null) {
            return false;
        }
        nx4.c cVar = this.f193104b;
        if (cVar != null) {
            if (this.f193103a) {
                Object tag = view.getTag();
                kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag");
                int iC = ((gt) tag).c();
                if (i8Var != null) {
                    if (!nt0.s9.z(i8Var) && !nt0.s9.w(i8Var)) {
                        g4Var.c(iC, 111, 0, cVar.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
                    }
                    g4Var.removeItem(116);
                }
            } else {
                Object tag2 = view.getTag();
                kotlin.jvm.internal.o.e(tag2, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag");
                int iC2 = ((gt) tag2).c();
                if (i8Var != null) {
                    if (!nt0.s9.z(i8Var) && !nt0.s9.w(i8Var)) {
                        g4Var.c(iC2, 111, 0, cVar.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
                    }
                    g4Var.removeItem(116);
                    if ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, cVar) && a0.F(i8Var.V0()) && !cVar.y()) {
                        g4Var.c(iC2, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
                    }
                }
            }
        }
        return true;
    }

    public final void g(View v16, nx4.c ui6, com.tencent.mm.storage.i8 msg) throws Throwable {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (this.f193103a || !msg.n2()) {
            return;
        }
        com.tencent.mm.pluginsdk.model.app.t0.z(msg);
        nt0.g9.f(msg.getMsgId(), msg.V0());
        ui6.H(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x020f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(com.tencent.mm.ui.chatting.viewitems.ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder r23, wq4.ln2 r24) {
        /*
            Method dump skipped, instructions count: 801
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.y9.h(com.tencent.mm.ui.chatting.viewitems.ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder, wq4.ln2):void");
    }

    public final void i(View view, float f16, Context context) {
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = is4.a.a(context, f16);
        }
        if (view == null) {
            return;
        }
        view.setLayoutParams(marginLayoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(wq4.ln2 r32, com.tencent.mm.ui.chatting.viewitems.ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder r33) {
        /*
            Method dump skipped, instructions count: 994
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.y9.k(wq4.ln2, com.tencent.mm.ui.chatting.viewitems.ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder):void");
    }
}
