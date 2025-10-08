package pi3;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class a1 extends vh5.d {

    /* renamed from: d */
    public Object f327526d;

    /* renamed from: e */
    public Object f327527e;

    /* renamed from: f */
    public /* synthetic */ Object f327528f;

    /* renamed from: g */
    public final /* synthetic */ b1 f327529g;

    /* renamed from: h */
    public int f327530h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(b1 b1Var, Continuation continuation) {
        super(continuation);
        this.f327529g = b1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f327528f = obj;
        this.f327530h |= Integer.MIN_VALUE;
        return this.f327529g.emit(null, this);
    }
}
