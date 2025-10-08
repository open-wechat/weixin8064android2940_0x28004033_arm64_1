package m52;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class h extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f302693d;

    /* renamed from: e, reason: collision with root package name */
    public Object f302694e;

    /* renamed from: f, reason: collision with root package name */
    public Object f302695f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f302696g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f302697h;

    /* renamed from: i, reason: collision with root package name */
    public int f302698i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, Continuation continuation) {
        super(continuation);
        this.f302697h = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f302696g = obj;
        this.f302698i |= Integer.MIN_VALUE;
        return this.f302697h.c(null, null, this);
    }
}
