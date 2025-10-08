package js;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class c extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f283280d;

    /* renamed from: e, reason: collision with root package name */
    public Object f283281e;

    /* renamed from: f, reason: collision with root package name */
    public Object f283282f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f283283g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f283284h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a0 f283285i;

    /* renamed from: m, reason: collision with root package name */
    public int f283286m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f283285i = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283284h = obj;
        this.f283286m |= Integer.MIN_VALUE;
        return a0.s(this.f283285i, null, null, false, null, 0L, null, false, this);
    }
}
