package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class k5 extends a0 {
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44557tn);
        i5 i5Var = new i5();
        i5Var.a(ziVar);
        ziVar.setTag(i5Var);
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
    public boolean K(MenuItem item, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 menu, View v16, ContextMenu.ContextMenuInfo menuInfo, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(menuInfo, "menuInfo");
        kotlin.jvm.internal.o.g(msg, "msg");
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View v16, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 holder, nx4.c ui6, com.tencent.mm.storage.i8 msg, String userName) {
        rn0.q qVarU;
        bm3.a aVar;
        Object bVar;
        ForegroundColorSpan foregroundColorSpan;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(userName, "userName");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgRingtone", "fill item %d, msgId %d", Integer.valueOf(holder.getAdapterPosition()), Long.valueOf(msg.getMsgId()));
            String strJ = msg.j();
            if (strJ == null || (qVarU = rn0.q.u(strJ)) == null || (aVar = (bm3.a) qVarU.x(bm3.a.class)) == null) {
                return;
            }
            cm3.i iVar = aVar.f17003b;
            Activity activityG = ui6.g();
            String str = iVar.f25283h;
            String string = activityG.getString(R.string.f49220kd3);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String str2 = string + ' ' + str;
            Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(str2);
            kotlin.jvm.internal.o.f(spannableNewSpannable, "newSpannable(...)");
            int length = string.length();
            if ((msg.F & 16384) != 0) {
                bVar = new StyleSpan(0);
                foregroundColorSpan = new ForegroundColorSpan(is4.a.d(activityG, R.color.FG_1));
            } else {
                bVar = new ww4.b();
                foregroundColorSpan = new ForegroundColorSpan(is4.a.d(activityG, R.color.FG_1));
            }
            spannableNewSpannable.setSpan(foregroundColorSpan, 0, length, 17);
            spannableNewSpannable.setSpan(bVar, 0, str2.length(), 17);
            spannableNewSpannable.setSpan(new j5(ui6.g().getResources().getColor(R.color.f36137vo), ui6.g().getResources().getColor(R.color.f36139vq), activityG, userName, iVar), string.length() + 1, str2.length(), 18);
            TextView textView = ((i5) holder).f191469b;
            if (textView != null) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
            TextView textView2 = ((i5) holder).f191469b;
            if (textView2 != null) {
                textView2.setClickable(true);
            }
            TextView textView3 = ((i5) holder).f191469b;
            if (textView3 != null) {
                textView3.setText(spannableNewSpannable, TextView.BufferType.SPANNABLE);
            }
            tl3.b0 b0Var = tl3.b0.f365481a;
            String strQ0 = com.tencent.mm.sdk.platformtools.x8.q0(iVar.f25290o);
            kotlin.jvm.internal.o.f(strQ0, "getUnsignedLongString(...)");
            b0Var.e(msg, userName, strQ0);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgRingtone", "error happened parse msg info", null);
        }
    }
}
