package xr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f427198d;

    /* renamed from: e */
    public final /* synthetic */ e f427199e;

    /* renamed from: f */
    public int f427200f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar, Continuation continuation) {
        super(continuation);
        this.f427199e = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f427198d = obj;
        this.f427200f |= Integer.MIN_VALUE;
        return this.f427199e.h(null, null, 0, this);
    }
}
