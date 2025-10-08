package wi3;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class d extends vh5.d {

    /* renamed from: d */
    public Object f392226d;

    /* renamed from: e */
    public /* synthetic */ Object f392227e;

    /* renamed from: f */
    public final /* synthetic */ l f392228f;

    /* renamed from: g */
    public int f392229g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(l lVar, Continuation continuation) {
        super(continuation);
        this.f392228f = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f392227e = obj;
        this.f392229g |= Integer.MIN_VALUE;
        return this.f392228f.f(this);
    }
}
