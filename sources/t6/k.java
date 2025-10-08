package t6;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class k extends vh5.d {

    /* renamed from: d */
    public Object f361695d;

    /* renamed from: e */
    public Object f361696e;

    /* renamed from: f */
    public /* synthetic */ Object f361697f;

    /* renamed from: g */
    public final /* synthetic */ l f361698g;

    /* renamed from: h */
    public int f361699h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, Continuation continuation) {
        super(continuation);
        this.f361698g = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f361697f = obj;
        this.f361699h |= Integer.MIN_VALUE;
        return this.f361698g.e(null, this);
    }
}
