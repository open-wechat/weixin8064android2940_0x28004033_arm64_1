package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class a4 extends vh5.d {

    /* renamed from: d */
    public Object f352780d;

    /* renamed from: e */
    public /* synthetic */ Object f352781e;

    /* renamed from: f */
    public final /* synthetic */ c4 f352782f;

    /* renamed from: g */
    public int f352783g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(c4 c4Var, Continuation continuation) {
        super(continuation);
        this.f352782f = c4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f352781e = obj;
        this.f352783g |= Integer.MIN_VALUE;
        return this.f352782f.P3(this);
    }
}
