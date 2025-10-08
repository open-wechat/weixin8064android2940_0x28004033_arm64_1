package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class a2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f292846d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b2 f292847e;

    /* renamed from: f, reason: collision with root package name */
    public int f292848f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(b2 b2Var, Continuation continuation) {
        super(continuation);
        this.f292847e = b2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292846d = obj;
        this.f292848f |= Integer.MIN_VALUE;
        return this.f292847e.emit(null, this);
    }
}
