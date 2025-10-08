package ei2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class i extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f221553d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f221554e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f221555f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f221556g;

    /* renamed from: h, reason: collision with root package name */
    public int f221557h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p pVar, Continuation continuation) {
        super(continuation);
        this.f221556g = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f221555f = obj;
        this.f221557h |= Integer.MIN_VALUE;
        return p.D3(this.f221556g, false, this);
    }
}
