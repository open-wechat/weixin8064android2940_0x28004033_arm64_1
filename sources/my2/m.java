package my2;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class m extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f307746d;

    /* renamed from: e */
    public final /* synthetic */ o f307747e;

    /* renamed from: f */
    public int f307748f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, Continuation continuation) {
        super(continuation);
        this.f307747e = oVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f307746d = obj;
        this.f307748f |= Integer.MIN_VALUE;
        return this.f307747e.a(null, 0, this);
    }
}
