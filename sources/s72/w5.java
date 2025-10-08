package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class w5 extends vh5.d {

    /* renamed from: d */
    public Object f353448d;

    /* renamed from: e */
    public Object f353449e;

    /* renamed from: f */
    public Object f353450f;

    /* renamed from: g */
    public /* synthetic */ Object f353451g;

    /* renamed from: h */
    public final /* synthetic */ e6 f353452h;

    /* renamed from: i */
    public int f353453i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(e6 e6Var, Continuation continuation) {
        super(continuation);
        this.f353452h = e6Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f353451g = obj;
        this.f353453i |= Integer.MIN_VALUE;
        return e6.O3(this.f353452h, this);
    }
}
