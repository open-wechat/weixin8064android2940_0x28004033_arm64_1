package js0;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class s7 extends vh5.d {

    /* renamed from: d */
    public Object f283721d;

    /* renamed from: e */
    public /* synthetic */ Object f283722e;

    /* renamed from: f */
    public final /* synthetic */ g8 f283723f;

    /* renamed from: g */
    public int f283724g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(g8 g8Var, Continuation continuation) {
        super(continuation);
        this.f283723f = g8Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f283722e = obj;
        this.f283724g |= Integer.MIN_VALUE;
        return this.f283723f.aa(null, this);
    }
}
