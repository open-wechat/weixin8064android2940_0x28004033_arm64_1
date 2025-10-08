package ka2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class a extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f287939d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f287940e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f287941f;

    /* renamed from: g, reason: collision with root package name */
    public int f287942g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(w wVar, Continuation continuation) {
        super(continuation);
        this.f287941f = wVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f287940e = obj;
        this.f287942g |= Integer.MIN_VALUE;
        return this.f287941f.M(null, this);
    }
}
