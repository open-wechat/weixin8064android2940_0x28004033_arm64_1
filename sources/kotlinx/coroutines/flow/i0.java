package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class i0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f292934d;

    /* renamed from: e */
    public int f292935e;

    /* renamed from: f */
    public final /* synthetic */ j0 f292936f;

    /* renamed from: g */
    public Object f292937g;

    /* renamed from: h */
    public Object f292938h;

    /* renamed from: i */
    public Object f292939i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(j0 j0Var, Continuation continuation) {
        super(continuation);
        this.f292936f = j0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292934d = obj;
        this.f292935e |= Integer.MIN_VALUE;
        return this.f292936f.a(null, this);
    }
}
