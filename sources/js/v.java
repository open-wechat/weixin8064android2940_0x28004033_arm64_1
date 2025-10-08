package js;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class v extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f283377d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f283378e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f283379f;

    /* renamed from: g, reason: collision with root package name */
    public int f283380g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f283379f = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283378e = obj;
        this.f283380g |= Integer.MIN_VALUE;
        return this.f283379f.c(this);
    }
}
