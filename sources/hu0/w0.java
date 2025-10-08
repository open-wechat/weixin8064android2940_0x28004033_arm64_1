package hu0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class w0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f265136d;

    /* renamed from: e, reason: collision with root package name */
    public Object f265137e;

    /* renamed from: f, reason: collision with root package name */
    public Object f265138f;

    /* renamed from: g, reason: collision with root package name */
    public Object f265139g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f265140h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c1 f265141i;

    /* renamed from: m, reason: collision with root package name */
    public int f265142m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(c1 c1Var, Continuation continuation) {
        super(continuation);
        this.f265141i = c1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f265140h = obj;
        this.f265142m |= Integer.MIN_VALUE;
        return c1.J3(this.f265141i, null, null, this);
    }
}
