package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import wq4.rj2;

/* loaded from: classes2.dex */
public final class d6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f100679d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f100680e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f100681f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100682g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(b7 b7Var, sf2.y0 y0Var, long j16, BaseFinderFeed baseFinderFeed) {
        super(1);
        this.f100679d = b7Var;
        this.f100680e = y0Var;
        this.f100681f = j16;
        this.f100682g = baseFinderFeed;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        rj2 resp = (rj2) obj;
        kotlin.jvm.internal.o.g(resp, "resp");
        ah0.v.V(new c6(this.f100679d, this.f100680e, this.f100681f, resp, this.f100682g));
        return oh5.f0.f319900a;
    }
}
