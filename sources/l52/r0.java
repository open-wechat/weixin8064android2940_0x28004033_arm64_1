package l52;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class r0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f295970d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f295971e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p1 f295972f;

    /* renamed from: g, reason: collision with root package name */
    public int f295973g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(p1 p1Var, Continuation continuation) {
        super(continuation);
        this.f295972f = p1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f295971e = obj;
        this.f295973g |= Integer.MIN_VALUE;
        return this.f295972f.A2(false, false, false, null, false, this);
    }
}
