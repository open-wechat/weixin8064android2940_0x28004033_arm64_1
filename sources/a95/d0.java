package a95;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class d0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f1848d;

    /* renamed from: e, reason: collision with root package name */
    public int f1849e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f1850f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a1 f1851g;

    /* renamed from: h, reason: collision with root package name */
    public int f1852h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(a1 a1Var, Continuation continuation) {
        super(continuation);
        this.f1851g = a1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f1850f = obj;
        this.f1852h |= Integer.MIN_VALUE;
        return this.f1851g.c(0, null, null, this);
    }
}
