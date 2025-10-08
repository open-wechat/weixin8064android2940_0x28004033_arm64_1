package ss;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class k extends vh5.d {

    /* renamed from: d */
    public Object f358452d;

    /* renamed from: e */
    public Object f358453e;

    /* renamed from: f */
    public Object f358454f;

    /* renamed from: g */
    public Object f358455g;

    /* renamed from: h */
    public Object f358456h;

    /* renamed from: i */
    public Object f358457i;

    /* renamed from: m */
    public int f358458m;

    /* renamed from: n */
    public /* synthetic */ Object f358459n;

    /* renamed from: o */
    public final /* synthetic */ n f358460o;

    /* renamed from: p */
    public int f358461p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar, Continuation continuation) {
        super(continuation);
        this.f358460o = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f358459n = obj;
        this.f358461p |= Integer.MIN_VALUE;
        return this.f358460o.a(null, this);
    }
}
