package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class o2 extends vh5.d {

    /* renamed from: d */
    public Object f293000d;

    /* renamed from: e */
    public Object f293001e;

    /* renamed from: f */
    public Object f293002f;

    /* renamed from: g */
    public Object f293003g;

    /* renamed from: h */
    public /* synthetic */ Object f293004h;

    /* renamed from: i */
    public final /* synthetic */ p2 f293005i;

    /* renamed from: m */
    public int f293006m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(p2 p2Var, Continuation continuation) {
        super(continuation);
        this.f293005i = p2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293004h = obj;
        this.f293006m |= Integer.MIN_VALUE;
        return p2.k(this.f293005i, null, this);
    }
}
