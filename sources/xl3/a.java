package xl3;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public long f424691d;

    /* renamed from: e */
    public Object f424692e;

    /* renamed from: f */
    public Object f424693f;

    /* renamed from: g */
    public Object f424694g;

    /* renamed from: h */
    public /* synthetic */ Object f424695h;

    /* renamed from: i */
    public final /* synthetic */ b f424696i;

    /* renamed from: m */
    public int f424697m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f424696i = bVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f424695h = obj;
        this.f424697m |= Integer.MIN_VALUE;
        return this.f424696i.c(0L, null, this);
    }
}
