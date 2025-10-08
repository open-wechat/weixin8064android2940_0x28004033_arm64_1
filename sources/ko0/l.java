package ko0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l extends vh5.d {

    /* renamed from: d */
    public Object f291780d;

    /* renamed from: e */
    public Object f291781e;

    /* renamed from: f */
    public Object f291782f;

    /* renamed from: g */
    public /* synthetic */ Object f291783g;

    /* renamed from: h */
    public final /* synthetic */ m f291784h;

    /* renamed from: i */
    public int f291785i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, Continuation continuation) {
        super(continuation);
        this.f291784h = mVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f291783g = obj;
        this.f291785i |= Integer.MIN_VALUE;
        return m.a(this.f291784h, null, this);
    }
}
