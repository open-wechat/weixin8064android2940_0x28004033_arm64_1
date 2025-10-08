package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import wq4.al2;

/* loaded from: classes2.dex */
public final class aj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FeedData f100402d;

    /* renamed from: e */
    public final /* synthetic */ dj f100403e;

    /* renamed from: f */
    public final /* synthetic */ boolean f100404f;

    /* renamed from: g */
    public final /* synthetic */ c75.s0 f100405g;

    /* renamed from: h */
    public final /* synthetic */ int f100406h;

    /* renamed from: i */
    public final /* synthetic */ di5.a f100407i;

    public aj(FeedData feedData, dj djVar, boolean z16, c75.s0 s0Var, int i16, di5.a aVar) {
        this.f100402d = feedData;
        this.f100403e = djVar;
        this.f100404f = z16;
        this.f100405g = s0Var;
        this.f100406h = i16;
        this.f100407i = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        String string2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderLongVideoRelViewCallback$updateEndHintLayout$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MMActivity context = this.f100403e.f100708a;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        int i16 = this.f100404f ? 1 : 2;
        long itemId = ((sf2.j5) this.f100405g.f20435i).getItemId();
        FeedData feedData = this.f100402d;
        kotlin.jvm.internal.o.g(feedData, "feedData");
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[9];
        lVarArr[0] = new oh5.l("view_id", "card_continue_play_button");
        if (al2VarJ3 == null || (string = al2VarJ3.getString(2)) == null) {
            string = "";
        }
        lVarArr[1] = new oh5.l("finder_tab_context_id", string);
        if (al2VarJ3 == null || (string2 = al2VarJ3.getString(1)) == null) {
            string2 = "";
        }
        lVarArr[2] = new oh5.l("finder_context_id", string2);
        lVarArr[3] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : "");
        lVarArr[4] = new oh5.l("feedid", ah0.v.t(feedData.getId()));
        lVarArr[5] = new oh5.l("screen_type", Integer.valueOf(i16));
        lVarArr[6] = new oh5.l("last_completed_feedid", ah0.v.t(itemId));
        lVarArr[7] = new oh5.l("continue_play_type", Integer.valueOf(this.f100406h));
        String sessionBuffer = feedData.getSessionBuffer();
        lVarArr[8] = new oh5.l("session_buffer", sessionBuffer != null ? sessionBuffer : "");
        ((kq1.a) vVar).Qb("view_clk", null, ph5.c1.j(lVarArr), 1, true);
        this.f100407i.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderLongVideoRelViewCallback$updateEndHintLayout$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
