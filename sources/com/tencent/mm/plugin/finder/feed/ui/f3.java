package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class f3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFollowTimelineUI f104248d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(FinderFollowTimelineUI finderFollowTimelineUI) {
        super(2);
        this.f104248d = finderFollowTimelineUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        IResponse it = (IResponse) obj2;
        kotlin.jvm.internal.o.g(it, "it");
        ah0.v.V(new e3(it, this.f104248d));
        return oh5.f0.f319900a;
    }
}
