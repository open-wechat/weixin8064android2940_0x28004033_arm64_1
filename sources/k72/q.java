package k72;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class q extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f286857d;

    /* renamed from: e, reason: collision with root package name */
    public Object f286858e;

    /* renamed from: f, reason: collision with root package name */
    public Object f286859f;

    /* renamed from: g, reason: collision with root package name */
    public Object f286860g;

    /* renamed from: h, reason: collision with root package name */
    public Object f286861h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f286862i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ r0 f286863m;

    /* renamed from: n, reason: collision with root package name */
    public int f286864n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f286863m = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f286862i = obj;
        this.f286864n |= Integer.MIN_VALUE;
        return this.f286863m.P3(null, null, null, this);
    }
}
