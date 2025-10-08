package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class l4 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f348109d;

    /* renamed from: e, reason: collision with root package name */
    public Object f348110e;

    /* renamed from: f, reason: collision with root package name */
    public Object f348111f;

    /* renamed from: g, reason: collision with root package name */
    public Object f348112g;

    /* renamed from: h, reason: collision with root package name */
    public Object f348113h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f348114i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c5 f348115m;

    /* renamed from: n, reason: collision with root package name */
    public int f348116n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(c5 c5Var, Continuation continuation) {
        super(continuation);
        this.f348115m = c5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f348114i = obj;
        this.f348116n |= Integer.MIN_VALUE;
        return c5.c4(this.f348115m, null, null, null, this);
    }
}
