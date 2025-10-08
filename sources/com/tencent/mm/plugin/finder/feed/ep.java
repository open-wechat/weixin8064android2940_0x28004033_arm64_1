package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class ep extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gp f100810d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep(gp gpVar) {
        super(0);
        this.f100810d = gpVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f100810d.n().requestRefresh();
        return oh5.f0.f319900a;
    }
}
