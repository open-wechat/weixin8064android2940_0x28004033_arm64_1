package cc2;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f22050d;

    /* renamed from: e, reason: collision with root package name */
    public Object f22051e;

    /* renamed from: f, reason: collision with root package name */
    public Object f22052f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f22053g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d2 f22054h;

    /* renamed from: i, reason: collision with root package name */
    public int f22055i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(d2 d2Var, Continuation continuation) {
        super(continuation);
        this.f22054h = d2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f22053g = obj;
        this.f22055i |= Integer.MIN_VALUE;
        return this.f22054h.b(null, null, null, this);
    }
}
