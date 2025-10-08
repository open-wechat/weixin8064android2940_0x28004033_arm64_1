package jp4;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public Object f281833d;

    /* renamed from: e */
    public Object f281834e;

    /* renamed from: f */
    public Object f281835f;

    /* renamed from: g */
    public /* synthetic */ Object f281836g;

    /* renamed from: h */
    public final /* synthetic */ c f281837h;

    /* renamed from: i */
    public int f281838i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Continuation continuation) {
        super(continuation);
        this.f281837h = cVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f281836g = obj;
        this.f281838i |= Integer.MIN_VALUE;
        return this.f281837h.i(null, null, this);
    }
}
