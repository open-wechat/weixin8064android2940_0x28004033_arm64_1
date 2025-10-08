package x30;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class p extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f419749d;

    /* renamed from: e, reason: collision with root package name */
    public Object f419750e;

    /* renamed from: f, reason: collision with root package name */
    public Object f419751f;

    /* renamed from: g, reason: collision with root package name */
    public Object f419752g;

    /* renamed from: h, reason: collision with root package name */
    public Object f419753h;

    /* renamed from: i, reason: collision with root package name */
    public Object f419754i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f419755m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ r f419756n;

    /* renamed from: o, reason: collision with root package name */
    public int f419757o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, Continuation continuation) {
        super(continuation);
        this.f419756n = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f419755m = obj;
        this.f419757o |= Integer.MIN_VALUE;
        return this.f419756n.Q3(null, null, this);
    }
}
