package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class sk extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f431713d;

    /* renamed from: e, reason: collision with root package name */
    public Object f431714e;

    /* renamed from: f, reason: collision with root package name */
    public Object f431715f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f431716g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ wk f431717h;

    /* renamed from: i, reason: collision with root package name */
    public int f431718i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk(wk wkVar, Continuation continuation) {
        super(continuation);
        this.f431717h = wkVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f431716g = obj;
        this.f431718i |= Integer.MIN_VALUE;
        return this.f431717h.P3(null, null, false, false, null, this);
    }
}
