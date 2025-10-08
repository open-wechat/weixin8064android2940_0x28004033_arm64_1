package com.tencent.wechat.aff.emoticon;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes7.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f202728d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Continuation continuation) {
        super(1);
        this.f202728d = continuation;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o result = (o) obj;
        kotlin.jvm.internal.o.g(result, "result");
        this.f202728d.resumeWith(Result.m311constructorimpl(result));
        return f0.f319900a;
    }
}
