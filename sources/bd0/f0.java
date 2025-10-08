package bd0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class f0 extends vh5.d {

    /* renamed from: d */
    public Object f14261d;

    /* renamed from: e */
    public /* synthetic */ Object f14262e;

    /* renamed from: f */
    public final /* synthetic */ j0 f14263f;

    /* renamed from: g */
    public int f14264g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(j0 j0Var, Continuation continuation) {
        super(continuation);
        this.f14263f = j0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f14262e = obj;
        this.f14264g |= Integer.MIN_VALUE;
        return this.f14263f.a(null, 0L, null, false, this);
    }
}
