package ha4;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class t extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f260351d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f260352e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f260353f;

    /* renamed from: g, reason: collision with root package name */
    public int f260354g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, Continuation continuation) {
        super(continuation);
        this.f260353f = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f260352e = obj;
        this.f260354g |= Integer.MIN_VALUE;
        return u.b(this.f260353f, this);
    }
}
