package vl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class a extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f384164d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f384165e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f384166f;

    /* renamed from: g, reason: collision with root package name */
    public int f384167g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(f fVar, Continuation continuation) {
        super(continuation);
        this.f384166f = fVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f384165e = obj;
        this.f384167g |= Integer.MIN_VALUE;
        return f.D(this.f384166f, this);
    }
}
