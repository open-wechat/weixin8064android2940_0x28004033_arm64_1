package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.autogen.events.FinderTimelineRefreshEvent;

/* loaded from: classes2.dex */
public final class su extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTimelineRefreshEvent f103176d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yx f103177e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su(FinderTimelineRefreshEvent finderTimelineRefreshEvent, yx yxVar) {
        super(0);
        this.f103176d = finderTimelineRefreshEvent;
        this.f103177e = yxVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f103176d.f51679g.f213585a;
        yx yxVar = this.f103177e;
        if (i16 == yxVar.f105321p) {
            com.tencent.mm.sdk.platformtools.m2.j(yxVar.T, "autoRefreshEventListener: trigger refresh tabType = " + yxVar.f105321p, null);
            or orVar = yxVar.f105318m;
            if (orVar != null) {
                or.i(orVar, 150L, false, false, null, 12, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
