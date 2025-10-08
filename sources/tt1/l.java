package tt1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class l extends vh5.d {

    /* renamed from: d */
    public Object f366956d;

    /* renamed from: e */
    public Object f366957e;

    /* renamed from: f */
    public Object f366958f;

    /* renamed from: g */
    public /* synthetic */ Object f366959g;

    /* renamed from: h */
    public final /* synthetic */ n f366960h;

    /* renamed from: i */
    public int f366961i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar, Continuation continuation) {
        super(continuation);
        this.f366960h = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f366959g = obj;
        this.f366961i |= Integer.MIN_VALUE;
        return n.a(this.f366960h, null, null, null, null, null, this);
    }
}
