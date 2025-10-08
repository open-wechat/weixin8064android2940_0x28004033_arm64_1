package a33;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public Object f914d;

    /* renamed from: e */
    public Object f915e;

    /* renamed from: f */
    public Object f916f;

    /* renamed from: g */
    public Object f917g;

    /* renamed from: h */
    public /* synthetic */ Object f918h;

    /* renamed from: i */
    public final /* synthetic */ g f919i;

    /* renamed from: m */
    public int f920m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, Continuation continuation) {
        super(continuation);
        this.f919i = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f918h = obj;
        this.f920m |= Integer.MIN_VALUE;
        return g.t(this.f919i, null, null, null, this);
    }
}
