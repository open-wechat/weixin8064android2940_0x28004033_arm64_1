package jq1;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class e extends vh5.d {

    /* renamed from: d */
    public Object f282104d;

    /* renamed from: e */
    public /* synthetic */ Object f282105e;

    /* renamed from: f */
    public final /* synthetic */ f f282106f;

    /* renamed from: g */
    public int f282107g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Continuation continuation) {
        super(continuation);
        this.f282106f = fVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282105e = obj;
        this.f282107g |= Integer.MIN_VALUE;
        return f.f(this.f282106f, this);
    }
}
