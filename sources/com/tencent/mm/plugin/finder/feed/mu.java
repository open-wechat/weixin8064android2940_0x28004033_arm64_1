package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.FinderFeedRelTimelineLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.Objects;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class mu extends s65.o3 {

    /* renamed from: a */
    public final /* synthetic */ ou f102658a;

    public mu(ou ouVar) {
        this.f102658a = ouVar;
    }

    @Override // s65.o3
    public void b(int i16) {
        ju juVar = (ju) this.f102658a.f102812e;
        vr2 vr2Var = juVar.f101279p;
        if (vr2Var == null) {
            BaseFeedLoader.requestLoadMore$default(juVar.f101280q, false, 1, null);
            return;
        }
        Objects.toString(vr2Var);
        FinderFeedRelTimelineLoader finderFeedRelTimelineLoader = juVar.f101271e;
        vr2 vr2Var2 = juVar.f101279p;
        finderFeedRelTimelineLoader.f101552g = vr2Var2 != null ? vr2Var2.getString(0) : null;
        finderFeedRelTimelineLoader.f101553h = 1;
        BaseFeedLoader.requestLoadMore$default(finderFeedRelTimelineLoader, false, 1, null);
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        ju juVar = (ju) this.f102658a.f102812e;
        vr2 vr2Var = juVar.f101279p;
        if (vr2Var == null) {
            juVar.f101280q.requestRefresh();
            return;
        }
        Objects.toString(vr2Var);
        FinderFeedRelTimelineLoader finderFeedRelTimelineLoader = juVar.f101271e;
        vr2 vr2Var2 = juVar.f101279p;
        finderFeedRelTimelineLoader.f101552g = vr2Var2 != null ? vr2Var2.getString(0) : null;
        finderFeedRelTimelineLoader.f101553h = 1;
        finderFeedRelTimelineLoader.requestRefresh();
    }

    @Override // s65.o3
    public void e(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        ju juVar = (ju) this.f102658a.f102812e;
        juVar.getClass();
        if (reason.f352595h <= 0) {
            ((ou) juVar.c()).f().W(a20.f118939a.v0(), eu.f100817d);
        }
    }
}
