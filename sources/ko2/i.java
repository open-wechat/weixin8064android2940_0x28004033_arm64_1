package ko2;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public int f292639d;

    /* renamed from: e */
    public Object f292640e;

    /* renamed from: f */
    public Object f292641f;

    /* renamed from: g */
    public /* synthetic */ Object f292642g;

    /* renamed from: h */
    public final /* synthetic */ k f292643h;

    /* renamed from: i */
    public int f292644i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, Continuation continuation) {
        super(continuation);
        this.f292643h = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292642g = obj;
        this.f292644i |= Integer.MIN_VALUE;
        return this.f292643h.d(null, 0, null, null, this);
    }
}
