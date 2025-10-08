package xr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f427201d;

    /* renamed from: e */
    public final /* synthetic */ e f427202e;

    /* renamed from: f */
    public int f427203f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, Continuation continuation) {
        super(continuation);
        this.f427202e = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f427201d = obj;
        this.f427203f |= Integer.MIN_VALUE;
        return this.f427202e.g(null, this);
    }
}
