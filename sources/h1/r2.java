package h1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class r2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f257661d;

    /* renamed from: e, reason: collision with root package name */
    public Object f257662e;

    /* renamed from: f, reason: collision with root package name */
    public float f257663f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f257664g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x2 f257665h;

    /* renamed from: i, reason: collision with root package name */
    public int f257666i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(x2 x2Var, Continuation continuation) {
        super(continuation);
        this.f257665h = x2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f257664g = obj;
        this.f257666i |= Integer.MIN_VALUE;
        return this.f257665h.d(null, null, this);
    }
}
