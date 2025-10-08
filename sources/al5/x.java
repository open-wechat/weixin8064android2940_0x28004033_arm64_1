package al5;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class x extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f4268d;

    /* renamed from: e */
    public final /* synthetic */ y f4269e;

    /* renamed from: f */
    public int f4270f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar, Continuation continuation) {
        super(continuation);
        this.f4269e = yVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f4268d = obj;
        this.f4270f |= Integer.MIN_VALUE;
        return this.f4269e.emit(null, this);
    }
}
