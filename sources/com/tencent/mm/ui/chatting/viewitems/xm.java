package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.Map;

/* loaded from: classes7.dex */
public final class xm extends a0 implements com.tencent.neattextview.textview.view.f, com.tencent.mm.ui.chatting.a6 {
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater inflater, View view) {
        kotlin.jvm.internal.o.g(inflater, "inflater");
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(inflater, R.layout.dzd);
        cq cqVar = new cq();
        cqVar.a(ziVar, false);
        ziVar.setTag(cqVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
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
        Object tag = v16.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ChattingItemTranslate.TransItemTag");
        ((iq) tag).c();
        menu.clear();
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View v16, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View v16, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // com.tencent.neattextview.textview.view.f
    public boolean e(View view, MotionEvent event) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(event, "event");
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 tag, nx4.c ui6, com.tencent.mm.storage.i8 msg, String userName) throws Exception {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(userName, "userName");
        cq cqVar = (cq) tag;
        cqVar.f190748b.setTag(R.id.bon, Long.valueOf(msg.getMsgId()));
        cqVar.f190748b.setTag(R.id.rfh, msg.V0());
        cqVar.f190748b.setTag(R.id.bom, Boolean.TRUE);
        cqVar.f190748b.setMaxLines(Integer.MAX_VALUE);
        cqVar.f190748b.setTag(new iq(msg, ui6.B(), cqVar, null));
        Map map = rn0.q.u(msg.X1()).D2;
        V(cqVar, msg.S0() < 2, true);
        zm zmVar = an.f190608a;
        kotlin.jvm.internal.o.d(map);
        zm.a(zmVar, ui6, cqVar, map);
        l(cqVar, ui6, msg, userName);
        k(cqVar, ui6, userName, msg);
        cqVar.f190748b.setOnLongClickListener(q(ui6));
        MMNeat7extView mMNeat7extView = cqVar.f190748b;
        mMNeat7extView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w(mMNeat7extView, new com.tencent.mm.pluginsdk.ui.span.w0(cqVar.f190748b.getContext())));
    }
}
