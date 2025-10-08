package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class gk implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dj f100953a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zk f100954b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FinderFeedShareRelativeListLoader f100955c;

    public gk(dj djVar, zk zkVar, FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader) {
        this.f100953a = djVar;
        this.f100954b = zkVar;
        this.f100955c = finderFeedShareRelativeListLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        dj djVar = this.f100953a;
        WxRecyclerView wxRecyclerView = djVar.f100711d;
        RecyclerView.LayoutManager layoutManager = wxRecyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        zk zkVar = this.f100954b;
        zkVar.j(false);
        zk.a(zkVar, false);
        wxRecyclerView.post(new fk(this.f100955c, (LinearLayoutManager) layoutManager, zkVar, djVar));
        djVar.d();
    }
}
