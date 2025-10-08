package com.tencent.mm.plugin.finder.view;

import java.util.Map;
import wq4.al2;

/* loaded from: classes2.dex */
public final class fa implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderHomeTabFeedBackBubbleView f124188a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ al2 f124189b;

    public fa(FinderHomeTabFeedBackBubbleView finderHomeTabFeedBackBubbleView, al2 al2Var) {
        this.f124188a = finderHomeTabFeedBackBubbleView;
        this.f124189b = al2Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l lVar = new oh5.l("show_word", this.f124188a.f123356e);
        al2 al2Var = this.f124189b;
        return ph5.c1.j(lVar, new oh5.l("finder_tab_context_id", al2Var.getString(2)), new oh5.l("finder_context_id", al2Var.getString(1)), new oh5.l("comment_scene", Integer.valueOf(al2Var.getInteger(5))));
    }
}
