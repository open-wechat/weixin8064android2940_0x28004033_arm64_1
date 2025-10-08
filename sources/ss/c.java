package ss;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class c extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f358412d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f358413e;

    /* renamed from: f, reason: collision with root package name */
    public int f358414f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar, Continuation continuation) {
        super(continuation);
        this.f358413e = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f358412d = obj;
        this.f358414f |= Integer.MIN_VALUE;
        return this.f358413e.i(null, null, this);
    }
}
