package gt0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class o extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f255679d;

    /* renamed from: e */
    public int f255680e;

    /* renamed from: f */
    public final /* synthetic */ p f255681f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, Continuation continuation) {
        super(continuation);
        this.f255681f = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f255679d = obj;
        this.f255680e |= Integer.MIN_VALUE;
        return this.f255681f.emit(null, this);
    }
}
