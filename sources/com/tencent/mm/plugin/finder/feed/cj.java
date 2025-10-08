package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.ui.MMActivity;
import wq4.al2;
import wq4.ku0;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class cj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ sf2.r1 f100616d;

    /* renamed from: e */
    public final /* synthetic */ dj f100617e;

    /* renamed from: f */
    public final /* synthetic */ FeedData f100618f;

    /* renamed from: g */
    public final /* synthetic */ c75.s0 f100619g;

    /* renamed from: h */
    public final /* synthetic */ di5.a f100620h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(sf2.r1 r1Var, dj djVar, FeedData feedData, c75.s0 s0Var, di5.a aVar) {
        super(0);
        this.f100616d = r1Var;
        this.f100617e = djVar;
        this.f100618f = feedData;
        this.f100619g = s0Var;
        this.f100620h = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        String string2;
        ku0 ku0Var;
        zd2 object_extend = this.f100616d.getFeedObject().getFinderObject().getObject_extend();
        int integer = (object_extend == null || (ku0Var = (ku0) object_extend.getCustom(38)) == null) ? 0 : ku0Var.getInteger(0);
        dj djVar = this.f100617e;
        int i16 = djVar.f100708a.getResources().getConfiguration().orientation == 2 ? 2 : 1;
        MMActivity context = djVar.f100708a;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        long itemId = ((sf2.j5) this.f100619g.f20435i).getItemId();
        FeedData feedData = this.f100618f;
        kotlin.jvm.internal.o.g(feedData, "feedData");
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[8];
        if (al2VarJ3 == null || (string = al2VarJ3.getString(2)) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("finder_tab_context_id", string);
        if (al2VarJ3 == null || (string2 = al2VarJ3.getString(1)) == null) {
            string2 = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", string2);
        lVarArr[2] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : "");
        lVarArr[3] = new oh5.l("feedid", ah0.v.t(feedData.getId()));
        lVarArr[4] = new oh5.l("screen_type", Integer.valueOf(i16));
        lVarArr[5] = new oh5.l("last_completed_feedid", ah0.v.t(itemId));
        lVarArr[6] = new oh5.l("continue_play_type", Integer.valueOf(integer));
        String sessionBuffer = feedData.getSessionBuffer();
        lVarArr[7] = new oh5.l("session_buffer", sessionBuffer != null ? sessionBuffer : "");
        ((kq1.a) vVar).Qb("autoplay_next_feed", null, ph5.c1.j(lVarArr), 1, true);
        this.f100620h.invoke();
        return oh5.f0.f319900a;
    }
}
