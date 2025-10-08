package s85;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class p extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f353938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f353939e;

    /* renamed from: f, reason: collision with root package name */
    public int f353940f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(p0 p0Var, Continuation continuation) {
        super(continuation);
        this.f353939e = p0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f353938d = obj;
        this.f353940f |= Integer.MIN_VALUE;
        return this.f353939e.w(null, this);
    }
}
