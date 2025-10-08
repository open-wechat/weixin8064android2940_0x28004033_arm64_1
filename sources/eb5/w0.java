package eb5;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class w0 extends vh5.d {

    /* renamed from: d */
    public Object f220359d;

    /* renamed from: e */
    public Object f220360e;

    /* renamed from: f */
    public /* synthetic */ Object f220361f;

    /* renamed from: g */
    public final /* synthetic */ a1 f220362g;

    /* renamed from: h */
    public int f220363h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(a1 a1Var, Continuation continuation) {
        super(continuation);
        this.f220362g = a1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f220361f = obj;
        this.f220363h |= Integer.MIN_VALUE;
        return this.f220362g.g(null, this);
    }
}
