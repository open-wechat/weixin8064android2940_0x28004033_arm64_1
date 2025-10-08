package a5;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class c0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f1018d;

    /* renamed from: e */
    public int f1019e;

    /* renamed from: f */
    public final /* synthetic */ d0 f1020f;

    /* renamed from: g */
    public Object f1021g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, Continuation continuation) {
        super(continuation);
        this.f1020f = d0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f1018d = obj;
        this.f1019e |= Integer.MIN_VALUE;
        return this.f1020f.emit(null, this);
    }
}
