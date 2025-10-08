package xs0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f427393d;

    /* renamed from: e, reason: collision with root package name */
    public Object f427394e;

    /* renamed from: f, reason: collision with root package name */
    public Object f427395f;

    /* renamed from: g, reason: collision with root package name */
    public long f427396g;

    /* renamed from: h, reason: collision with root package name */
    public int f427397h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f427398i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ l2 f427399m;

    /* renamed from: n, reason: collision with root package name */
    public int f427400n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(l2 l2Var, Continuation continuation) {
        super(continuation);
        this.f427399m = l2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f427398i = obj;
        this.f427400n |= Integer.MIN_VALUE;
        return l2.v4(this.f427399m, null, this);
    }
}
