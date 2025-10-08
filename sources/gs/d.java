package gs;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class d extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f255540d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f255541e;

    /* renamed from: f, reason: collision with root package name */
    public int f255542f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, Continuation continuation) {
        super(continuation);
        this.f255541e = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f255540d = obj;
        this.f255542f |= Integer.MIN_VALUE;
        return this.f255541e.Ca(null, null, this);
    }
}
