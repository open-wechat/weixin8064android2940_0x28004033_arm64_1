package st1;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class d extends vh5.d {

    /* renamed from: d */
    public Object f358860d;

    /* renamed from: e */
    public Object f358861e;

    /* renamed from: f */
    public /* synthetic */ Object f358862f;

    /* renamed from: g */
    public final /* synthetic */ i f358863g;

    /* renamed from: h */
    public int f358864h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar, Continuation continuation) {
        super(continuation);
        this.f358863g = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f358862f = obj;
        this.f358864h |= Integer.MIN_VALUE;
        return this.f358863g.b(this);
    }
}
