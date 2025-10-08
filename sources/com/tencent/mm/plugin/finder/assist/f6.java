package com.tencent.mm.plugin.finder.assist;

import java.util.LinkedList;

/* loaded from: classes.dex */
public final class f6 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinkedList f96678a;

    public f6(LinkedList linkedList) {
        this.f96678a = linkedList;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66521b;
        LinkedList linkedList = this.f96678a;
        if (i16 == 0 && fVar.f66520a == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "liveShareStatsReport successfully! size=" + linkedList.size(), null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderShareManager", "liveShareStatsReport fail to report! size=" + linkedList.size(), null);
        }
        return oh5.f0.f319900a;
    }
}
