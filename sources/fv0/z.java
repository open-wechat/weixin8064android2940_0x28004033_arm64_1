package fv0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class z extends vh5.d {

    /* renamed from: d */
    public Object f233802d;

    /* renamed from: e */
    public /* synthetic */ Object f233803e;

    /* renamed from: f */
    public final /* synthetic */ b0 f233804f;

    /* renamed from: g */
    public int f233805g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(b0 b0Var, Continuation continuation) {
        super(continuation);
        this.f233804f = b0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f233803e = obj;
        this.f233805g |= Integer.MIN_VALUE;
        return b0.Ca(this.f233804f, this);
    }
}
