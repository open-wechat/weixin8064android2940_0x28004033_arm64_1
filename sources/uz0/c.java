package uz0;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class c extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f376960d;

    /* renamed from: e, reason: collision with root package name */
    public Object f376961e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f376962f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f376963g;

    /* renamed from: h, reason: collision with root package name */
    public int f376964h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Continuation continuation) {
        super(continuation);
        this.f376963g = dVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f376962f = obj;
        this.f376964h |= Integer.MIN_VALUE;
        return this.f376963g.a(null, null, null, null, this);
    }
}
