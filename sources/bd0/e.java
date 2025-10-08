package bd0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class e extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f14248d;

    /* renamed from: e, reason: collision with root package name */
    public Object f14249e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f14250f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f14251g;

    /* renamed from: h, reason: collision with root package name */
    public int f14252h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(q qVar, Continuation continuation) {
        super(continuation);
        this.f14251g = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f14250f = obj;
        this.f14252h |= Integer.MIN_VALUE;
        return this.f14251g.d(this);
    }
}
