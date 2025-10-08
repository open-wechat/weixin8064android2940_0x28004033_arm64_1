package y30;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class j extends vh5.d {

    /* renamed from: d */
    public Object f428905d;

    /* renamed from: e */
    public Object f428906e;

    /* renamed from: f */
    public long f428907f;

    /* renamed from: g */
    public /* synthetic */ Object f428908g;

    /* renamed from: h */
    public final /* synthetic */ m f428909h;

    /* renamed from: i */
    public int f428910i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m mVar, Continuation continuation) {
        super(continuation);
        this.f428909h = mVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f428908g = obj;
        this.f428910i |= Integer.MIN_VALUE;
        return this.f428909h.P3(null, this);
    }
}
