package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ho extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f430837d;

    /* renamed from: e */
    public final /* synthetic */ ko f430838e;

    /* renamed from: f */
    public int f430839f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho(ko koVar, Continuation continuation) {
        super(continuation);
        this.f430838e = koVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f430837d = obj;
        this.f430839f |= Integer.MIN_VALUE;
        return this.f430838e.l(this);
    }
}
