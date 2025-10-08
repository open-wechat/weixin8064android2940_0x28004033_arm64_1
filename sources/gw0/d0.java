package gw0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class d0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f256475d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f256476e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f256477f;

    /* renamed from: g, reason: collision with root package name */
    public int f256478g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f0 f0Var, Continuation continuation) {
        super(continuation);
        this.f256477f = f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f256476e = obj;
        this.f256478g |= Integer.MIN_VALUE;
        return this.f256477f.g(this);
    }
}
