package hi3;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f261940d;

    /* renamed from: e */
    public final /* synthetic */ k f261941e;

    /* renamed from: f */
    public int f261942f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, Continuation continuation) {
        super(continuation);
        this.f261941e = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f261940d = obj;
        this.f261942f |= Integer.MIN_VALUE;
        return k.a(this.f261941e, this);
    }
}
