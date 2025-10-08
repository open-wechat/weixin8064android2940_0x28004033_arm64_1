package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k5 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f299754d;

    /* renamed from: e, reason: collision with root package name */
    public Object f299755e;

    /* renamed from: f, reason: collision with root package name */
    public int f299756f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f299757g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l7 f299758h;

    /* renamed from: i, reason: collision with root package name */
    public int f299759i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(l7 l7Var, Continuation continuation) {
        super(continuation);
        this.f299758h = l7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299757g = obj;
        this.f299759i |= Integer.MIN_VALUE;
        return this.f299758h.c(null, this);
    }
}
