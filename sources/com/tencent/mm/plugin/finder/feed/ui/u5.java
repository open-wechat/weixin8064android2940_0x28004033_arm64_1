package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.shadow.core.common.HostConstants;

/* loaded from: classes2.dex */
public final class u5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderHorizontalVideoHalfFeedUI f104774d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.xb f104775e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(FinderHorizontalVideoHalfFeedUI finderHorizontalVideoHalfFeedUI, com.tencent.mm.plugin.finder.feed.xb xbVar) {
        super(1);
        this.f104774d = finderHorizontalVideoHalfFeedUI;
        this.f104775e = xbVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderObject it = (FinderObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = FinderHorizontalVideoHalfFeedUI.f103483y;
        FinderHorizontalVideoHalfFeedUI finderHorizontalVideoHalfFeedUI = this.f104774d;
        finderHorizontalVideoHalfFeedUI.c7(false);
        FinderHorizontalVideoHalfFeedUI.b7(finderHorizontalVideoHalfFeedUI, false);
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = finderHorizontalVideoHalfFeedUI.f103486w;
        if (finderFeedShareRelativeListLoader == null) {
            kotlin.jvm.internal.o.o(HostConstants.LOADER_APPID);
            throw null;
        }
        FinderContact contact = it.getContact();
        String username = contact != null ? contact.getUsername() : null;
        if (username == null) {
            username = "";
        }
        finderFeedShareRelativeListLoader.K = username;
        com.tencent.mm.plugin.finder.feed.xb xbVar = this.f104775e;
        com.tencent.mm.plugin.finder.feed.r0 r0Var = xbVar.f101373g;
        RecyclerView recyclerView = r0Var != null ? r0Var.getRecyclerView() : null;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        com.tencent.mm.plugin.finder.feed.model.m0 m0VarR0 = xbVar.r0();
        long id6 = it.getId();
        String objectNonceId = it.getObjectNonceId();
        int i17 = xbVar.f101371e;
        boolean z16 = it.getSecondaryShowFlag() != 1;
        String username2 = it.getUsername();
        m0VarR0.x0(id6, objectNonceId, i17, z16, username2 == null ? "" : username2, (32 & 32) != 0 ? -1 : 0, (32 & 64) != 0 ? com.tencent.mm.plugin.finder.feed.model.z.f102620d : null);
        com.tencent.mm.plugin.finder.feed.yb ybVar = finderHorizontalVideoHalfFeedUI.f103485v;
        if (ybVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView recyclerView2 = ybVar.getRecyclerView();
        RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
        FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
        if (finderLinearLayoutManager != null) {
            recyclerView2.post(new q5(finderHorizontalVideoHalfFeedUI, finderLinearLayoutManager, recyclerView2));
        }
        return oh5.f0.f319900a;
    }
}
