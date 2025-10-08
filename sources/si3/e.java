package si3;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class e extends vh5.d {

    /* renamed from: d */
    public Object f356545d;

    /* renamed from: e */
    public int f356546e;

    /* renamed from: f */
    public /* synthetic */ Object f356547f;

    /* renamed from: g */
    public final /* synthetic */ n0 f356548g;

    /* renamed from: h */
    public int f356549h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(n0 n0Var, Continuation continuation) {
        super(continuation);
        this.f356548g = n0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f356547f = obj;
        this.f356549h |= Integer.MIN_VALUE;
        return n0.a(this.f356548g, this);
    }
}
