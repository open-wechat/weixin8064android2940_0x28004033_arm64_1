package ss;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class b extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f358405d;

    /* renamed from: e, reason: collision with root package name */
    public Object f358406e;

    /* renamed from: f, reason: collision with root package name */
    public Object f358407f;

    /* renamed from: g, reason: collision with root package name */
    public Object f358408g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f358409h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h f358410i;

    /* renamed from: m, reason: collision with root package name */
    public int f358411m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h hVar, Continuation continuation) {
        super(continuation);
        this.f358410i = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f358409h = obj;
        this.f358411m |= Integer.MIN_VALUE;
        return this.f358410i.h(null, 0, this);
    }
}
