package cf4;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class f0 extends vh5.d {

    /* renamed from: d */
    public Object f23419d;

    /* renamed from: e */
    public Object f23420e;

    /* renamed from: f */
    public Object f23421f;

    /* renamed from: g */
    public /* synthetic */ Object f23422g;

    /* renamed from: h */
    public final /* synthetic */ n0 f23423h;

    /* renamed from: i */
    public int f23424i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(n0 n0Var, Continuation continuation) {
        super(continuation);
        this.f23423h = n0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f23422g = obj;
        this.f23424i |= Integer.MIN_VALUE;
        return this.f23423h.a(null, this);
    }
}
