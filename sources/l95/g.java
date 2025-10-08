package l95;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class g extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f296923d;

    /* renamed from: e, reason: collision with root package name */
    public int f296924e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f296925f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f296926g;

    /* renamed from: h, reason: collision with root package name */
    public int f296927h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Continuation continuation) {
        super(continuation);
        this.f296926g = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f296925f = obj;
        this.f296927h |= Integer.MIN_VALUE;
        return this.f296926g.a(0, this);
    }
}
