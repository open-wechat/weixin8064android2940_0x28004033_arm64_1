package gf3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class n extends vh5.d {

    /* renamed from: d */
    public Object f238041d;

    /* renamed from: e */
    public Object f238042e;

    /* renamed from: f */
    public /* synthetic */ Object f238043f;

    /* renamed from: g */
    public final /* synthetic */ q f238044g;

    /* renamed from: h */
    public int f238045h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, Continuation continuation) {
        super(continuation);
        this.f238044g = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f238043f = obj;
        this.f238045h |= Integer.MIN_VALUE;
        return this.f238044g.d(this);
    }
}
