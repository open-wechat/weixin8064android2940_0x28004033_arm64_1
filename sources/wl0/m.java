package wl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class m extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f393362d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f393363e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f393364f;

    /* renamed from: g, reason: collision with root package name */
    public int f393365g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(t tVar, Continuation continuation) {
        super(continuation);
        this.f393364f = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f393363e = obj;
        this.f393365g |= Integer.MIN_VALUE;
        return this.f393364f.s(this);
    }
}
