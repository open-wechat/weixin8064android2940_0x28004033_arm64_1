package xd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b0 extends vh5.d {

    /* renamed from: d */
    public Object f422633d;

    /* renamed from: e */
    public /* synthetic */ Object f422634e;

    /* renamed from: f */
    public final /* synthetic */ f0 f422635f;

    /* renamed from: g */
    public int f422636g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(f0 f0Var, Continuation continuation) {
        super(continuation);
        this.f422635f = f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f422634e = obj;
        this.f422636g |= Integer.MIN_VALUE;
        return f0.b(this.f422635f, this);
    }
}
