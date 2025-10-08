package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import java.util.LinkedHashMap;

/* loaded from: classes7.dex */
public final class c6 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f190703a;

    /* renamed from: b, reason: collision with root package name */
    public nx4.c f190704b;

    /* renamed from: c, reason: collision with root package name */
    public long f190705c;

    public c6(boolean z16) {
        this.f190703a = z16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.tencent.mm.ui.chatting.viewitems.z5 r32, nx4.c r33, com.tencent.mm.storage.i8 r34, java.lang.String r35, com.tencent.mm.ui.chatting.viewitems.a0 r36) {
        /*
            Method dump skipped, instructions count: 1195
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.c6.a(com.tencent.mm.ui.chatting.viewitems.z5, nx4.c, com.tencent.mm.storage.i8, java.lang.String, com.tencent.mm.ui.chatting.viewitems.a0):void");
    }

    public final View b(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        boolean z16 = this.f190703a;
        View ziVar = z16 ? new zi(layoutInflater, R.layout.dzw) : new zi(layoutInflater, R.layout.dzi);
        z5 z5Var = new z5();
        z5Var.a(ziVar, z16);
        ziVar.setTag(z5Var);
        return ziVar;
    }

    public final boolean c(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        if (menuItem != null && menuItem.getItemId() == 136) {
            qn4.c cVar2 = new qn4.c();
            String strJ = msg.j();
            kotlin.jvm.internal.o.f(strJ, "getContent(...)");
            cVar2.fromXml(strJ);
            bn4.b bVarM = cVar2.m();
            cn4.a aVar = bVarM != null ? (cn4.a) bVarM.getCustom(bVarM.f17155e + 64) : null;
            if (aVar == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemAppMsgEcsGiftChatroom", "on menu quote click, ecsGiftAppMsgInfo is null", null);
                return false;
            }
            if (aVar.u().isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemAppMsgEcsGiftChatroom", "on menu quote click, gift list empty", null);
                return false;
            }
            Object obj = aVar.u().get(0);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("ecs_gift_quote_msg", "view_clk", ph5.b1.d(new oh5.l("order_id", ((cn4.b) obj).o())), 12, false);
        }
        return false;
    }

    public final boolean d(a0 chattingItem, tw4.g4 menu, View v16, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        kotlin.jvm.internal.o.g(chattingItem, "chattingItem");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        Object tag = v16.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag");
        int iC = ((gt) tag).c();
        if (i8Var == null) {
            return false;
        }
        nx4.c cVar = this.f190704b;
        kotlin.jvm.internal.o.d(cVar);
        menu.c(iC, 100, 0, cVar.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        return false;
    }

    public final boolean e(View v16, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgEcsGiftChatroom", "onItemClick, currentTime:" + jCurrentTimeMillis + ", lastClickTime:" + this.f190705c, null);
        if (jCurrentTimeMillis - this.f190705c < 500) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgEcsGiftChatroom", "onItemClick, click frequency limit", null);
            return true;
        }
        this.f190705c = jCurrentTimeMillis;
        ox.r1 r1Var = (ox.r1) bv4.n0.c(ox.r1.class);
        Activity activityG = ui6.g();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("pageOpenScene", "chatroom_msg");
        ((ux.o0) r1Var).Ta(activityG, msg, linkedHashMap);
        ((ux.s0) ((ox.s1) bv4.n0.c(ox.s1.class))).getClass();
        ((nx.x0) ((ox.h2) bv4.n0.c(ox.h2.class))).aa("EcsReportGiftMsg", 2, "");
        return true;
    }
}
