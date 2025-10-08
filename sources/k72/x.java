package k72;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class x extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f286890d;

    /* renamed from: e, reason: collision with root package name */
    public Object f286891e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f286892f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f286893g;

    /* renamed from: h, reason: collision with root package name */
    public int f286894h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f286893g = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f286892f = obj;
        this.f286894h |= Integer.MIN_VALUE;
        return this.f286893g.R3(null, false, this);
    }
}
