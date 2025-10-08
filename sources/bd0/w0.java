package bd0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class w0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f14444d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f14445e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f14446f;

    /* renamed from: g, reason: collision with root package name */
    public int f14447g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(y0 y0Var, Continuation continuation) {
        super(continuation);
        this.f14446f = y0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f14445e = obj;
        this.f14447g |= Integer.MIN_VALUE;
        return this.f14446f.a(null, this);
    }
}
