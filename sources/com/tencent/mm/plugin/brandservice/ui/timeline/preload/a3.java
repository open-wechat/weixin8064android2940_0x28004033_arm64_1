package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f88824d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(Continuation continuation) {
        super(1);
        this.f88824d = continuation;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f88824d.resumeWith(Result.m311constructorimpl(Boolean.valueOf(((Boolean) obj).booleanValue())));
        return oh5.f0.f319900a;
    }
}
