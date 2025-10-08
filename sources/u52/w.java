package u52;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class w extends vh5.d {

    /* renamed from: d */
    public Object f370140d;

    /* renamed from: e */
    public Object f370141e;

    /* renamed from: f */
    public Object f370142f;

    /* renamed from: g */
    public /* synthetic */ Object f370143g;

    /* renamed from: h */
    public final /* synthetic */ c0 f370144h;

    /* renamed from: i */
    public int f370145i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(c0 c0Var, Continuation continuation) {
        super(continuation);
        this.f370144h = c0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f370143g = obj;
        this.f370145i |= Integer.MIN_VALUE;
        return c0.b(this.f370144h, this);
    }
}
