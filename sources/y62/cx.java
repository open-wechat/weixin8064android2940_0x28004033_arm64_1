package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class cx extends vh5.d {

    /* renamed from: d */
    public Object f430420d;

    /* renamed from: e */
    public Object f430421e;

    /* renamed from: f */
    public /* synthetic */ Object f430422f;

    /* renamed from: g */
    public final /* synthetic */ gx f430423g;

    /* renamed from: h */
    public int f430424h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx(gx gxVar, Continuation continuation) {
        super(continuation);
        this.f430423g = gxVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f430422f = obj;
        this.f430424h |= Integer.MIN_VALUE;
        return gx.O3(this.f430423g, null, this);
    }
}
