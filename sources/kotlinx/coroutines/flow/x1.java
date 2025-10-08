package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class x1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f293093d;

    /* renamed from: e, reason: collision with root package name */
    public int f293094e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y1 f293095f;

    /* renamed from: g, reason: collision with root package name */
    public Object f293096g;

    /* renamed from: h, reason: collision with root package name */
    public Object f293097h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(y1 y1Var, Continuation continuation) {
        super(continuation);
        this.f293095f = y1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293093d = obj;
        this.f293094e |= Integer.MIN_VALUE;
        return this.f293095f.emit(null, this);
    }
}
