package eo0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class n extends vh5.d {

    /* renamed from: d */
    public Object f222406d;

    /* renamed from: e */
    public Object f222407e;

    /* renamed from: f */
    public /* synthetic */ Object f222408f;

    /* renamed from: g */
    public final /* synthetic */ r f222409g;

    /* renamed from: h */
    public int f222410h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(r rVar, Continuation continuation) {
        super(continuation);
        this.f222409g = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f222408f = obj;
        this.f222410h |= Integer.MIN_VALUE;
        return this.f222409g.b(null, null, this);
    }
}
