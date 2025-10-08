package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class sl extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f127773d;

    /* renamed from: e */
    public final /* synthetic */ cm f127774e;

    /* renamed from: f */
    public int f127775f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl(cm cmVar, Continuation continuation) {
        super(continuation);
        this.f127774e = cmVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f127773d = obj;
        this.f127775f |= Integer.MIN_VALUE;
        Object objB3 = cm.B3(this.f127774e, null, this);
        return objB3 == uh5.a.f373049d ? objB3 : Result.m310boximpl(objB3);
    }
}
