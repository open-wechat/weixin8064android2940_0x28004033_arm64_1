package al5;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j extends vh5.d {

    /* renamed from: d */
    public Object f4208d;

    /* renamed from: e */
    public Object f4209e;

    /* renamed from: f */
    public /* synthetic */ Object f4210f;

    /* renamed from: g */
    public final /* synthetic */ k f4211g;

    /* renamed from: h */
    public int f4212h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, Continuation continuation) {
        super(continuation);
        this.f4211g = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f4210f = obj;
        this.f4212h |= Integer.MIN_VALUE;
        return this.f4211g.emit(null, this);
    }
}
