package dz0;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class e6 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f217146d;

    /* renamed from: e, reason: collision with root package name */
    public Object f217147e;

    /* renamed from: f, reason: collision with root package name */
    public Object f217148f;

    /* renamed from: g, reason: collision with root package name */
    public Object f217149g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f217150h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ w6 f217151i;

    /* renamed from: m, reason: collision with root package name */
    public int f217152m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(w6 w6Var, Continuation continuation) {
        super(continuation);
        this.f217151i = w6Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f217150h = obj;
        this.f217152m |= Integer.MIN_VALUE;
        return this.f217151i.Bf(null, null, 0L, 0L, null, null, this);
    }
}
