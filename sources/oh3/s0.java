package oh3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class s0 extends vh5.d {

    /* renamed from: d */
    public Object f319813d;

    /* renamed from: e */
    public Object f319814e;

    /* renamed from: f */
    public Object f319815f;

    /* renamed from: g */
    public Object f319816g;

    /* renamed from: h */
    public Object f319817h;

    /* renamed from: i */
    public Object f319818i;

    /* renamed from: m */
    public /* synthetic */ Object f319819m;

    /* renamed from: n */
    public final /* synthetic */ y0 f319820n;

    /* renamed from: o */
    public int f319821o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(y0 y0Var, Continuation continuation) {
        super(continuation);
        this.f319820n = y0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f319819m = obj;
        this.f319821o |= Integer.MIN_VALUE;
        return this.f319820n.J3(null, null, null, this);
    }
}
