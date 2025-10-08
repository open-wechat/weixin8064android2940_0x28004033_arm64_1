package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.res.Resources;
import android.text.Spannable;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public final class xe extends a0 {
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44564tu);
        ve veVar = new ve();
        veVar.a(ziVar);
        ziVar.setTag(veVar);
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
    public void j(g0 holder, nx4.c ui6, com.tencent.mm.storage.i8 msg, String userName) throws Resources.NotFoundException {
        MMNeat7extView mMNeat7extView;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(userName, "userName");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgRingtone", "fill item %d, msgId %d", Integer.valueOf(holder.getAdapterPosition()), Long.valueOf(msg.getMsgId()));
            Activity activityG = ui6.g();
            MMNeat7extView mMNeat7extView2 = ((ve) holder).f192865c;
            if (mMNeat7extView2 == null || (mMNeat7extView = ((ve) holder).f192864b) == null) {
                return;
            }
            mMNeat7extView2.l(0, activityG.getResources().getDimensionPixelSize(R.dimen.f36665h2) * is4.a.q(activityG));
            mMNeat7extView2.setPadding(activityG.getResources().getDimensionPixelSize(R.dimen.f36688hq), activityG.getResources().getDimensionPixelSize(R.dimen.f36688hq), activityG.getResources().getDimensionPixelSize(R.dimen.f36688hq), activityG.getResources().getDimensionPixelSize(R.dimen.f36688hq));
            mMNeat7extView2.setTextGravity(1);
            mMNeat7extView2.setClickable(true);
            mMNeat7extView.l(0, activityG.getResources().getDimensionPixelSize(R.dimen.f36665h2) * is4.a.q(activityG));
            mMNeat7extView.setPadding(activityG.getResources().getDimensionPixelSize(R.dimen.f36688hq), activityG.getResources().getDimensionPixelSize(R.dimen.f36688hq), activityG.getResources().getDimensionPixelSize(R.dimen.f36688hq), activityG.getResources().getDimensionPixelSize(R.dimen.f36688hq));
            mMNeat7extView.setTextGravity(1);
            mMNeat7extView.setClickable(true);
            int color = ui6.g().getResources().getColor(R.color.f36137vo);
            int color2 = ui6.g().getResources().getColor(R.color.f36139vq);
            int type = msg.getType();
            String[] strArrC = type != 85 ? type != 86 ? null : tl3.b0.f365481a.c() : tl3.b0.f365481a.d();
            if (strArrC == null) {
                return;
            }
            String str = (String) ph5.z.J(strArrC);
            String str2 = (String) ph5.z.a0(strArrC);
            Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(str2);
            kotlin.jvm.internal.o.f(spannableNewSpannable, "newSpannable(...)");
            spannableNewSpannable.setSpan(new we(color, color2, userName, msg, ui6), 0, str2.length(), 18);
            mMNeat7extView.setTextColor(ui6.g().getResources().getColor(R.color.FG_2));
            mMNeat7extView.c(spannableNewSpannable, TextView.BufferType.SPANNABLE, null);
            msg.g1(str + str2);
            int i16 = com.tencent.mm.ui.chatting.adapter.q.f186802a;
            com.tencent.mm.ui.chatting.adapter.q qVar = com.tencent.mm.ui.chatting.adapter.p.f186801a;
            mMNeat7extView.setTag(new gt(msg, false, qVar, "", false));
            mMNeat7extView.setBackground(ui6.g().getResources().getDrawable(R.drawable.f38030ns));
            mMNeat7extView2.setTextColor(ui6.g().getResources().getColor(R.color.FG_2));
            mMNeat7extView2.b(str);
            mMNeat7extView2.setTag(new gt(msg, false, qVar, "", false));
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgRingtone", "error happened parse msg info", null);
        }
    }
}
