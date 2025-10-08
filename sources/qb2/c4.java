package qb2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c4 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f334222d;

    /* renamed from: e, reason: collision with root package name */
    public Object f334223e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f334224f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d4 f334225g;

    /* renamed from: h, reason: collision with root package name */
    public int f334226h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(d4 d4Var, Continuation continuation) {
        super(continuation);
        this.f334225g = d4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f334224f = obj;
        this.f334226h |= Integer.MIN_VALUE;
        return this.f334225g.r(null, null, null, this);
    }
}
