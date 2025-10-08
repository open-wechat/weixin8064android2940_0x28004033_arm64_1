package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ox extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f431445d;

    /* renamed from: e, reason: collision with root package name */
    public Object f431446e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f431447f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ sx f431448g;

    /* renamed from: h, reason: collision with root package name */
    public int f431449h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox(sx sxVar, Continuation continuation) {
        super(continuation);
        this.f431448g = sxVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f431447f = obj;
        this.f431449h |= Integer.MIN_VALUE;
        return sx.O3(this.f431448g, 0, this);
    }
}
