package fl3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class m extends vh5.d {

    /* renamed from: d */
    public Object f231419d;

    /* renamed from: e */
    public Object f231420e;

    /* renamed from: f */
    public Object f231421f;

    /* renamed from: g */
    public /* synthetic */ Object f231422g;

    /* renamed from: h */
    public final /* synthetic */ n f231423h;

    /* renamed from: i */
    public int f231424i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, Continuation continuation) {
        super(continuation);
        this.f231423h = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f231422g = obj;
        this.f231424i |= Integer.MIN_VALUE;
        return this.f231423h.a(null, null, null, null, this);
    }
}
