package ha4;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class l extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f260321d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f260322e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f260323f;

    /* renamed from: g, reason: collision with root package name */
    public int f260324g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(u uVar, Continuation continuation) {
        super(continuation);
        this.f260323f = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f260322e = obj;
        this.f260324g |= Integer.MIN_VALUE;
        return this.f260323f.g(null, 0, this);
    }
}
