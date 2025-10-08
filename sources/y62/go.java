package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class go extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f430747d;

    /* renamed from: e, reason: collision with root package name */
    public Object f430748e;

    /* renamed from: f, reason: collision with root package name */
    public Object f430749f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f430750g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ to f430751h;

    /* renamed from: i, reason: collision with root package name */
    public int f430752i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go(to toVar, Continuation continuation) {
        super(continuation);
        this.f430751h = toVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f430750g = obj;
        this.f430752i |= Integer.MIN_VALUE;
        return to.N3(this.f430751h, null, this);
    }
}
