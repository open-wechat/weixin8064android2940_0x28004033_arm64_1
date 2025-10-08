package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class v2 extends vh5.d {

    /* renamed from: d */
    public Object f353412d;

    /* renamed from: e */
    public Object f353413e;

    /* renamed from: f */
    public Object f353414f;

    /* renamed from: g */
    public /* synthetic */ Object f353415g;

    /* renamed from: h */
    public final /* synthetic */ n3 f353416h;

    /* renamed from: i */
    public int f353417i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(n3 n3Var, Continuation continuation) {
        super(continuation);
        this.f353416h = n3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f353415g = obj;
        this.f353417i |= Integer.MIN_VALUE;
        return n3.M3(this.f353416h, null, null, this);
    }
}
