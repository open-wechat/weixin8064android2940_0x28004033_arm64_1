package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f9 extends vh5.d {

    /* renamed from: d */
    public Object f430621d;

    /* renamed from: e */
    public Object f430622e;

    /* renamed from: f */
    public Object f430623f;

    /* renamed from: g */
    public Object f430624g;

    /* renamed from: h */
    public /* synthetic */ Object f430625h;

    /* renamed from: i */
    public final /* synthetic */ l9 f430626i;

    /* renamed from: m */
    public int f430627m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9(l9 l9Var, Continuation continuation) {
        super(continuation);
        this.f430626i = l9Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f430625h = obj;
        this.f430627m |= Integer.MIN_VALUE;
        return l9.O3(this.f430626i, this);
    }
}
