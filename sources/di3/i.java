package di3;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f211736d;

    /* renamed from: e */
    public final /* synthetic */ j f211737e;

    /* renamed from: f */
    public int f211738f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, Continuation continuation) {
        super(continuation);
        this.f211737e = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f211736d = obj;
        this.f211738f |= Integer.MIN_VALUE;
        return this.f211737e.d(0, this);
    }
}
