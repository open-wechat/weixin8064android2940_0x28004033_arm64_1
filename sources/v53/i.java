package v53;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public Object f378798d;

    /* renamed from: e */
    public /* synthetic */ Object f378799e;

    /* renamed from: f */
    public final /* synthetic */ p f378800f;

    /* renamed from: g */
    public int f378801g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p pVar, Continuation continuation) {
        super(continuation);
        this.f378800f = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f378799e = obj;
        this.f378801g |= Integer.MIN_VALUE;
        return this.f378800f.c(null, this);
    }
}
