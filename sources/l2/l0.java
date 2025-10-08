package l2;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f295203d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f295204e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o0 f295205f;

    /* renamed from: g, reason: collision with root package name */
    public int f295206g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(o0 o0Var, Continuation continuation) {
        super(continuation);
        this.f295205f = o0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f295204e = obj;
        this.f295206g |= Integer.MIN_VALUE;
        return this.f295205f.g(0L, null, this);
    }
}
