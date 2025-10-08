package r82;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class y1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f343341d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f343342e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o2 f343343f;

    /* renamed from: g, reason: collision with root package name */
    public int f343344g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(o2 o2Var, Continuation continuation) {
        super(continuation);
        this.f343343f = o2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f343342e = obj;
        this.f343344g |= Integer.MIN_VALUE;
        return this.f343343f.s4(null, null, this);
    }
}
