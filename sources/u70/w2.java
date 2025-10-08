package u70;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class w2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f370683d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f370684e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z2 f370685f;

    /* renamed from: g, reason: collision with root package name */
    public int f370686g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(z2 z2Var, Continuation continuation) {
        super(continuation);
        this.f370685f = z2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f370684e = obj;
        this.f370686g |= Integer.MIN_VALUE;
        return this.f370685f.h(this);
    }
}
