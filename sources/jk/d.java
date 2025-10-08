package jk;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class d extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f280438d;

    /* renamed from: e, reason: collision with root package name */
    public Object f280439e;

    /* renamed from: f, reason: collision with root package name */
    public int f280440f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f280441g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g f280442h;

    /* renamed from: i, reason: collision with root package name */
    public int f280443i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, Continuation continuation) {
        super(continuation);
        this.f280442h = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f280441g = obj;
        this.f280443i |= Integer.MIN_VALUE;
        return this.f280442h.Ma(0, null, this);
    }
}
