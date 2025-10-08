package iq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class a extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f271904d;

    /* renamed from: e, reason: collision with root package name */
    public Object f271905e;

    /* renamed from: f, reason: collision with root package name */
    public Object f271906f;

    /* renamed from: g, reason: collision with root package name */
    public Object f271907g;

    /* renamed from: h, reason: collision with root package name */
    public Object f271908h;

    /* renamed from: i, reason: collision with root package name */
    public int f271909i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f271910m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ r f271911n;

    /* renamed from: o, reason: collision with root package name */
    public int f271912o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(r rVar, Continuation continuation) {
        super(continuation);
        this.f271911n = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f271910m = obj;
        this.f271912o |= Integer.MIN_VALUE;
        return this.f271911n.g(null, null, null, this);
    }
}
