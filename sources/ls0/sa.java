package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class sa extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f299996d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vb f299997e;

    /* renamed from: f, reason: collision with root package name */
    public int f299998f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa(vb vbVar, Continuation continuation) {
        super(continuation);
        this.f299997e = vbVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299996d = obj;
        this.f299998f |= Integer.MIN_VALUE;
        return this.f299997e.n0(this);
    }
}
