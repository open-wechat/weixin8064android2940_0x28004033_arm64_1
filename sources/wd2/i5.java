package wd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i5 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f390908d;

    /* renamed from: e, reason: collision with root package name */
    public Object f390909e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f390910f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t5 f390911g;

    /* renamed from: h, reason: collision with root package name */
    public int f390912h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(t5 t5Var, Continuation continuation) {
        super(continuation);
        this.f390911g = t5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f390910f = obj;
        this.f390912h |= Integer.MIN_VALUE;
        return t5.g(this.f390911g, this);
    }
}
