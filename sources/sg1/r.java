package sg1;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class r extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f355925d;

    /* renamed from: e */
    public final /* synthetic */ t f355926e;

    /* renamed from: f */
    public int f355927f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar, Continuation continuation) {
        super(continuation);
        this.f355926e = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f355925d = obj;
        this.f355927f |= Integer.MIN_VALUE;
        return this.f355926e.ga(this);
    }
}
