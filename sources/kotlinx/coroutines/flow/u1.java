package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class u1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f293066d;

    /* renamed from: e, reason: collision with root package name */
    public int f293067e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v1 f293068f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(v1 v1Var, Continuation continuation) {
        super(continuation);
        this.f293068f = v1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293066d = obj;
        this.f293067e |= Integer.MIN_VALUE;
        return this.f293068f.emit(null, this);
    }
}
