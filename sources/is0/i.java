package is0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public Object f272297d;

    /* renamed from: e */
    public int f272298e;

    /* renamed from: f */
    public /* synthetic */ Object f272299f;

    /* renamed from: g */
    public final /* synthetic */ j f272300g;

    /* renamed from: h */
    public int f272301h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, Continuation continuation) {
        super(continuation);
        this.f272300g = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f272299f = obj;
        this.f272301h |= Integer.MIN_VALUE;
        return this.f272300g.b(null, this);
    }
}
