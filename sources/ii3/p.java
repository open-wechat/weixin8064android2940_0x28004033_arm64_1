package ii3;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f270391d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f270392e;

    /* renamed from: f, reason: collision with root package name */
    public int f270393f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, Continuation continuation) {
        super(continuation);
        this.f270392e = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f270391d = obj;
        this.f270393f |= Integer.MIN_VALUE;
        return this.f270392e.f(this);
    }
}
