package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class c1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f292867d;

    /* renamed from: e, reason: collision with root package name */
    public int f292868e;

    /* renamed from: f, reason: collision with root package name */
    public Object f292869f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d1 f292870g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(d1 d1Var, Continuation continuation) {
        super(continuation);
        this.f292870g = d1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292867d = obj;
        this.f292868e |= Integer.MIN_VALUE;
        return this.f292870g.emit(null, this);
    }
}
