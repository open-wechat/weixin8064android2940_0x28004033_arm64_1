package xr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f427204d;

    /* renamed from: e */
    public final /* synthetic */ e f427205e;

    /* renamed from: f */
    public int f427206f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, Continuation continuation) {
        super(continuation);
        this.f427205e = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f427204d = obj;
        this.f427206f |= Integer.MIN_VALUE;
        return this.f427205e.i(null, this);
    }
}
