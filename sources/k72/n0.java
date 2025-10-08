package k72;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class n0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f286832d;

    /* renamed from: e, reason: collision with root package name */
    public Object f286833e;

    /* renamed from: f, reason: collision with root package name */
    public Object f286834f;

    /* renamed from: g, reason: collision with root package name */
    public Object f286835g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f286836h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r0 f286837i;

    /* renamed from: m, reason: collision with root package name */
    public int f286838m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f286837i = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f286836h = obj;
        this.f286838m |= Integer.MIN_VALUE;
        return this.f286837i.d4(null, null, this);
    }
}
