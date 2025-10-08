package qb2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class k3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f334529d;

    /* renamed from: e, reason: collision with root package name */
    public Object f334530e;

    /* renamed from: f, reason: collision with root package name */
    public Object f334531f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f334532g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e4 f334533h;

    /* renamed from: i, reason: collision with root package name */
    public int f334534i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(e4 e4Var, Continuation continuation) {
        super(continuation);
        this.f334533h = e4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f334532g = obj;
        this.f334534i |= Integer.MIN_VALUE;
        return this.f334533h.o0(null, null, null, null, this);
    }
}
