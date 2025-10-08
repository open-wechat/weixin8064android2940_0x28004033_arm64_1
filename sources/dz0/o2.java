package dz0;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class o2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f217304d;

    /* renamed from: e, reason: collision with root package name */
    public Object f217305e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f217306f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w6 f217307g;

    /* renamed from: h, reason: collision with root package name */
    public int f217308h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(w6 w6Var, Continuation continuation) {
        super(continuation);
        this.f217307g = w6Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f217306f = obj;
        this.f217308h |= Integer.MIN_VALUE;
        return this.f217307g.ya(null, 0L, 0, this);
    }
}
