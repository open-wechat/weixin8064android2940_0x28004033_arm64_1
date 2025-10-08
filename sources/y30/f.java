package y30;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public Object f428873d;

    /* renamed from: e */
    public Object f428874e;

    /* renamed from: f */
    public Object f428875f;

    /* renamed from: g */
    public /* synthetic */ Object f428876g;

    /* renamed from: h */
    public final /* synthetic */ m f428877h;

    /* renamed from: i */
    public int f428878i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(m mVar, Continuation continuation) {
        super(continuation);
        this.f428877h = mVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f428876g = obj;
        this.f428878i |= Integer.MIN_VALUE;
        return m.J3(this.f428877h, null, null, null, this);
    }
}
