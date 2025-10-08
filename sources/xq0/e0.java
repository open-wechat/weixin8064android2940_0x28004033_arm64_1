package xq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e0 extends vh5.d {

    /* renamed from: d */
    public Object f426308d;

    /* renamed from: e */
    public Object f426309e;

    /* renamed from: f */
    public Object f426310f;

    /* renamed from: g */
    public Object f426311g;

    /* renamed from: h */
    public Object f426312h;

    /* renamed from: i */
    public /* synthetic */ Object f426313i;

    /* renamed from: m */
    public final /* synthetic */ e1 f426314m;

    /* renamed from: n */
    public int f426315n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(e1 e1Var, Continuation continuation) {
        super(continuation);
        this.f426314m = e1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f426313i = obj;
        this.f426315n |= Integer.MIN_VALUE;
        return e1.a(this.f426314m, null, null, null, null, this);
    }
}
