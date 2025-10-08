package ss;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class u extends vh5.d {

    /* renamed from: d */
    public Object f358522d;

    /* renamed from: e */
    public Object f358523e;

    /* renamed from: f */
    public Object f358524f;

    /* renamed from: g */
    public Object f358525g;

    /* renamed from: h */
    public int f358526h;

    /* renamed from: i */
    public /* synthetic */ Object f358527i;

    /* renamed from: m */
    public final /* synthetic */ x f358528m;

    /* renamed from: n */
    public int f358529n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(x xVar, Continuation continuation) {
        super(continuation);
        this.f358528m = xVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f358527i = obj;
        this.f358529n |= Integer.MIN_VALUE;
        return this.f358528m.a(null, this);
    }
}
