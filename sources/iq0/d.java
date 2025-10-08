package iq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class d extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f271925d;

    /* renamed from: e, reason: collision with root package name */
    public Object f271926e;

    /* renamed from: f, reason: collision with root package name */
    public Object f271927f;

    /* renamed from: g, reason: collision with root package name */
    public Object f271928g;

    /* renamed from: h, reason: collision with root package name */
    public Object f271929h;

    /* renamed from: i, reason: collision with root package name */
    public int f271930i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f271931m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ r f271932n;

    /* renamed from: o, reason: collision with root package name */
    public int f271933o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(r rVar, Continuation continuation) {
        super(continuation);
        this.f271932n = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f271931m = obj;
        this.f271933o |= Integer.MIN_VALUE;
        return this.f271932n.k(null, this);
    }
}
