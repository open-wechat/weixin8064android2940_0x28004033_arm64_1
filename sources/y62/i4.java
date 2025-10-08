package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class i4 extends vh5.d {

    /* renamed from: d */
    public Object f430879d;

    /* renamed from: e */
    public /* synthetic */ Object f430880e;

    /* renamed from: f */
    public final /* synthetic */ j4 f430881f;

    /* renamed from: g */
    public int f430882g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(j4 j4Var, Continuation continuation) {
        super(continuation);
        this.f430881f = j4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f430880e = obj;
        this.f430882g |= Integer.MIN_VALUE;
        return this.f430881f.a(this);
    }
}
