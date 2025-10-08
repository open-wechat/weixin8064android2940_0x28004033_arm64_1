package wf1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f391557d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f391558e;

    /* renamed from: f, reason: collision with root package name */
    public int f391559f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p pVar, Continuation continuation) {
        super(continuation);
        this.f391558e = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f391557d = obj;
        this.f391559f |= Integer.MIN_VALUE;
        return this.f391558e.Ma(null, this);
    }
}
