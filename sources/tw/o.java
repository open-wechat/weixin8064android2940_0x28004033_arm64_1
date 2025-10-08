package tw;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class o extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f367371d;

    /* renamed from: e, reason: collision with root package name */
    public Object f367372e;

    /* renamed from: f, reason: collision with root package name */
    public Object f367373f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f367374g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f367375h;

    /* renamed from: i, reason: collision with root package name */
    public int f367376i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(w wVar, Continuation continuation) {
        super(continuation);
        this.f367375h = wVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f367374g = obj;
        this.f367376i |= Integer.MIN_VALUE;
        return this.f367375h.f(null, this);
    }
}
