package ss;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class e extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f358418d;

    /* renamed from: e, reason: collision with root package name */
    public Object f358419e;

    /* renamed from: f, reason: collision with root package name */
    public Object f358420f;

    /* renamed from: g, reason: collision with root package name */
    public Object f358421g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f358422h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h f358423i;

    /* renamed from: m, reason: collision with root package name */
    public int f358424m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, Continuation continuation) {
        super(continuation);
        this.f358423i = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f358422h = obj;
        this.f358424m |= Integer.MIN_VALUE;
        return this.f358423i.o(null, this);
    }
}
