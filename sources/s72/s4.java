package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class s4 extends vh5.d {

    /* renamed from: d */
    public Object f353310d;

    /* renamed from: e */
    public /* synthetic */ Object f353311e;

    /* renamed from: f */
    public final /* synthetic */ x4 f353312f;

    /* renamed from: g */
    public int f353313g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(x4 x4Var, Continuation continuation) {
        super(continuation);
        this.f353312f = x4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f353311e = obj;
        this.f353313g |= Integer.MIN_VALUE;
        return x4.M3(this.f353312f, null, 0L, this);
    }
}
