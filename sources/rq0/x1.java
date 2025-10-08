package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f348466d;

    /* renamed from: e, reason: collision with root package name */
    public Object f348467e;

    /* renamed from: f, reason: collision with root package name */
    public Object f348468f;

    /* renamed from: g, reason: collision with root package name */
    public int f348469g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f348470h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c5 f348471i;

    /* renamed from: m, reason: collision with root package name */
    public int f348472m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(c5 c5Var, Continuation continuation) {
        super(continuation);
        this.f348471i = c5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f348470h = obj;
        this.f348472m |= Integer.MIN_VALUE;
        return c5.S3(this.f348471i, this);
    }
}
