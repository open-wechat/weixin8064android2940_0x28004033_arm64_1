package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class n extends j {
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater inflater, View view) {
        kotlin.jvm.internal.o.g(inflater, "inflater");
        if (view != null && view.getTag() != null) {
            return view;
        }
        zi ziVar = new zi(inflater, R.layout.f44649wj);
        ziVar.setTag(new ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder().createAppMsgFinderFeedHolder(ziVar, true));
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem item, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (item.getItemId() != 111) {
            return false;
        }
        z.f193157a.o(ui6, msg);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 menu, View v16, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        Object tag = v16.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag");
        int iC = ((gt) tag).c();
        if (i8Var != null) {
            x xVar = z.f193157a;
            if (xVar.d(i8Var) && !nt0.s9.z(i8Var) && !nt0.s9.w(i8Var)) {
                nx4.c cVar = this.f191537x;
                kotlin.jvm.internal.o.d(cVar);
                menu.c(iC, 111, 0, cVar.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
                xVar.n(i8Var);
            }
            menu.removeItem(116);
            if ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f191537x) && a0.F(i8Var.V0())) {
                nx4.c cVar2 = this.f191537x;
                kotlin.jvm.internal.o.d(cVar2);
                if (!cVar2.y()) {
                    menu.c(iC, 123, 0, v16.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
                }
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View v16, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        b0(ui6, msg);
        z.f193157a.l(this, v16, ui6, msg, w(ui6, msg));
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View v16, nx4.c ui6, com.tencent.mm.storage.i8 msg) throws Throwable {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (msg.n2()) {
            com.tencent.mm.pluginsdk.model.app.t0.z(msg);
            nt0.g9.f(msg.getMsgId(), msg.V0());
            ui6.H(true);
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p talkerInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(talkerInfo, "talkerInfo");
        return new y(i8Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0317  */
    @Override // com.tencent.mm.ui.chatting.viewitems.j, com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 r34, nx4.c r35, com.tencent.mm.storage.i8 r36, java.lang.String r37) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1100
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.n.j(com.tencent.mm.ui.chatting.viewitems.g0, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }
}
