package h1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m2 extends vh5.d {

    /* renamed from: d */
    public Object f257580d;

    /* renamed from: e */
    public Object f257581e;

    /* renamed from: f */
    public /* synthetic */ Object f257582f;

    /* renamed from: g */
    public final /* synthetic */ n2 f257583g;

    /* renamed from: h */
    public int f257584h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(n2 n2Var, Continuation continuation) {
        super(continuation);
        this.f257583g = n2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f257582f = obj;
        this.f257584h |= Integer.MIN_VALUE;
        return this.f257583g.emit(null, this);
    }
}
