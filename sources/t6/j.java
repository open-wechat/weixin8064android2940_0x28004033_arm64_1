package t6;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j extends vh5.d {

    /* renamed from: d */
    public Object f361690d;

    /* renamed from: e */
    public Object f361691e;

    /* renamed from: f */
    public /* synthetic */ Object f361692f;

    /* renamed from: g */
    public final /* synthetic */ l f361693g;

    /* renamed from: h */
    public int f361694h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, Continuation continuation) {
        super(continuation);
        this.f361693g = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f361692f = obj;
        this.f361694h |= Integer.MIN_VALUE;
        return this.f361693g.b(null, this);
    }
}
