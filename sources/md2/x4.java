package md2;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class x4 extends vh5.d {

    /* renamed from: d */
    public boolean f304290d;

    /* renamed from: e */
    public Object f304291e;

    /* renamed from: f */
    public /* synthetic */ Object f304292f;

    /* renamed from: g */
    public final /* synthetic */ y4 f304293g;

    /* renamed from: h */
    public int f304294h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(y4 y4Var, Continuation continuation) {
        super(continuation);
        this.f304293g = y4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f304292f = obj;
        this.f304294h |= Integer.MIN_VALUE;
        return this.f304293g.d(null, null, false, this);
    }
}
