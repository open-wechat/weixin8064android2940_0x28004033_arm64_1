package r82;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class e extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f343158d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f343159e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f343160f;

    /* renamed from: g, reason: collision with root package name */
    public int f343161g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(q qVar, Continuation continuation) {
        super(continuation);
        this.f343160f = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f343159e = obj;
        this.f343161g |= Integer.MIN_VALUE;
        return q.N3(this.f343160f, this);
    }
}
