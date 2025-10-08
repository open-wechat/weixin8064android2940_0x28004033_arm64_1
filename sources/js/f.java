package js;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f283301d;

    /* renamed from: e, reason: collision with root package name */
    public Object f283302e;

    /* renamed from: f, reason: collision with root package name */
    public Object f283303f;

    /* renamed from: g, reason: collision with root package name */
    public Object f283304g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f283305h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a0 f283306i;

    /* renamed from: m, reason: collision with root package name */
    public int f283307m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f283306i = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283305h = obj;
        this.f283307m |= Integer.MIN_VALUE;
        return this.f283306i.B(null, null, null, this);
    }
}
