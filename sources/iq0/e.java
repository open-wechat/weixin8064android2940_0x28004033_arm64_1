package iq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class e extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f271934d;

    /* renamed from: e, reason: collision with root package name */
    public Object f271935e;

    /* renamed from: f, reason: collision with root package name */
    public Object f271936f;

    /* renamed from: g, reason: collision with root package name */
    public Object f271937g;

    /* renamed from: h, reason: collision with root package name */
    public Object f271938h;

    /* renamed from: i, reason: collision with root package name */
    public int f271939i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f271940m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ r f271941n;

    /* renamed from: o, reason: collision with root package name */
    public int f271942o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(r rVar, Continuation continuation) {
        super(continuation);
        this.f271941n = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f271940m = obj;
        this.f271942o |= Integer.MIN_VALUE;
        return this.f271941n.n(null, this);
    }
}
