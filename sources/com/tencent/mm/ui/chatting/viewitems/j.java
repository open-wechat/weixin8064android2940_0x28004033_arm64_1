package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedHashMap;
import java.util.Map;
import wq4.s12;

/* loaded from: classes9.dex */
public abstract class j extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: t, reason: collision with root package name */
    public kotlinx.coroutines.q2 f191533t;

    /* renamed from: u, reason: collision with root package name */
    public long f191534u;

    /* renamed from: x, reason: collision with root package name */
    public nx4.c f191537x;

    /* renamed from: y, reason: collision with root package name */
    public View f191538y;

    /* renamed from: z, reason: collision with root package name */
    public long f191539z;

    /* renamed from: s, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f191532s = kotlinx.coroutines.y0.b();

    /* renamed from: v, reason: collision with root package name */
    public final int f191535v = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36506cn);

    /* renamed from: w, reason: collision with root package name */
    public final int f191536w = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36490c9) * (-1);
    public final ym.l A = new g(this);

    public static final void c0(j jVar, ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder) {
        ImageView finderTailTag = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderTailTag();
        if (finderTailTag != null) {
            finderTailTag.setVisibility(8);
        }
        TextView finderNickname = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getFinderNickname();
        ViewGroup.LayoutParams layoutParams = finderNickname != null ? finderNickname.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginEnd(jVar.f191535v);
        }
        View iconGroupContainer = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getIconGroupContainer();
        ViewGroup.LayoutParams layoutParams2 = iconGroupContainer != null ? iconGroupContainer.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 == null) {
            return;
        }
        marginLayoutParams2.setMarginStart(jVar.f191536w);
    }

    public final Map Z(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, s12 s12Var) {
        Map mapJ = ph5.c1.j(new oh5.l("card_id", Long.valueOf(i8Var.P0())), new oh5.l("card_type", "4"), new oh5.l("live_status", s12Var.getInteger(13) != 1 ? "0" : "1"), new oh5.l("liveid", s12Var.getString(0)), new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, cVar.B() ? "2" : "1"), new oh5.l("chatroomid", cVar.v()), new oh5.l("share_username", zu4.o.c(i8Var)), new oh5.l("chatroomuv", cVar.B() ? Integer.valueOf(((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(cVar.v())) : null));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapJ.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public final void a0(View view, nx4.c ui6, com.tencent.mm.storage.i8 msg, s12 finderObject) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        Map mapZ = Z(ui6, msg, finderObject);
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(view, "chatting_item_appmsg_new_finder_live_feed_container_view");
        aVar.Xd(view, mapZ);
        aVar.xd(view, 40, 12, false);
    }

    public final void b0(nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        pp2.c cVar = (pp2.c) rn0.q.u(msg.X1()).x(pp2.c.class);
        if (cVar != null) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("chatting_item_appmsg_new_finder_live_feed_container_view", "view_clk", Z(ui6, msg, cVar.f329411b), 12, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x025c  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 r23, nx4.c r24, com.tencent.mm.storage.i8 r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 767
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.j.j(com.tencent.mm.ui.chatting.viewitems.g0, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }
}
