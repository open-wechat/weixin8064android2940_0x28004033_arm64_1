package a5;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f1059d;

    /* renamed from: e */
    public int f1060e;

    /* renamed from: f */
    public final /* synthetic */ k0 f1061f;

    /* renamed from: g */
    public Object f1062g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(k0 k0Var, Continuation continuation) {
        super(continuation);
        this.f1061f = k0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f1059d = obj;
        this.f1060e |= Integer.MIN_VALUE;
        return this.f1061f.b(this);
    }
}
