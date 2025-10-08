package oc4;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class z extends vh5.d {

    /* renamed from: d */
    public Object f317923d;

    /* renamed from: e */
    public /* synthetic */ Object f317924e;

    /* renamed from: f */
    public final /* synthetic */ b0 f317925f;

    /* renamed from: g */
    public int f317926g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(b0 b0Var, Continuation continuation) {
        super(continuation);
        this.f317925f = b0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f317924e = obj;
        this.f317926g |= Integer.MIN_VALUE;
        return this.f317925f.aa(null, null, null, this);
    }
}
