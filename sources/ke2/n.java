package ke2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class n extends vh5.d {

    /* renamed from: d */
    public Object f288889d;

    /* renamed from: e */
    public Object f288890e;

    /* renamed from: f */
    public /* synthetic */ Object f288891f;

    /* renamed from: g */
    public final /* synthetic */ o f288892g;

    /* renamed from: h */
    public int f288893h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, Continuation continuation) {
        super(continuation);
        this.f288892g = oVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f288891f = obj;
        this.f288893h |= Integer.MIN_VALUE;
        return this.f288892g.emit(null, this);
    }
}
