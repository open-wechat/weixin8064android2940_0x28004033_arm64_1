package dz0;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class l5 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f217259d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f217260e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w6 f217261f;

    /* renamed from: g, reason: collision with root package name */
    public int f217262g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(w6 w6Var, Continuation continuation) {
        super(continuation);
        this.f217261f = w6Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f217260e = obj;
        this.f217262g |= Integer.MIN_VALUE;
        return this.f217261f.de(null, null, false, this);
    }
}
