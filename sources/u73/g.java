package u73;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public Object f370767d;

    /* renamed from: e */
    public /* synthetic */ Object f370768e;

    /* renamed from: f */
    public final /* synthetic */ i f370769f;

    /* renamed from: g */
    public int f370770g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, Continuation continuation) {
        super(continuation);
        this.f370769f = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f370768e = obj;
        this.f370770g |= Integer.MIN_VALUE;
        return this.f370769f.a(this);
    }
}
