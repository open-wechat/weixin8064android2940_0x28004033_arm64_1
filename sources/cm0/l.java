package cm0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class l extends vh5.d {

    /* renamed from: d */
    public Object f25082d;

    /* renamed from: e */
    public /* synthetic */ Object f25083e;

    /* renamed from: f */
    public final /* synthetic */ p f25084f;

    /* renamed from: g */
    public int f25085g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, Continuation continuation) {
        super(continuation);
        this.f25084f = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f25083e = obj;
        this.f25085g |= Integer.MIN_VALUE;
        return this.f25084f.p(null, this);
    }
}
