package f74;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class j6 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f226769d;

    /* renamed from: e, reason: collision with root package name */
    public Object f226770e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f226771f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f226772g;

    /* renamed from: h, reason: collision with root package name */
    public long f226773h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f226774i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ u7 f226775m;

    /* renamed from: n, reason: collision with root package name */
    public int f226776n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(u7 u7Var, Continuation continuation) {
        super(continuation);
        this.f226775m = u7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f226774i = obj;
        this.f226776n |= Integer.MIN_VALUE;
        return this.f226775m.l(false, false, this);
    }
}
