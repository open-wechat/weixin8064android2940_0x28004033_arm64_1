package so1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class h extends vh5.d {

    /* renamed from: d */
    public Object f357699d;

    /* renamed from: e */
    public /* synthetic */ Object f357700e;

    /* renamed from: f */
    public final /* synthetic */ k f357701f;

    /* renamed from: g */
    public int f357702g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, Continuation continuation) {
        super(continuation);
        this.f357701f = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f357700e = obj;
        this.f357702g |= Integer.MIN_VALUE;
        return this.f357701f.a(this);
    }
}
