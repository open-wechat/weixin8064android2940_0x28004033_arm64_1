package hg1;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class k extends vh5.d {

    /* renamed from: d */
    public int f261377d;

    /* renamed from: e */
    public Object f261378e;

    /* renamed from: f */
    public /* synthetic */ Object f261379f;

    /* renamed from: g */
    public final /* synthetic */ z f261380g;

    /* renamed from: h */
    public int f261381h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(z zVar, Continuation continuation) {
        super(continuation);
        this.f261380g = zVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f261379f = obj;
        this.f261381h |= Integer.MIN_VALUE;
        return this.f261380g.a(0, null, null, null, null, this);
    }
}
