package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class mk extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f101514d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk(zk zkVar) {
        super(1);
        this.f101514d = zkVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Number) obj).intValue();
        Object obj2 = this.f101514d.f().f20435i;
        if (obj2 instanceof BaseFinderFeed) {
            return (BaseFinderFeed) obj2;
        }
        return null;
    }
}
