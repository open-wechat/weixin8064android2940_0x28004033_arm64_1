package md2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f304073d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k4 f304074e;

    /* renamed from: f, reason: collision with root package name */
    public int f304075f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(k4 k4Var, Continuation continuation) {
        super(continuation);
        this.f304074e = k4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f304073d = obj;
        this.f304075f |= Integer.MIN_VALUE;
        return this.f304074e.t2(null, null, this);
    }
}
