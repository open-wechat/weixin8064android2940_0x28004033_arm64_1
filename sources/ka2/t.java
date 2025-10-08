package ka2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class t extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f287983d;

    /* renamed from: e, reason: collision with root package name */
    public Object f287984e;

    /* renamed from: f, reason: collision with root package name */
    public Object f287985f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f287986g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f287987h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ w f287988i;

    /* renamed from: m, reason: collision with root package name */
    public int f287989m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(w wVar, Continuation continuation) {
        super(continuation);
        this.f287988i = wVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f287987h = obj;
        this.f287989m |= Integer.MIN_VALUE;
        return this.f287988i.H1(null, false, this);
    }
}
