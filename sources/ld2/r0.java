package ld2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class r0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f297774d;

    /* renamed from: e, reason: collision with root package name */
    public Object f297775e;

    /* renamed from: f, reason: collision with root package name */
    public Object f297776f;

    /* renamed from: g, reason: collision with root package name */
    public int f297777g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f297778h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ v0 f297779i;

    /* renamed from: m, reason: collision with root package name */
    public int f297780m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(v0 v0Var, Continuation continuation) {
        super(continuation);
        this.f297779i = v0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f297778h = obj;
        this.f297780m |= Integer.MIN_VALUE;
        return v0.N3(this.f297779i, 0, this);
    }
}
