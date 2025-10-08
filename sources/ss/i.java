package ss;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public Object f358444d;

    /* renamed from: e */
    public Object f358445e;

    /* renamed from: f */
    public Object f358446f;

    /* renamed from: g */
    public Object f358447g;

    /* renamed from: h */
    public int f358448h;

    /* renamed from: i */
    public /* synthetic */ Object f358449i;

    /* renamed from: m */
    public final /* synthetic */ j f358450m;

    /* renamed from: n */
    public int f358451n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, Continuation continuation) {
        super(continuation);
        this.f358450m = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f358449i = obj;
        this.f358451n |= Integer.MIN_VALUE;
        return this.f358450m.a(null, this);
    }
}
