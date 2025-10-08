package iq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class c extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f271916d;

    /* renamed from: e, reason: collision with root package name */
    public Object f271917e;

    /* renamed from: f, reason: collision with root package name */
    public Object f271918f;

    /* renamed from: g, reason: collision with root package name */
    public Object f271919g;

    /* renamed from: h, reason: collision with root package name */
    public Object f271920h;

    /* renamed from: i, reason: collision with root package name */
    public int f271921i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f271922m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ r f271923n;

    /* renamed from: o, reason: collision with root package name */
    public int f271924o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(r rVar, Continuation continuation) {
        super(continuation);
        this.f271923n = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f271922m = obj;
        this.f271924o |= Integer.MIN_VALUE;
        return this.f271923n.j(null, null, null, this);
    }
}
