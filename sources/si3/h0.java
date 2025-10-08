package si3;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class h0 extends vh5.d {

    /* renamed from: d */
    public Object f356564d;

    /* renamed from: e */
    public /* synthetic */ Object f356565e;

    /* renamed from: f */
    public final /* synthetic */ n0 f356566f;

    /* renamed from: g */
    public int f356567g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(n0 n0Var, Continuation continuation) {
        super(continuation);
        this.f356566f = n0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f356565e = obj;
        this.f356567g |= Integer.MIN_VALUE;
        return this.f356566f.j(this);
    }
}
