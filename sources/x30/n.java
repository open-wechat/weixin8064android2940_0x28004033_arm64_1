package x30;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class n extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f419737d;

    /* renamed from: e, reason: collision with root package name */
    public int f419738e;

    /* renamed from: f, reason: collision with root package name */
    public long f419739f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f419740g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r f419741h;

    /* renamed from: i, reason: collision with root package name */
    public int f419742i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(r rVar, Continuation continuation) {
        super(continuation);
        this.f419741h = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f419740g = obj;
        this.f419742i |= Integer.MIN_VALUE;
        return this.f419741h.O3(null, this);
    }
}
