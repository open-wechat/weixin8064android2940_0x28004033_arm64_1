package y6;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public Object f430126d;

    /* renamed from: e */
    public Object f430127e;

    /* renamed from: f */
    public Object f430128f;

    /* renamed from: g */
    public Object f430129g;

    /* renamed from: h */
    public /* synthetic */ Object f430130h;

    /* renamed from: i */
    public final /* synthetic */ c f430131i;

    /* renamed from: m */
    public int f430132m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, Continuation continuation) {
        super(continuation);
        this.f430131i = cVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f430130h = obj;
        this.f430132m |= Integer.MIN_VALUE;
        return this.f430131i.a(null, null, this);
    }
}
