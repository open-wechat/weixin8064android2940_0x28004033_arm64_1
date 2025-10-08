package ks;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class h extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f293839d;

    /* renamed from: e, reason: collision with root package name */
    public Object f293840e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f293841f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f293842g;

    /* renamed from: h, reason: collision with root package name */
    public int f293843h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, Continuation continuation) {
        super(continuation);
        this.f293842g = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293841f = obj;
        this.f293843h |= Integer.MIN_VALUE;
        return this.f293842g.f(null, null, this);
    }
}
