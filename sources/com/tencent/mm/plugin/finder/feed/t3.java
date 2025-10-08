package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class t3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f103200d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f103201e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(b7 b7Var, sf2.y0 y0Var) {
        super(0);
        this.f103200d = b7Var;
        this.f103201e = y0Var;
    }

    @Override // di5.a
    public Object invoke() {
        b7 b7Var = this.f103200d;
        sf2.y0 y0Var = this.f103201e;
        b7.k(b7Var, y0Var, false);
        FinderItem finderItem = b7Var.f100478i;
        if (finderItem == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        if (!finderItem.isSelfFeed()) {
            b7Var.V(y0Var, true);
        }
        return oh5.f0.f319900a;
    }
}
