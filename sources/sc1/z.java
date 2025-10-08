package sc1;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class z extends vh5.d {

    /* renamed from: d */
    public Object f354741d;

    /* renamed from: e */
    public /* synthetic */ Object f354742e;

    /* renamed from: f */
    public final /* synthetic */ e0 f354743f;

    /* renamed from: g */
    public int f354744g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(e0 e0Var, Continuation continuation) {
        super(continuation);
        this.f354743f = e0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f354742e = obj;
        this.f354744g |= Integer.MIN_VALUE;
        return this.f354743f.a(0, this);
    }
}
