package x30;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class o extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f419743d;

    /* renamed from: e, reason: collision with root package name */
    public Object f419744e;

    /* renamed from: f, reason: collision with root package name */
    public Object f419745f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f419746g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r f419747h;

    /* renamed from: i, reason: collision with root package name */
    public int f419748i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar, Continuation continuation) {
        super(continuation);
        this.f419747h = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f419746g = obj;
        this.f419748i |= Integer.MIN_VALUE;
        return this.f419747h.P3(null, this);
    }
}
