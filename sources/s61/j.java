package s61;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j extends vh5.d {

    /* renamed from: d */
    public Object f352155d;

    /* renamed from: e */
    public Object f352156e;

    /* renamed from: f */
    public int f352157f;

    /* renamed from: g */
    public int f352158g;

    /* renamed from: h */
    public int f352159h;

    /* renamed from: i */
    public int f352160i;

    /* renamed from: m */
    public int f352161m;

    /* renamed from: n */
    public int f352162n;

    /* renamed from: o */
    public long f352163o;

    /* renamed from: p */
    public /* synthetic */ Object f352164p;

    /* renamed from: q */
    public final /* synthetic */ k f352165q;

    /* renamed from: r */
    public int f352166r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, Continuation continuation) {
        super(continuation);
        this.f352165q = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f352164p = obj;
        this.f352166r |= Integer.MIN_VALUE;
        return this.f352165q.b(0, 0, 0, 0, 0, 0, 0L, this);
    }
}
