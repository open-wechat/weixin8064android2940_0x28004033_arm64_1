package ki3;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class g4 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f290061d;

    /* renamed from: e, reason: collision with root package name */
    public Object f290062e;

    /* renamed from: f, reason: collision with root package name */
    public Object f290063f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f290064g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r4 f290065h;

    /* renamed from: i, reason: collision with root package name */
    public int f290066i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(r4 r4Var, Continuation continuation) {
        super(continuation);
        this.f290065h = r4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f290064g = obj;
        this.f290066i |= Integer.MIN_VALUE;
        return r4.a(this.f290065h, null, this);
    }
}
