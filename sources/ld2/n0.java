package ld2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class n0 extends vh5.d {

    /* renamed from: d */
    public Object f297713d;

    /* renamed from: e */
    public Object f297714e;

    /* renamed from: f */
    public Object f297715f;

    /* renamed from: g */
    public int f297716g;

    /* renamed from: h */
    public /* synthetic */ Object f297717h;

    /* renamed from: i */
    public final /* synthetic */ v0 f297718i;

    /* renamed from: m */
    public int f297719m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(v0 v0Var, Continuation continuation) {
        super(continuation);
        this.f297718i = v0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f297717h = obj;
        this.f297719m |= Integer.MIN_VALUE;
        return this.f297718i.O3(0, this);
    }
}
