package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class m extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f292963d;

    /* renamed from: e, reason: collision with root package name */
    public int f292964e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f292965f;

    /* renamed from: g, reason: collision with root package name */
    public Object f292966g;

    /* renamed from: h, reason: collision with root package name */
    public Object f292967h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, Continuation continuation) {
        super(continuation);
        this.f292965f = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292963d = obj;
        this.f292964e |= Integer.MIN_VALUE;
        return this.f292965f.a(null, this);
    }
}
