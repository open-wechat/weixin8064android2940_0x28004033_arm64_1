package fi0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class p extends vh5.d {

    /* renamed from: d */
    public Object f229492d;

    /* renamed from: e */
    public /* synthetic */ Object f229493e;

    /* renamed from: f */
    public final /* synthetic */ s f229494f;

    /* renamed from: g */
    public int f229495g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar, Continuation continuation) {
        super(continuation);
        this.f229494f = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f229493e = obj;
        this.f229495g |= Integer.MIN_VALUE;
        return this.f229494f.b(false, this);
    }
}
