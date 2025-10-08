package hh1;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public Object f261602d;

    /* renamed from: e */
    public Object f261603e;

    /* renamed from: f */
    public /* synthetic */ Object f261604f;

    /* renamed from: g */
    public final /* synthetic */ d f261605g;

    /* renamed from: h */
    public int f261606h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, Continuation continuation) {
        super(continuation);
        this.f261605g = dVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f261604f = obj;
        this.f261606h |= Integer.MIN_VALUE;
        return this.f261605g.a(null, this);
    }
}
