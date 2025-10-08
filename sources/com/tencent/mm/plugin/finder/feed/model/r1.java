package com.tencent.mm.plugin.finder.feed.model;

import java.util.List;

/* loaded from: classes.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f102429d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f102430e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(List list, kotlin.jvm.internal.f0 f0Var) {
        super(1);
        this.f102429d = list;
        this.f102430e = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sf2.j5 it = (sf2.j5) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(this.f102429d.indexOf(it) > this.f102430e.f292775d);
    }
}
