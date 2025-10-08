package cb1;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class w2 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f21702d;

    /* renamed from: e */
    public final /* synthetic */ z2 f21703e;

    /* renamed from: f */
    public int f21704f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(z2 z2Var, Continuation continuation) {
        super(continuation);
        this.f21703e = z2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f21702d = obj;
        this.f21704f |= Integer.MIN_VALUE;
        return this.f21703e.b(this);
    }
}
