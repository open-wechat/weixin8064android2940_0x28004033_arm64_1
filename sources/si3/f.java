package si3;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public Object f356553d;

    /* renamed from: e */
    public int f356554e;

    /* renamed from: f */
    public /* synthetic */ Object f356555f;

    /* renamed from: g */
    public final /* synthetic */ n0 f356556g;

    /* renamed from: h */
    public int f356557h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(n0 n0Var, Continuation continuation) {
        super(continuation);
        this.f356556g = n0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f356555f = obj;
        this.f356557h |= Integer.MIN_VALUE;
        return this.f356556g.f(this);
    }
}
