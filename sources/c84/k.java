package c84;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class k extends vh5.d {

    /* renamed from: d */
    public Object f20872d;

    /* renamed from: e */
    public /* synthetic */ Object f20873e;

    /* renamed from: f */
    public final /* synthetic */ r f20874f;

    /* renamed from: g */
    public int f20875g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r rVar, Continuation continuation) {
        super(continuation);
        this.f20874f = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f20873e = obj;
        this.f20875g |= Integer.MIN_VALUE;
        return r.e(this.f20874f, 0L, null, null, this);
    }
}
