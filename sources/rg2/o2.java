package rg2;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f345767d;

    /* renamed from: e, reason: collision with root package name */
    public Object f345768e;

    /* renamed from: f, reason: collision with root package name */
    public Object f345769f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f345770g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ t2 f345771h;

    /* renamed from: i, reason: collision with root package name */
    public int f345772i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(t2 t2Var, Continuation continuation) {
        super(continuation);
        this.f345771h = t2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f345770g = obj;
        this.f345772i |= Integer.MIN_VALUE;
        return t2.C3(this.f345771h, null, null, this);
    }
}
