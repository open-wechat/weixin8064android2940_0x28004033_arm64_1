package no0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public Object f312937d;

    /* renamed from: e */
    public /* synthetic */ Object f312938e;

    /* renamed from: f */
    public final /* synthetic */ c f312939f;

    /* renamed from: g */
    public int f312940g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Continuation continuation) {
        super(continuation);
        this.f312939f = cVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f312938e = obj;
        this.f312940g |= Integer.MIN_VALUE;
        return this.f312939f.q(false, this);
    }
}
