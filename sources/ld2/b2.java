package ld2;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class b2 extends vh5.d {

    /* renamed from: d */
    public Object f297569d;

    /* renamed from: e */
    public /* synthetic */ Object f297570e;

    /* renamed from: f */
    public final /* synthetic */ c2 f297571f;

    /* renamed from: g */
    public int f297572g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(c2 c2Var, Continuation continuation) {
        super(continuation);
        this.f297571f = c2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f297570e = obj;
        this.f297572g |= Integer.MIN_VALUE;
        return this.f297571f.d(null, this);
    }
}
