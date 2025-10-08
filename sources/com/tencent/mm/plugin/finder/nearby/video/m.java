package com.tencent.mm.plugin.finder.nearby.video;

import oh5.f0;
import s65.q3;

/* loaded from: classes2.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyVideoFeedLoader f115273d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q3 f115274e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(NearbyVideoFeedLoader nearbyVideoFeedLoader, q3 q3Var) {
        super(0);
        this.f115273d = nearbyVideoFeedLoader;
        this.f115274e = q3Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f115273d.getDispatcher().g(this.f115274e);
        return f0.f319900a;
    }
}
