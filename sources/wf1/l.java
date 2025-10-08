package wf1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f391563d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f391564e;

    /* renamed from: f, reason: collision with root package name */
    public int f391565f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, Continuation continuation) {
        super(continuation);
        this.f391564e = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f391563d = obj;
        this.f391565f |= Integer.MIN_VALUE;
        return this.f391564e.Ra(null, null, 0.0f, null, this);
    }
}
