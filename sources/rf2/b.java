package rf2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f344908d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f344909e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f344910f;

    /* renamed from: g, reason: collision with root package name */
    public int f344911g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar, Continuation continuation) {
        super(continuation);
        this.f344910f = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f344909e = obj;
        this.f344911g |= Integer.MIN_VALUE;
        return e.a(this.f344910f, null, this);
    }
}
