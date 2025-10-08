package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class y extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f293101d;

    /* renamed from: e */
    public final /* synthetic */ z f293102e;

    /* renamed from: f */
    public int f293103f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, Continuation continuation) {
        super(continuation);
        this.f293102e = zVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293101d = obj;
        this.f293103f |= Integer.MIN_VALUE;
        return this.f293102e.emit(null, this);
    }
}
