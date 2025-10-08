package js;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class o extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f283341d;

    /* renamed from: e, reason: collision with root package name */
    public Object f283342e;

    /* renamed from: f, reason: collision with root package name */
    public long f283343f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f283344g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a0 f283345h;

    /* renamed from: i, reason: collision with root package name */
    public int f283346i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f283345h = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283344g = obj;
        this.f283346i |= Integer.MIN_VALUE;
        return this.f283345h.d(null, this);
    }
}
