package cf1;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class r extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f23351d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f23352e;

    /* renamed from: f, reason: collision with root package name */
    public long f23353f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f23354g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a0 f23355h;

    /* renamed from: i, reason: collision with root package name */
    public int f23356i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f23355h = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f23354g = obj;
        this.f23356i |= Integer.MIN_VALUE;
        return this.f23355h.c(false, this);
    }
}
