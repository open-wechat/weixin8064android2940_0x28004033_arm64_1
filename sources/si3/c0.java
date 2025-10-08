package si3;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class c0 extends vh5.d {

    /* renamed from: d */
    public Object f356529d;

    /* renamed from: e */
    public int f356530e;

    /* renamed from: f */
    public boolean f356531f;

    /* renamed from: g */
    public /* synthetic */ Object f356532g;

    /* renamed from: h */
    public final /* synthetic */ n0 f356533h;

    /* renamed from: i */
    public int f356534i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(n0 n0Var, Continuation continuation) {
        super(continuation);
        this.f356533h = n0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f356532g = obj;
        this.f356534i |= Integer.MIN_VALUE;
        return n0.c(this.f356533h, 0, false, this);
    }
}
