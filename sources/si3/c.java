package si3;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public Object f356525d;

    /* renamed from: e */
    public /* synthetic */ Object f356526e;

    /* renamed from: f */
    public final /* synthetic */ n0 f356527f;

    /* renamed from: g */
    public int f356528g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(n0 n0Var, Continuation continuation) {
        super(continuation);
        this.f356527f = n0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f356526e = obj;
        this.f356528g |= Integer.MIN_VALUE;
        return this.f356527f.d(this);
    }
}
