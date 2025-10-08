package cm0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class n extends vh5.d {

    /* renamed from: d */
    public Object f25088d;

    /* renamed from: e */
    public /* synthetic */ Object f25089e;

    /* renamed from: f */
    public final /* synthetic */ p f25090f;

    /* renamed from: g */
    public int f25091g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, Continuation continuation) {
        super(continuation);
        this.f25090f = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f25089e = obj;
        this.f25091g |= Integer.MIN_VALUE;
        return this.f25090f.q(null, 0, 0, this);
    }
}
