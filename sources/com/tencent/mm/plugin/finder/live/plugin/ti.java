package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.Result;

/* loaded from: classes.dex */
public final class ti extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qp2.f f108422d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f108423e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti(qp2.f fVar, kotlinx.coroutines.q qVar) {
        super(2);
        this.f108422d = fVar;
        this.f108423e = qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        this.f108422d.b();
        ((kotlinx.coroutines.r) this.f108423e).resumeWith(Result.m311constructorimpl(Boolean.valueOf(zBooleanValue)));
        return oh5.f0.f319900a;
    }
}
