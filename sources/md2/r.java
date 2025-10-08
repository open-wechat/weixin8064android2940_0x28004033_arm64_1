package md2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f304169d;

    /* renamed from: e, reason: collision with root package name */
    public Object f304170e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f304171f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w f304172g;

    /* renamed from: h, reason: collision with root package name */
    public int f304173h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(w wVar, Continuation continuation) {
        super(continuation);
        this.f304172g = wVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f304171f = obj;
        this.f304173h |= Integer.MIN_VALUE;
        return this.f304172g.j(null, null, 0L, null, 0, false, this);
    }
}
