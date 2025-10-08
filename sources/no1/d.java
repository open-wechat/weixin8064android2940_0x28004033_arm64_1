package no1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class d extends vh5.d {

    /* renamed from: d */
    public Object f312989d;

    /* renamed from: e */
    public /* synthetic */ Object f312990e;

    /* renamed from: f */
    public final /* synthetic */ g f312991f;

    /* renamed from: g */
    public int f312992g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, Continuation continuation) {
        super(continuation);
        this.f312991f = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f312990e = obj;
        this.f312992g |= Integer.MIN_VALUE;
        return this.f312991f.b(null, this);
    }
}
