package com.tencent.mm.plugin.finder.feed.model;

import java.util.List;

/* loaded from: classes.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f102474d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f102475e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(List list, kotlin.jvm.internal.f0 f0Var) {
        super(1);
        this.f102474d = list;
        this.f102475e = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sf2.j5 it = (sf2.j5) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(this.f102474d.indexOf(it) > this.f102475e.f292775d);
    }
}
