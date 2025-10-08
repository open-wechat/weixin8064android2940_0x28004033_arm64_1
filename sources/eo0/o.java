package eo0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class o extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f222411d;

    /* renamed from: e */
    public final /* synthetic */ r f222412e;

    /* renamed from: f */
    public int f222413f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar, Continuation continuation) {
        super(continuation);
        this.f222412e = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f222411d = obj;
        this.f222413f |= Integer.MIN_VALUE;
        return this.f222412e.d(null, this);
    }
}
