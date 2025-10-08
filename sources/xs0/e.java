package xs0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e extends vh5.d {

    /* renamed from: d */
    public Object f427343d;

    /* renamed from: e */
    public /* synthetic */ Object f427344e;

    /* renamed from: f */
    public final /* synthetic */ b2 f427345f;

    /* renamed from: g */
    public int f427346g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(b2 b2Var, Continuation continuation) {
        super(continuation);
        this.f427345f = b2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f427344e = obj;
        this.f427346g |= Integer.MIN_VALUE;
        return this.f427345f.I3(this);
    }
}
