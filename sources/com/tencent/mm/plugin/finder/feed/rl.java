package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class rl {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f103075a;

    public rl(MMActivity context, RefreshLoadMoreLayout rlLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
        this.f103075a = context;
    }

    public final void a(vr2 vr2Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNewsTopicHelper", "refreshHeader " + vr2Var, null);
        if (vr2Var != null) {
            vr2Var.getInteger(2);
            vr2Var.getInteger(5);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNewsTopicHelper", "setViewFollowed topicHeader null", null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNewsTopicHelper", "setFollowView topicHeader null", null);
        }
        if (vr2Var == null) {
            if (vr2Var != null) {
                vr2Var.getInteger(5);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNewsTopicHelper", "setViewFollowed topicHeader null", null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNewsTopicHelper", "setFollowView topicHeader null", null);
        }
    }
}
