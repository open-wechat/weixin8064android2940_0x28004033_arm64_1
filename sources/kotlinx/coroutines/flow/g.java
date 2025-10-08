package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f292910d;

    /* renamed from: e */
    public final /* synthetic */ h f292911e;

    /* renamed from: f */
    public int f292912f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Continuation continuation) {
        super(continuation);
        this.f292911e = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292910d = obj;
        this.f292912f |= Integer.MIN_VALUE;
        return this.f292911e.emit(null, this);
    }
}
