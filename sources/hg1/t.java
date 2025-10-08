package hg1;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class t extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f261435d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f261436e;

    /* renamed from: f, reason: collision with root package name */
    public int f261437f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(z zVar, Continuation continuation) {
        super(continuation);
        this.f261436e = zVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f261435d = obj;
        this.f261437f |= Integer.MIN_VALUE;
        return this.f261436e.e(null, this);
    }
}
