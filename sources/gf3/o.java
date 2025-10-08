package gf3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class o extends vh5.d {

    /* renamed from: d */
    public Object f238046d;

    /* renamed from: e */
    public Object f238047e;

    /* renamed from: f */
    public /* synthetic */ Object f238048f;

    /* renamed from: g */
    public final /* synthetic */ q f238049g;

    /* renamed from: h */
    public int f238050h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, Continuation continuation) {
        super(continuation);
        this.f238049g = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f238048f = obj;
        this.f238050h |= Integer.MIN_VALUE;
        return this.f238049g.e(this);
    }
}
