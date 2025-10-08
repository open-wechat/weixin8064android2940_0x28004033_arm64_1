package wd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c5 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f390818d;

    /* renamed from: e, reason: collision with root package name */
    public Object f390819e;

    /* renamed from: f, reason: collision with root package name */
    public Object f390820f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f390821g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ t5 f390822h;

    /* renamed from: i, reason: collision with root package name */
    public int f390823i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(t5 t5Var, Continuation continuation) {
        super(continuation);
        this.f390822h = t5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f390821g = obj;
        this.f390823i |= Integer.MIN_VALUE;
        return t5.f(this.f390822h, this);
    }
}
