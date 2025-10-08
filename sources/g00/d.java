package g00;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class d extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f234489d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f234490e;

    /* renamed from: f, reason: collision with root package name */
    public int f234491f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, Continuation continuation) {
        super(continuation);
        this.f234490e = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f234489d = obj;
        this.f234491f |= Integer.MIN_VALUE;
        return this.f234490e.i(null, this);
    }
}
