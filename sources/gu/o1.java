package gu;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class o1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f255985d;

    /* renamed from: e, reason: collision with root package name */
    public Object f255986e;

    /* renamed from: f, reason: collision with root package name */
    public Object f255987f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f255988g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g2 f255989h;

    /* renamed from: i, reason: collision with root package name */
    public int f255990i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(g2 g2Var, Continuation continuation) {
        super(continuation);
        this.f255989h = g2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f255988g = obj;
        this.f255990i |= Integer.MIN_VALUE;
        return this.f255989h.aa(null, null, this);
    }
}
