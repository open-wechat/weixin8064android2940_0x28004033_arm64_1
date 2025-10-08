package m52;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public Object f302673d;

    /* renamed from: e */
    public Object f302674e;

    /* renamed from: f */
    public Object f302675f;

    /* renamed from: g */
    public Object f302676g;

    /* renamed from: h */
    public Object f302677h;

    /* renamed from: i */
    public /* synthetic */ Object f302678i;

    /* renamed from: m */
    public final /* synthetic */ i f302679m;

    /* renamed from: n */
    public int f302680n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(i iVar, Continuation continuation) {
        super(continuation);
        this.f302679m = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f302678i = obj;
        this.f302680n |= Integer.MIN_VALUE;
        return this.f302679m.b(null, null, null, null, this);
    }
}
