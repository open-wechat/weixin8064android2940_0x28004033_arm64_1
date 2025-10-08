package wf1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class o extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f391574d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f391575e;

    /* renamed from: f, reason: collision with root package name */
    public int f391576f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, Continuation continuation) {
        super(continuation);
        this.f391575e = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f391574d = obj;
        this.f391576f |= Integer.MIN_VALUE;
        return this.f391575e.cb(null, null, 0.0f, null, this);
    }
}
