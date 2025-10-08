package t6;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class p extends vh5.d {

    /* renamed from: d */
    public Object f361716d;

    /* renamed from: e */
    public Object f361717e;

    /* renamed from: f */
    public Object f361718f;

    /* renamed from: g */
    public Object f361719g;

    /* renamed from: h */
    public /* synthetic */ Object f361720h;

    /* renamed from: i */
    public final /* synthetic */ q f361721i;

    /* renamed from: m */
    public int f361722m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, Continuation continuation) {
        super(continuation);
        this.f361721i = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f361720h = obj;
        this.f361722m |= Integer.MIN_VALUE;
        return this.f361721i.e(null, this);
    }
}
