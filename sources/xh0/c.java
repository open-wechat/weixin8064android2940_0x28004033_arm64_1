package xh0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class c extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f423602d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f423603e;

    /* renamed from: f, reason: collision with root package name */
    public int f423604f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(t tVar, Continuation continuation) {
        super(continuation);
        this.f423603e = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f423602d = obj;
        this.f423604f |= Integer.MIN_VALUE;
        t.b(this.f423603e, null, this);
        return uh5.a.f373049d;
    }
}
