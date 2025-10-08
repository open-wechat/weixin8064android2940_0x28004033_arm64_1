package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.ff1;

/* loaded from: classes.dex */
public final class te0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f108414a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ef0 f108415b;

    public te0(Continuation continuation, ef0 ef0Var) {
        this.f108414a = continuation;
        this.f108415b = ef0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        Continuation continuation = this.f108414a;
        if (i16 != 0 || fVar.f66521b != 0) {
            ah0.v.V(new se0(fVar, this.f108415b));
            Result.Companion companion = Result.INSTANCE;
            Boolean bool = Boolean.FALSE;
            continuation.resumeWith(Result.m311constructorimpl(new oh5.l(bool, bool)));
        } else if (((ff1) fVar.f66523d).getBoolean(1)) {
            Result.Companion companion2 = Result.INSTANCE;
            Boolean bool2 = Boolean.TRUE;
            continuation.resumeWith(Result.m311constructorimpl(new oh5.l(bool2, bool2)));
        } else {
            Result.Companion companion3 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.TRUE, Boolean.FALSE)));
        }
        return oh5.f0.f319900a;
    }
}
