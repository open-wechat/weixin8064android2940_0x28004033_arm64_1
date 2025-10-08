package hd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f260657d;

    /* renamed from: e, reason: collision with root package name */
    public Object f260658e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f260659f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t f260660g;

    /* renamed from: h, reason: collision with root package name */
    public int f260661h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(t tVar, Continuation continuation) {
        super(continuation);
        this.f260660g = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f260659f = obj;
        this.f260661h |= Integer.MIN_VALUE;
        return this.f260660g.b(null, this);
    }
}
