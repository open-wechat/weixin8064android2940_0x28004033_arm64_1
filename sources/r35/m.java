package r35;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class m extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f341862d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f341863e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f341864f;

    /* renamed from: g, reason: collision with root package name */
    public int f341865g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, Continuation continuation) {
        super(continuation);
        this.f341864f = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f341863e = obj;
        this.f341865g |= Integer.MIN_VALUE;
        return this.f341864f.c(null, null, null, null, this);
    }
}
