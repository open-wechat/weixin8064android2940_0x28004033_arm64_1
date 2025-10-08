package xl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class j extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f424616d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f424617e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f424618f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f424619g;

    /* renamed from: h, reason: collision with root package name */
    public int f424620h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(s sVar, Continuation continuation) {
        super(continuation);
        this.f424619g = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f424618f = obj;
        this.f424620h |= Integer.MIN_VALUE;
        return this.f424619g.L(false, this);
    }
}
