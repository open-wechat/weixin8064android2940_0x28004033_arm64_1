package h1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class t2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f257707d;

    /* renamed from: e, reason: collision with root package name */
    public int f257708e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f257709f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(u2 u2Var, Continuation continuation) {
        super(continuation);
        this.f257709f = u2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f257707d = obj;
        this.f257708e |= Integer.MIN_VALUE;
        return this.f257709f.emit(null, this);
    }
}
