package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f292957d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f292958e;

    /* renamed from: f, reason: collision with root package name */
    public int f292959f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m1 f292960g;

    /* renamed from: h, reason: collision with root package name */
    public Object f292961h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(m1 m1Var, Continuation continuation) {
        super(continuation);
        this.f292960g = m1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292958e = obj;
        this.f292959f |= Integer.MIN_VALUE;
        return this.f292960g.emit(null, this);
    }
}
