package ox0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class m0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f322915d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f322916e;

    /* renamed from: f, reason: collision with root package name */
    public int f322917f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(c1 c1Var, Continuation continuation) {
        super(continuation);
        this.f322916e = c1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f322915d = obj;
        this.f322917f |= Integer.MIN_VALUE;
        return c1.a(this.f322916e, this);
    }
}
