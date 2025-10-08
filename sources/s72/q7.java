package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class q7 extends vh5.d {

    /* renamed from: d */
    public Object f353261d;

    /* renamed from: e */
    public Object f353262e;

    /* renamed from: f */
    public Object f353263f;

    /* renamed from: g */
    public /* synthetic */ Object f353264g;

    /* renamed from: h */
    public final /* synthetic */ z7 f353265h;

    /* renamed from: i */
    public int f353266i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f353265h = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f353264g = obj;
        this.f353266i |= Integer.MIN_VALUE;
        return z7.O3(this.f353265h, this);
    }
}
