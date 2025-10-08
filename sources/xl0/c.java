package xl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public Object f424599d;

    /* renamed from: e */
    public Object f424600e;

    /* renamed from: f */
    public /* synthetic */ Object f424601f;

    /* renamed from: g */
    public final /* synthetic */ s f424602g;

    /* renamed from: h */
    public int f424603h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(s sVar, Continuation continuation) {
        super(continuation);
        this.f424602g = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f424601f = obj;
        this.f424603h |= Integer.MIN_VALUE;
        return s.I(this.f424602g, this);
    }
}
