package tt1;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public Object f366921d;

    /* renamed from: e */
    public Object f366922e;

    /* renamed from: f */
    public Object f366923f;

    /* renamed from: g */
    public Object f366924g;

    /* renamed from: h */
    public long f366925h;

    /* renamed from: i */
    public /* synthetic */ Object f366926i;

    /* renamed from: m */
    public final /* synthetic */ e f366927m;

    /* renamed from: n */
    public int f366928n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar, Continuation continuation) {
        super(continuation);
        this.f366927m = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f366926i = obj;
        this.f366928n |= Integer.MIN_VALUE;
        return this.f366927m.a(0L, null, this);
    }
}
