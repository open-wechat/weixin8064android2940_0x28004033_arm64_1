package xl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class l extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f424626d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f424627e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f424628f;

    /* renamed from: g, reason: collision with root package name */
    public int f424629g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(s sVar, Continuation continuation) {
        super(continuation);
        this.f424628f = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f424627e = obj;
        this.f424629g |= Integer.MIN_VALUE;
        return this.f424628f.M(0, 0, this);
    }
}
