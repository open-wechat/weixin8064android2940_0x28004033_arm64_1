package xl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class r extends vh5.d {

    /* renamed from: d */
    public Object f424640d;

    /* renamed from: e */
    public /* synthetic */ Object f424641e;

    /* renamed from: f */
    public final /* synthetic */ s f424642f;

    /* renamed from: g */
    public int f424643g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, Continuation continuation) {
        super(continuation);
        this.f424642f = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f424641e = obj;
        this.f424643g |= Integer.MIN_VALUE;
        return this.f424642f.r(this);
    }
}
