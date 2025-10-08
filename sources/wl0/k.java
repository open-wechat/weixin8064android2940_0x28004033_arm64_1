package wl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class k extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f393353d;

    /* renamed from: e, reason: collision with root package name */
    public Object f393354e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f393355f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t f393356g;

    /* renamed from: h, reason: collision with root package name */
    public int f393357h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(t tVar, Continuation continuation) {
        super(continuation);
        this.f393356g = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f393355f = obj;
        this.f393357h |= Integer.MIN_VALUE;
        return this.f393356g.p(null, this);
    }
}
