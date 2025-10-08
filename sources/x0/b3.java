package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class b3 extends vh5.d {

    /* renamed from: d */
    public long f418665d;

    /* renamed from: e */
    public /* synthetic */ Object f418666e;

    /* renamed from: f */
    public final /* synthetic */ c3 f418667f;

    /* renamed from: g */
    public int f418668g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(c3 c3Var, Continuation continuation) {
        super(continuation);
        this.f418667f = c3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f418666e = obj;
        this.f418668g |= Integer.MIN_VALUE;
        return this.f418667f.a(0L, 0L, this);
    }
}
