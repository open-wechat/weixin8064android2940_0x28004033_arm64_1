package u30;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class p extends vh5.d {

    /* renamed from: d */
    public Object f369243d;

    /* renamed from: e */
    public /* synthetic */ Object f369244e;

    /* renamed from: f */
    public final /* synthetic */ s f369245f;

    /* renamed from: g */
    public int f369246g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar, Continuation continuation) {
        super(continuation);
        this.f369245f = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f369244e = obj;
        this.f369246g |= Integer.MIN_VALUE;
        return this.f369245f.cb(null, false, this);
    }
}
