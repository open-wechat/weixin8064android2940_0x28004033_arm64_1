package gt0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class i extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f255670d;

    /* renamed from: e, reason: collision with root package name */
    public int f255671e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f255672f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, Continuation continuation) {
        super(continuation);
        this.f255672f = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f255670d = obj;
        this.f255671e |= Integer.MIN_VALUE;
        return this.f255672f.emit(null, this);
    }
}
