package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f102214d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f102215e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(m0 m0Var, int i16) {
        super(1);
        this.f102214d = m0Var;
        this.f102215e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sf2.j5 j5Var = (sf2.j5) obj;
        if (j5Var != null) {
            int i16 = this.f102215e;
            if (j5Var instanceof BaseFinderFeed) {
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                long id6 = baseFinderFeed.getFeedObject().getId();
                String objectNonceId = baseFinderFeed.getFeedObject().getObjectNonceId();
                m0 m0Var = this.f102214d;
                m0Var.x0(id6, objectNonceId, m0Var.f102293n, baseFinderFeed.getFeedObject().isOldVersion(), baseFinderFeed.getFeedObject().getUserName(), (32 & 32) != 0 ? -1 : i16, (32 & 64) != 0 ? z.f102620d : null);
            }
        }
        return oh5.f0.f319900a;
    }
}
