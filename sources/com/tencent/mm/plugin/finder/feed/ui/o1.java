package com.tencent.mm.plugin.finder.feed.ui;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class o1 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ FinderAtTimelineUI f104579a;

    public o1(FinderAtTimelineUI finderAtTimelineUI) {
        this.f104579a = finderAtTimelineUI;
    }

    @Override // tq1.a
    public final Map b(String str) {
        ConcurrentHashMap concurrentHashMap = FinderAtTimelineUI.H;
        return this.f104579a.d7() ? ph5.b1.d(new oh5.l("is_author", 0)) : ph5.b1.d(new oh5.l("is_author", 1));
    }
}
