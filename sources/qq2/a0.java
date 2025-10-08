package qq2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class a0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f339015d;

    /* renamed from: e, reason: collision with root package name */
    public Object f339016e;

    /* renamed from: f, reason: collision with root package name */
    public Object f339017f;

    /* renamed from: g, reason: collision with root package name */
    public Object f339018g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f339019h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h0 f339020i;

    /* renamed from: m, reason: collision with root package name */
    public int f339021m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(h0 h0Var, Continuation continuation) {
        super(continuation);
        this.f339020i = h0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f339019h = obj;
        this.f339021m |= Integer.MIN_VALUE;
        return this.f339020i.Na(null, null, this);
    }
}
