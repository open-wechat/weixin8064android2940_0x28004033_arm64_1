package bw;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class v extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f18541d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f18542e;

    /* renamed from: f, reason: collision with root package name */
    public int f18543f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(d0 d0Var, Continuation continuation) {
        super(continuation);
        this.f18542e = d0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f18541d = obj;
        this.f18543f |= Integer.MIN_VALUE;
        return d0.fa(this.f18542e, null, 0, null, this);
    }
}
