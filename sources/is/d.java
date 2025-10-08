package is;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class d extends vh5.d {

    /* renamed from: d */
    public Object f272243d;

    /* renamed from: e */
    public /* synthetic */ Object f272244e;

    /* renamed from: f */
    public final /* synthetic */ f f272245f;

    /* renamed from: g */
    public int f272246g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, Continuation continuation) {
        super(continuation);
        this.f272245f = fVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f272244e = obj;
        this.f272246g |= Integer.MIN_VALUE;
        return this.f272245f.I3(null, this);
    }
}
