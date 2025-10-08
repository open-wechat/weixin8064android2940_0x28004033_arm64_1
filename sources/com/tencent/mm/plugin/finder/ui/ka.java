package com.tencent.mm.plugin.finder.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;

/* loaded from: classes2.dex */
public final class ka implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderMsgFeedDetailUI f121748d;

    /* renamed from: e */
    public final /* synthetic */ long f121749e;

    public ka(FinderMsgFeedDetailUI finderMsgFeedDetailUI, long j16) {
        this.f121748d = finderMsgFeedDetailUI;
        this.f121749e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        FinderMsgFeedDetailUI activity = this.f121748d;
        BaseFinderFeed baseFinderFeed = activity.B;
        if (baseFinderFeed != null) {
            long j16 = this.f121749e;
            kotlin.jvm.internal.o.g(activity, "activity");
            Object objA = d05.z.f207384a.a(activity).a(jz.class);
            kotlin.jvm.internal.o.f(objA, "get(...)");
            g42.d dVarR = pp2.k9.R((pp2.k9) objA, 0, 1, null);
            if (dVarR != null) {
                g42.a aVar = new g42.a(6, baseFinderFeed.getItemId());
                aVar.f236007g = new g42.c(0, false, false, 0, 0L, 0, 52, null);
                dVarR.a(aVar);
            }
            if (activity.f120981w || j42.w.i(baseFinderFeed) || !j42.r.f(baseFinderFeed.getContact())) {
                z16 = false;
            } else {
                a20.f118939a.t1(2);
                z16 = true;
            }
            int i16 = activity.A ? 10002 : 0;
            com.tencent.mm.plugin.finder.feed.a9 a9Var = activity.f120978t;
            if (a9Var == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            com.tencent.mm.plugin.finder.view.s4 s4VarF = a9Var.f();
            if (s4VarF != null) {
                com.tencent.mm.plugin.finder.feed.a9 a9Var2 = activity.f120978t;
                if (a9Var2 == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                androidx.recyclerview.widget.h3 h3VarP0 = a9Var2.getRecyclerView().p0(0, false);
                c75.s0 s0Var = h3VarP0 instanceof c75.s0 ? (c75.s0) h3VarP0 : null;
                if (s0Var != null) {
                    AppCompatActivity context = activity.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    ((com.tencent.mm.plugin.finder.viewmodel.component.f4) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.f4.class)).C3(null, baseFinderFeed, s0Var, s4VarF);
                }
                com.tencent.mm.plugin.finder.view.s4.c(s4VarF, baseFinderFeed.getFeedObject(), false, j16, true, false, null, z16, i16, null, false, 0L, 0, ((Number) ((oh5.n) activity.D).getValue()).intValue(), null, 0, 28466, null);
            }
        }
    }
}
