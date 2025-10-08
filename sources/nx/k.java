package nx;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class k extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f314963d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f314964e;

    /* renamed from: f, reason: collision with root package name */
    public int f314965f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, Continuation continuation) {
        super(continuation);
        this.f314964e = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f314963d = obj;
        this.f314965f |= Integer.MIN_VALUE;
        return this.f314964e.Ta(null, 0, false, this);
    }
}
