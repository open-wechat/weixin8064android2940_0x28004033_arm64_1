package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class d60 extends h42.d {

    /* renamed from: g */
    public final /* synthetic */ g60 f126068g;

    public d60(g60 g60Var) {
        this.f126068g = g60Var;
    }

    @Override // h42.d
    public boolean l0() {
        return false;
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return event instanceof h42.s;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        int iY;
        kotlin.jvm.internal.o.g(ev5, "ev");
        if (ev5 instanceof h42.s) {
            g60 g60Var = this.f126068g;
            RecyclerView.LayoutManager layoutManager = g60Var.B3().getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (iY = ((LinearLayoutManager) layoutManager).y()) > g60Var.f126429f) {
                androidx.recyclerview.widget.h3 h3VarO0 = g60Var.B3().o0(iY);
                if (h3VarO0 instanceof c75.s0) {
                    Object obj = ((c75.s0) h3VarO0).f20435i;
                    if (obj instanceof BaseFinderFeed) {
                        long id6 = ((BaseFinderFeed) obj).getFeedObject().getId();
                        h42.s sVar = (h42.s) ev5;
                        if (sVar.f258972k != id6) {
                            g60.f126426g.put(Integer.valueOf(g60Var.C3()), Long.valueOf(id6));
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.StreamPartialExposeUIC", "[onScrollStateChanged] tabType=" + g60Var.C3() + " lastId=" + id6 + ' ' + sVar.f258972k + " position=" + iY, null);
                            g60Var.f126429f = iY;
                        }
                    }
                }
            }
            HashMap map = g60.f126426g;
            Long l16 = (Long) map.get(Integer.valueOf(g60Var.C3()));
            long j16 = ((h42.s) ev5).f258972k;
            if (l16 != null && l16.longValue() == j16) {
                map.put(Integer.valueOf(g60Var.C3()), 0L);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.StreamPartialExposeUIC", "[onScrollStateChanged] tabType=" + g60Var.C3() + " reset", null);
            }
        }
    }
}
