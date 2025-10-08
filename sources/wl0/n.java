package wl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class n extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f393366d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f393367e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f393368f;

    /* renamed from: g, reason: collision with root package name */
    public int f393369g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(t tVar, Continuation continuation) {
        super(continuation);
        this.f393368f = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f393367e = obj;
        this.f393369g |= Integer.MIN_VALUE;
        return this.f393368f.r(this);
    }
}
