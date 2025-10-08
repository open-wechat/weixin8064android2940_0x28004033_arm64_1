package jq2;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class p extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282165d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282166e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f282167f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f282168g;

    /* renamed from: h, reason: collision with root package name */
    public int f282169h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, Continuation continuation) {
        super(continuation);
        this.f282168g = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282167f = obj;
        this.f282169h |= Integer.MIN_VALUE;
        return q.b(this.f282168g, null, this);
    }
}
