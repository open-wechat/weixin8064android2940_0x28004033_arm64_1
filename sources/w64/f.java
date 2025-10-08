package w64;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public Object f389404d;

    /* renamed from: e */
    public long f389405e;

    /* renamed from: f */
    public /* synthetic */ Object f389406f;

    /* renamed from: g */
    public final /* synthetic */ g f389407g;

    /* renamed from: h */
    public int f389408h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Continuation continuation) {
        super(continuation);
        this.f389407g = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f389406f = obj;
        this.f389408h |= Integer.MIN_VALUE;
        return this.f389407g.f(this);
    }
}
