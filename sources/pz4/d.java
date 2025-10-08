package pz4;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class d extends vh5.d {

    /* renamed from: d */
    public Object f331950d;

    /* renamed from: e */
    public Object f331951e;

    /* renamed from: f */
    public Object f331952f;

    /* renamed from: g */
    public Object f331953g;

    /* renamed from: h */
    public boolean f331954h;

    /* renamed from: i */
    public int f331955i;

    /* renamed from: m */
    public /* synthetic */ Object f331956m;

    /* renamed from: n */
    public final /* synthetic */ g f331957n;

    /* renamed from: o */
    public int f331958o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, Continuation continuation) {
        super(continuation);
        this.f331957n = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f331956m = obj;
        this.f331958o |= Integer.MIN_VALUE;
        return this.f331957n.da(null, null, null, this);
    }
}
