package nc4;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class l extends vh5.d {

    /* renamed from: d */
    public Object f309962d;

    /* renamed from: e */
    public /* synthetic */ Object f309963e;

    /* renamed from: f */
    public final /* synthetic */ o f309964f;

    /* renamed from: g */
    public int f309965g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o oVar, Continuation continuation) {
        super(continuation);
        this.f309964f = oVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f309963e = obj;
        this.f309965g |= Integer.MIN_VALUE;
        return this.f309964f.f(this);
    }
}
