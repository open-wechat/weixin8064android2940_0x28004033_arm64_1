package a5;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class t extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f1082d;

    /* renamed from: e */
    public int f1083e;

    /* renamed from: f */
    public final /* synthetic */ u f1084f;

    /* renamed from: g */
    public Object f1085g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, Continuation continuation) {
        super(continuation);
        this.f1084f = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f1082d = obj;
        this.f1083e |= Integer.MIN_VALUE;
        return this.f1084f.emit(null, this);
    }
}
