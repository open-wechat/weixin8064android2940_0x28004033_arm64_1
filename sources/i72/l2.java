package i72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class l2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f267830d;

    /* renamed from: e, reason: collision with root package name */
    public Object f267831e;

    /* renamed from: f, reason: collision with root package name */
    public Object f267832f;

    /* renamed from: g, reason: collision with root package name */
    public Object f267833g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f267834h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y2 f267835i;

    /* renamed from: m, reason: collision with root package name */
    public int f267836m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(y2 y2Var, Continuation continuation) {
        super(continuation);
        this.f267835i = y2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f267834h = obj;
        this.f267836m |= Integer.MIN_VALUE;
        return y2.N3(this.f267835i, null, 0, false, null, this);
    }
}
