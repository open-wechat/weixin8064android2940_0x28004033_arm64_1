package ld0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class d extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f297495d;

    /* renamed from: e, reason: collision with root package name */
    public Object f297496e;

    /* renamed from: f, reason: collision with root package name */
    public Object f297497f;

    /* renamed from: g, reason: collision with root package name */
    public long f297498g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f297499h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g f297500i;

    /* renamed from: m, reason: collision with root package name */
    public int f297501m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, Continuation continuation) {
        super(continuation);
        this.f297500i = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f297499h = obj;
        this.f297501m |= Integer.MIN_VALUE;
        return this.f297500i.a(this);
    }
}
