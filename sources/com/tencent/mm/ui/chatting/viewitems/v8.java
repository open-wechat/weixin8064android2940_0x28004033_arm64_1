package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class v8 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f192853a;

    /* renamed from: b, reason: collision with root package name */
    public nx4.c f192854b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f192855c = true;

    public v8(boolean z16) {
        this.f192853a = z16;
    }

    public static final void c(float f16, View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = (int) (layoutParams.width * f16);
        layoutParams.height = (int) (layoutParams.height * f16);
        view.setLayoutParams(layoutParams);
    }

    public final void a(String str, ImageView imageView) {
        if (str == null || str.length() == 0) {
            q8 q8Var = w8.f192944a;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(imageView != null ? Integer.valueOf(imageView.getId()) : null);
            sb6.append(" URL is empty");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgFinderProduct", sb6.toString(), null);
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            return;
        }
        if (imageView != null) {
            ij0.f fVar = new ij0.f();
            fVar.f270468b = true;
            fVar.f270467a = true;
            ij0.i iVarA = fVar.a();
            fj0.e eVar = fj0.e.f229621a;
            fj0.a aVar = fj0.e.f229622b;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            aVar.c(str, imageView, iVarA);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x05ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(com.tencent.mm.ui.chatting.viewitems.a0 r42, com.tencent.mm.ui.chatting.viewitems.ChattingItemAppMsgFinderProduct$AppMsgFinderProductHolder r43, com.tencent.mm.ui.chatting.adapter.q r44, nx4.c r45, com.tencent.mm.storage.i8 r46, java.lang.String r47) {
        /*
            Method dump skipped, instructions count: 1575
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.v8.b(com.tencent.mm.ui.chatting.viewitems.a0, com.tencent.mm.ui.chatting.viewitems.ChattingItemAppMsgFinderProduct$AppMsgFinderProductHolder, com.tencent.mm.ui.chatting.adapter.q, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }

    public final View d(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        boolean z16 = this.f192853a;
        zi ziVar = z16 ? new zi(layoutInflater, R.layout.f44613ve) : new zi(layoutInflater, R.layout.f44663wz);
        ziVar.setTag(new ChattingItemAppMsgFinderProduct$AppMsgFinderProductHolder().build(ziVar, !z16));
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
            intent.putExtra("Retr_Msg_Type", 30);
            intent.putExtra("Multi_Retr", true);
            intent.putExtra("Retr_Msg_content", rn0.q.t(qVarU, null, null));
            intent.putExtra("Retr_go_to_chattingUI", false);
            intent.putExtra("Retr_show_success_tips", true);
            intent.putExtra("scene_from", 17);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activityG, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderProduct$FinderProductDelegate", "retransmit", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activityG.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activityG, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderProduct$FinderProductDelegate", "retransmit", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return true;
    }

    public final boolean f(a0 chattingItem, tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        kotlin.jvm.internal.o.g(chattingItem, "chattingItem");
        if (g4Var == null || view == null) {
            return false;
        }
        nx4.c cVar = this.f192854b;
        if (cVar != null) {
            if (this.f192853a) {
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
        if (this.f192853a || !msg.n2()) {
            return;
        }
        com.tencent.mm.pluginsdk.model.app.t0.z(msg);
        nt0.g9.f(msg.getMsgId(), msg.V0());
        ui6.H(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(wq4.vi2 r29, com.tencent.mm.ui.chatting.viewitems.ChattingItemAppMsgFinderProduct$AppMsgFinderProductHolder r30, float r31) {
        /*
            Method dump skipped, instructions count: 988
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.v8.h(wq4.vi2, com.tencent.mm.ui.chatting.viewitems.ChattingItemAppMsgFinderProduct$AppMsgFinderProductHolder, float):void");
    }
}
