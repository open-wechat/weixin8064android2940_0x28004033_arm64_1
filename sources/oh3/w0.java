package oh3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class w0 extends vh5.d {

    /* renamed from: d */
    public Object f319859d;

    /* renamed from: e */
    public long f319860e;

    /* renamed from: f */
    public /* synthetic */ Object f319861f;

    /* renamed from: g */
    public final /* synthetic */ y0 f319862g;

    /* renamed from: h */
    public int f319863h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(y0 y0Var, Continuation continuation) {
        super(continuation);
        this.f319862g = y0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f319861f = obj;
        this.f319863h |= Integer.MIN_VALUE;
        return this.f319862g.P3(null, this);
    }
}
