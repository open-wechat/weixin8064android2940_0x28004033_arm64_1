package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f347949d;

    /* renamed from: e, reason: collision with root package name */
    public Object f347950e;

    /* renamed from: f, reason: collision with root package name */
    public Object f347951f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f347952g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f347953h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c5 f347954i;

    /* renamed from: m, reason: collision with root package name */
    public int f347955m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(c5 c5Var, Continuation continuation) {
        super(continuation);
        this.f347954i = c5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f347953h = obj;
        this.f347955m |= Integer.MIN_VALUE;
        return this.f347954i.j4(false, null, this);
    }
}
