package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class o0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f292991d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f292992e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p0 f292993f;

    /* renamed from: g, reason: collision with root package name */
    public int f292994g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(p0 p0Var, Continuation continuation) {
        super(continuation);
        this.f292993f = p0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292992e = obj;
        this.f292994g |= Integer.MIN_VALUE;
        return this.f292993f.emit(null, this);
    }
}
