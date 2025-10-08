package o73;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public Object f317154d;

    /* renamed from: e */
    public Object f317155e;

    /* renamed from: f */
    public Object f317156f;

    /* renamed from: g */
    public Object f317157g;

    /* renamed from: h */
    public Object f317158h;

    /* renamed from: i */
    public long f317159i;

    /* renamed from: m */
    public int f317160m;

    /* renamed from: n */
    public int f317161n;

    /* renamed from: o */
    public int f317162o;

    /* renamed from: p */
    public /* synthetic */ Object f317163p;

    /* renamed from: q */
    public final /* synthetic */ l f317164q;

    /* renamed from: r */
    public int f317165r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, Continuation continuation) {
        super(continuation);
        this.f317164q = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f317163p = obj;
        this.f317165r |= Integer.MIN_VALUE;
        return l.b(this.f317164q, null, null, this);
    }
}
