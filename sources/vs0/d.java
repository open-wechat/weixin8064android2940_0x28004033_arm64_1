package vs0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class d extends vh5.d {

    /* renamed from: d */
    public Object f385719d;

    /* renamed from: e */
    public /* synthetic */ Object f385720e;

    /* renamed from: f */
    public final /* synthetic */ f f385721f;

    /* renamed from: g */
    public int f385722g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, Continuation continuation) {
        super(continuation);
        this.f385721f = fVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f385720e = obj;
        this.f385722g |= Integer.MIN_VALUE;
        return this.f385721f.a(null, 0.0f, this);
    }
}
