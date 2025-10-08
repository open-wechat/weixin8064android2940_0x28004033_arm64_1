package com.tencent.mm.feature.appbrand.support;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f61993d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Continuation continuation) {
        super(1);
        this.f61993d = continuation;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f61993d.resumeWith(Result.m311constructorimpl((IPCBoolean) obj));
        return oh5.f0.f319900a;
    }
}
