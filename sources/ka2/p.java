package ka2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class p extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f287970d;

    /* renamed from: e, reason: collision with root package name */
    public Object f287971e;

    /* renamed from: f, reason: collision with root package name */
    public Object f287972f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f287973g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f287974h;

    /* renamed from: i, reason: collision with root package name */
    public int f287975i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(w wVar, Continuation continuation) {
        super(continuation);
        this.f287974h = wVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f287973g = obj;
        this.f287975i |= Integer.MIN_VALUE;
        return this.f287974h.G1(null, this);
    }
}
