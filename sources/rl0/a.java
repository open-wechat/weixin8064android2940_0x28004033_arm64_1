package rl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public Object f346821d;

    /* renamed from: e */
    public long f346822e;

    /* renamed from: f */
    public /* synthetic */ Object f346823f;

    /* renamed from: g */
    public final /* synthetic */ c f346824g;

    /* renamed from: h */
    public int f346825h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, Continuation continuation) {
        super(continuation);
        this.f346824g = cVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f346823f = obj;
        this.f346825h |= Integer.MIN_VALUE;
        return this.f346824g.a(null, this);
    }
}
