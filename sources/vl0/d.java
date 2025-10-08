package vl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class d extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f384181d;

    /* renamed from: e, reason: collision with root package name */
    public int f384182e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f384183f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f384184g;

    /* renamed from: h, reason: collision with root package name */
    public int f384185h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, Continuation continuation) {
        super(continuation);
        this.f384184g = fVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f384183f = obj;
        this.f384185h |= Integer.MIN_VALUE;
        return f.G(this.f384184g, this);
    }
}
