package com.tencent.mm.plugin.finder.live.widget;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f112463a;

    public m0(Continuation continuation) {
        this.f112463a = continuation;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        Continuation continuation = this.f112463a;
        if (i16 == 0 && fVar.f66521b == 0) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        }
        return oh5.f0.f319900a;
    }
}
