package k72;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class i0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f286793d;

    /* renamed from: e, reason: collision with root package name */
    public Object f286794e;

    /* renamed from: f, reason: collision with root package name */
    public Object f286795f;

    /* renamed from: g, reason: collision with root package name */
    public Object f286796g;

    /* renamed from: h, reason: collision with root package name */
    public Object f286797h;

    /* renamed from: i, reason: collision with root package name */
    public Object f286798i;

    /* renamed from: m, reason: collision with root package name */
    public int f286799m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f286800n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ r0 f286801o;

    /* renamed from: p, reason: collision with root package name */
    public int f286802p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f286801o = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f286800n = obj;
        this.f286802p |= Integer.MIN_VALUE;
        return this.f286801o.W3(0, null, null, null, false, null, this);
    }
}
