package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class gw extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f430773d;

    /* renamed from: e, reason: collision with root package name */
    public Object f430774e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f430775f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ rw f430776g;

    /* renamed from: h, reason: collision with root package name */
    public int f430777h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw(rw rwVar, Continuation continuation) {
        super(continuation);
        this.f430776g = rwVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f430775f = obj;
        this.f430777h |= Integer.MIN_VALUE;
        return rw.N3(this.f430776g, null, this);
    }
}
