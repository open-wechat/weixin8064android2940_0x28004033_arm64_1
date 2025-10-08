package c72;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class m extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f20102d;

    /* renamed from: e, reason: collision with root package name */
    public Object f20103e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f20104f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x f20105g;

    /* renamed from: h, reason: collision with root package name */
    public int f20106h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(x xVar, Continuation continuation) {
        super(continuation);
        this.f20105g = xVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f20104f = obj;
        this.f20106h |= Integer.MIN_VALUE;
        return x.N3(this.f20105g, null, this);
    }
}
