package wf1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class k extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f391560d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f391561e;

    /* renamed from: f, reason: collision with root package name */
    public int f391562f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p pVar, Continuation continuation) {
        super(continuation);
        this.f391561e = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f391560d = obj;
        this.f391562f |= Integer.MIN_VALUE;
        return this.f391561e.Pa(null, null, 0.0f, this);
    }
}
