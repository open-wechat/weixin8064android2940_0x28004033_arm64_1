package eo0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class q extends vh5.d {

    /* renamed from: d */
    public Object f222422d;

    /* renamed from: e */
    public /* synthetic */ Object f222423e;

    /* renamed from: f */
    public final /* synthetic */ r f222424f;

    /* renamed from: g */
    public int f222425g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, Continuation continuation) {
        super(continuation);
        this.f222424f = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f222423e = obj;
        this.f222425g |= Integer.MIN_VALUE;
        return this.f222424f.a(null, this);
    }
}
