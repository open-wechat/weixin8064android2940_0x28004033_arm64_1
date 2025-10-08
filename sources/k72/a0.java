package k72;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class a0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f286737d;

    /* renamed from: e, reason: collision with root package name */
    public Object f286738e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f286739f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f286740g;

    /* renamed from: h, reason: collision with root package name */
    public int f286741h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f286740g = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f286739f = obj;
        this.f286741h |= Integer.MIN_VALUE;
        return this.f286740g.S3(0, 0, false, this);
    }
}
