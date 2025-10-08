package iq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f271943d;

    /* renamed from: e, reason: collision with root package name */
    public Object f271944e;

    /* renamed from: f, reason: collision with root package name */
    public Object f271945f;

    /* renamed from: g, reason: collision with root package name */
    public Object f271946g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f271947h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r f271948i;

    /* renamed from: m, reason: collision with root package name */
    public int f271949m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(r rVar, Continuation continuation) {
        super(continuation);
        this.f271948i = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f271947h = obj;
        this.f271949m |= Integer.MIN_VALUE;
        return this.f271948i.p(null, null, null, null, this);
    }
}
