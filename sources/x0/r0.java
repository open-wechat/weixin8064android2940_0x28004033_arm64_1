package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class r0 extends vh5.d {

    /* renamed from: d */
    public Object f418925d;

    /* renamed from: e */
    public Object f418926e;

    /* renamed from: f */
    public Object f418927f;

    /* renamed from: g */
    public Object f418928g;

    /* renamed from: h */
    public /* synthetic */ Object f418929h;

    /* renamed from: i */
    public final /* synthetic */ t0 f418930i;

    /* renamed from: m */
    public int f418931m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(t0 t0Var, Continuation continuation) {
        super(continuation);
        this.f418930i = t0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f418929h = obj;
        this.f418931m |= Integer.MIN_VALUE;
        return this.f418930i.b(null, null, this);
    }
}
