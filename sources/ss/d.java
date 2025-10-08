package ss;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class d extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f358415d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f358416e;

    /* renamed from: f, reason: collision with root package name */
    public int f358417f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, Continuation continuation) {
        super(continuation);
        this.f358416e = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f358415d = obj;
        this.f358417f |= Integer.MIN_VALUE;
        return this.f358416e.j(null, null, this);
    }
}
