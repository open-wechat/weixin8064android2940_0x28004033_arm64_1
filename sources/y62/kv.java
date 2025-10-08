package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class kv extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f431138d;

    /* renamed from: e, reason: collision with root package name */
    public Object f431139e;

    /* renamed from: f, reason: collision with root package name */
    public Object f431140f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f431141g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ cw f431142h;

    /* renamed from: i, reason: collision with root package name */
    public int f431143i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv(cw cwVar, Continuation continuation) {
        super(continuation);
        this.f431142h = cwVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f431141g = obj;
        this.f431143i |= Integer.MIN_VALUE;
        return cw.O3(this.f431142h, null, 0L, this);
    }
}
