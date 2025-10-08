package ha4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class h extends vh5.d {

    /* renamed from: d */
    public Object f260290d;

    /* renamed from: e */
    public Object f260291e;

    /* renamed from: f */
    public int f260292f;

    /* renamed from: g */
    public int f260293g;

    /* renamed from: h */
    public boolean f260294h;

    /* renamed from: i */
    public /* synthetic */ Object f260295i;

    /* renamed from: m */
    public final /* synthetic */ j f260296m;

    /* renamed from: n */
    public int f260297n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, Continuation continuation) {
        super(continuation);
        this.f260296m = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f260295i = obj;
        this.f260297n |= Integer.MIN_VALUE;
        return this.f260296m.a(null, 0, 0, false, this);
    }
}
