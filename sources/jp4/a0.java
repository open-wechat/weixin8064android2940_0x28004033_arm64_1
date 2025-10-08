package jp4;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class a0 extends vh5.d {

    /* renamed from: d */
    public Object f281828d;

    /* renamed from: e */
    public Object f281829e;

    /* renamed from: f */
    public /* synthetic */ Object f281830f;

    /* renamed from: g */
    public final /* synthetic */ c0 f281831g;

    /* renamed from: h */
    public int f281832h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(c0 c0Var, Continuation continuation) {
        super(continuation);
        this.f281831g = c0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f281830f = obj;
        this.f281832h |= Integer.MIN_VALUE;
        return this.f281831g.i(null, null, this);
    }
}
