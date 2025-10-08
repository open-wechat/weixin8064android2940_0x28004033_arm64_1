package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;
import wq4.m52;

/* loaded from: classes9.dex */
public final class u7 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f192774a;

    /* renamed from: b, reason: collision with root package name */
    public nx4.c f192775b;

    public u7(boolean z16) {
        this.f192774a = z16;
    }

    public final void a(a0 chattingItem, r7 r7Var, com.tencent.mm.ui.chatting.adapter.q qVar, nx4.c ui6, com.tencent.mm.storage.i8 msg, String str) {
        String string;
        String string2;
        String string3;
        pp2.d dVar;
        kotlin.jvm.internal.o.g(chattingItem, "chattingItem");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (r7Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveThemeDelegate", "filling not AppMsgFinderLiveThemeHolder", null);
            return;
        }
        this.f192775b = ui6;
        rn0.q qVarU = rn0.q.u(msg.X1());
        m52 m52Var = (qVarU == null || (dVar = (pp2.d) qVarU.x(pp2.d.class)) == null) ? null : dVar.f329419b;
        TextView textView = r7Var.f192238f;
        if (textView != null) {
            textView.setMaxLines(3);
        }
        TextView textView2 = r7Var.f192238f;
        String str2 = "";
        if (textView2 != null) {
            if (m52Var == null || (string3 = m52Var.getString(1)) == null) {
                string3 = "";
            }
            textView2.setText(string3);
        }
        TextView textView3 = r7Var.f192244l;
        if (textView3 != null) {
            textView3.setMaxLines(2);
        }
        TextView textView4 = r7Var.f192244l;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        TextView textView5 = r7Var.f192244l;
        if (textView5 != null) {
            if (m52Var == null || (string2 = m52Var.getString(0)) == null) {
                string2 = "";
            }
            textView5.setText(string2);
        }
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.raw.app_attach_file_icon_webpage;
        fVar.f417303x = i1.j();
        fVar.f417282c = true;
        fVar.f417286g = au.a.a();
        fVar.f417305z = new xp4.m0(0);
        fVar.A = new xp4.v(0);
        int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 50);
        int iB2 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 50);
        fVar.f417289j = iB;
        fVar.f417290k = iB2;
        fVar.f417280a = true;
        fVar.f417299t = true;
        fVar.f417300u = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 1);
        vu0.a aVarB = vu0.a.b();
        if (m52Var != null && (string = m52Var.getString(2)) != null) {
            str2 = string;
        }
        aVarB.h(str2, r7Var.f192236d, fVar.a());
        r7Var.b(r7Var.f192237e);
        TextView textView6 = r7Var.f192238f;
        if (textView6 != null) {
            textView6.setTextColor(ui6.g().getResources().getColor(R.color.t_));
        }
        MMImageView mMImageView = r7Var.f192236d;
        if (mMImageView != null) {
            mMImageView.setVisibility(0);
        }
        RelativeLayout relativeLayout = r7Var.f192255w;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        TextView textView7 = r7Var.f192238f;
        if (textView7 != null) {
            textView7.setVisibility(0);
        }
        r7Var.b(r7Var.f192246n);
        r7Var.b(r7Var.f192248p);
        r7Var.b(r7Var.f192247o);
        r7Var.b(r7Var.f192257y);
        r7Var.b(r7Var.f192258z);
        r7Var.b(r7Var.f192241i);
        r7Var.b(r7Var.f192242j);
        View view = r7Var.f192256x;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderLiveTheme$FinderLiveThemeDelegate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderLiveTheme$AppMsgFinderLiveThemeHolder;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderLiveTheme$FinderLiveThemeDelegate", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem;Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderLiveTheme$AppMsgFinderLiveThemeHolder;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        r7Var.b(r7Var.B);
        r7Var.b(r7Var.C);
        r7Var.resetChatBubbleWidth(r7Var.clickArea, ((Number) ((oh5.n) r7Var.D).getValue()).intValue());
        r7Var.b(r7Var.A);
        View view2 = r7Var.f192256x;
        int i16 = R.drawable.f37984mi;
        boolean z16 = this.f192774a;
        if (view2 != null) {
            view2.setBackgroundResource(z16 ? R.drawable.f37984mi : R.drawable.f38048ob);
        }
        View view3 = r7Var.clickArea;
        if (view3 != null) {
            if (!z16) {
                i16 = R.drawable.f38048ob;
            }
            view3.setBackgroundResource(i16);
        }
        View view4 = r7Var.f192256x;
        if (view4 != null) {
            view4.setPadding(0, ui6.g().getResources().getDimensionPixelSize(R.dimen.f36695hx), 0, 0);
        }
        r7Var.b(r7Var.f192243k);
        r7Var.b(r7Var.f192239g);
        r7Var.b(r7Var.f192240h);
        r7Var.b(r7Var.f192250r);
        ImageView imageView = r7Var.f192249q;
        if (imageView != null) {
            imageView.setOnClickListener(null);
        }
        r7Var.b(r7Var.f192249q);
        LinearLayout linearLayout = r7Var.f192252t;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        r7Var.b(r7Var.f192245m);
        LinearLayout linearLayout2 = r7Var.f192254v;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        r7Var.b(r7Var.f192253u);
        r7Var.b(r7Var.f192251s);
        r7Var.clickArea.setOnClickListener(chattingItem.s(ui6));
        r7Var.clickArea.setOnLongClickListener(chattingItem.q(ui6));
        View view5 = r7Var.clickArea;
        hx4.w wVar = (hx4.w) ui6.f315255c.a(hx4.w.class);
        view5.setOnTouchListener(wVar != null ? ((com.tencent.mm.ui.chatting.adapter.k) wVar).f186784s1 : null);
        r7Var.clickArea.setTag(new gt(msg, ui6.B(), r7Var, null));
        ImageView imageView2 = r7Var.f192235c;
        if (imageView2 != null) {
            kotlin.jvm.internal.o.d(imageView2);
            imageView2.setVisibility(8);
        }
        chattingItem.V(r7Var, msg.S0() < 2, true);
    }

    public final View b(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        boolean z16 = this.f192774a;
        View ziVar = new zi(layoutInflater, z16 ? R.layout.dzp : R.layout.f44671e02);
        r7 r7Var = new r7();
        r7Var.a(ziVar, !z16);
        ziVar.setTag(r7Var);
        return ziVar;
    }

    public final boolean c(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 msg) {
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
            intent.putExtra("Retr_Msg_Type", 38);
            intent.putExtra("Multi_Retr", true);
            intent.putExtra("Retr_Msg_content", rn0.q.t(qVarU, null, null));
            intent.putExtra("Retr_go_to_chattingUI", false);
            intent.putExtra("Retr_show_success_tips", true);
            intent.putExtra("scene_from", 17);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activityG, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderLiveTheme$FinderLiveThemeDelegate", "retransmit", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activityG.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activityG, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderLiveTheme$FinderLiveThemeDelegate", "retransmit", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return true;
    }

    public final boolean d(a0 chattingItem, tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        kotlin.jvm.internal.o.g(chattingItem, "chattingItem");
        if (g4Var == null || view == null) {
            return false;
        }
        nx4.c cVar = this.f192775b;
        if (cVar != null) {
            if (this.f192774a) {
                Object tag = view.getTag();
                kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag");
                int iC = ((gt) tag).c();
                if (i8Var != null && !nt0.s9.z(i8Var) && !nt0.s9.w(i8Var)) {
                    g4Var.c(iC, 111, 0, cVar.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
                }
            } else {
                Object tag2 = view.getTag();
                kotlin.jvm.internal.o.e(tag2, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag");
                int iC2 = ((gt) tag2).c();
                if (i8Var != null) {
                    if (!nt0.s9.z(i8Var) && !nt0.s9.w(i8Var)) {
                        g4Var.c(iC2, 111, 0, cVar.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
                    }
                    if ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, cVar) && a0.F(i8Var.V0()) && !cVar.y()) {
                        g4Var.c(iC2, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
                    }
                }
            }
        }
        return true;
    }
}
