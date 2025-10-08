package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.Map;

/* loaded from: classes2.dex */
public final class n5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f102693d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f102694e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(b7 b7Var, long j16) {
        super(0);
        this.f102693d = b7Var;
        this.f102694e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        b7 b7Var = this.f102693d;
        Map map = b7Var.f100499w1;
        FinderItem finderItem = b7Var.f100478i;
        if (finderItem == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        map.put(new cl2.l(finderItem.getId(), b7Var.A), Long.valueOf(System.currentTimeMillis()));
        ((fn2.c) ((oh5.n) b7Var.W).getValue()).f231982b = System.currentTimeMillis() - this.f102694e;
        return oh5.f0.f319900a;
    }
}
