package a02;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class e extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f72d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f73e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f74f;

    /* renamed from: g, reason: collision with root package name */
    public int f75g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(l lVar, Continuation continuation) {
        super(continuation);
        this.f74f = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f73e = obj;
        this.f75g |= Integer.MIN_VALUE;
        return this.f74f.K3(null, this);
    }
}
