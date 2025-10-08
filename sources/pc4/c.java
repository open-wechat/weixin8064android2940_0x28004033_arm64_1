package pc4;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class c extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f326552d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f326553e;

    /* renamed from: f, reason: collision with root package name */
    public int f326554f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, Continuation continuation) {
        super(continuation);
        this.f326553e = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f326552d = obj;
        this.f326554f |= Integer.MIN_VALUE;
        return this.f326553e.a(null, this);
    }
}
