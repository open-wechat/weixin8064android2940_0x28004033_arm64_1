package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u9 extends vh5.d {

    /* renamed from: d */
    public Object f348389d;

    /* renamed from: e */
    public Object f348390e;

    /* renamed from: f */
    public Object f348391f;

    /* renamed from: g */
    public /* synthetic */ Object f348392g;

    /* renamed from: h */
    public final /* synthetic */ la f348393h;

    /* renamed from: i */
    public int f348394i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9(la laVar, Continuation continuation) {
        super(continuation);
        this.f348393h = laVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f348392g = obj;
        this.f348394i |= Integer.MIN_VALUE;
        return la.P3(this.f348393h, null, this);
    }
}
