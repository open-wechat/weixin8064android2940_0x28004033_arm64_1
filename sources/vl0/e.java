package vl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class e extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f384186d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f384187e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f384188f;

    /* renamed from: g, reason: collision with root package name */
    public int f384189g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Continuation continuation) {
        super(continuation);
        this.f384188f = fVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f384187e = obj;
        this.f384189g |= Integer.MIN_VALUE;
        return f.H(this.f384188f, this);
    }
}
