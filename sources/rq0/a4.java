package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a4 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f347764d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f347765e;

    /* renamed from: f, reason: collision with root package name */
    public int f347766f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(c5 c5Var, Continuation continuation) {
        super(continuation);
        this.f347765e = c5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f347764d = obj;
        this.f347766f |= Integer.MIN_VALUE;
        return this.f347765e.B4(this);
    }
}
