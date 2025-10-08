package w72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class u extends vh5.d {

    /* renamed from: d */
    public Object f389580d;

    /* renamed from: e */
    public Object f389581e;

    /* renamed from: f */
    public /* synthetic */ Object f389582f;

    /* renamed from: g */
    public final /* synthetic */ w f389583g;

    /* renamed from: h */
    public int f389584h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(w wVar, Continuation continuation) {
        super(continuation);
        this.f389583g = wVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f389582f = obj;
        this.f389584h |= Integer.MIN_VALUE;
        return this.f389583g.a(null, this);
    }
}
