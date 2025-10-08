package te2;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f363845d;

    /* renamed from: e, reason: collision with root package name */
    public Object f363846e;

    /* renamed from: f, reason: collision with root package name */
    public Object f363847f;

    /* renamed from: g, reason: collision with root package name */
    public Object f363848g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f363849h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ l0 f363850i;

    /* renamed from: m, reason: collision with root package name */
    public int f363851m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(l0 l0Var, Continuation continuation) {
        super(continuation);
        this.f363850i = l0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f363849h = obj;
        this.f363851m |= Integer.MIN_VALUE;
        return l0.a(this.f363850i, null, null, this);
    }
}
