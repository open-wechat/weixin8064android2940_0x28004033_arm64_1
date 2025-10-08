package my2;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class n extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f307749d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f307750e;

    /* renamed from: f, reason: collision with root package name */
    public int f307751f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, Continuation continuation) {
        super(continuation);
        this.f307750e = oVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f307749d = obj;
        this.f307751f |= Integer.MIN_VALUE;
        return this.f307750e.b(null, 0, false, this);
    }
}
