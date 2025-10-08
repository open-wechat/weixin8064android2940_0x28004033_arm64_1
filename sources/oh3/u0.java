package oh3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class u0 extends vh5.d {

    /* renamed from: d */
    public Object f319842d;

    /* renamed from: e */
    public Object f319843e;

    /* renamed from: f */
    public Object f319844f;

    /* renamed from: g */
    public Object f319845g;

    /* renamed from: h */
    public Object f319846h;

    /* renamed from: i */
    public Object f319847i;

    /* renamed from: m */
    public /* synthetic */ Object f319848m;

    /* renamed from: n */
    public final /* synthetic */ y0 f319849n;

    /* renamed from: o */
    public int f319850o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(y0 y0Var, Continuation continuation) {
        super(continuation);
        this.f319849n = y0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f319848m = obj;
        this.f319850o |= Integer.MIN_VALUE;
        return this.f319849n.M3(null, null, this);
    }
}
