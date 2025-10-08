package m44;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class d extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f302474d;

    /* renamed from: e */
    public final /* synthetic */ e f302475e;

    /* renamed from: f */
    public int f302476f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, Continuation continuation) {
        super(continuation);
        this.f302475e = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f302474d = obj;
        this.f302476f |= Integer.MIN_VALUE;
        return this.f302475e.a(this);
    }
}
