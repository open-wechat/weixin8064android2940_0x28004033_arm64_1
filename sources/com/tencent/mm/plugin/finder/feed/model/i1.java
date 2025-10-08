package com.tencent.mm.plugin.finder.feed.model;

import wq4.rv1;

/* loaded from: classes2.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f102074d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(int i16) {
        super(1);
        this.f102074d = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(((rv1) obj).getInteger(14) == this.f102074d);
    }
}
