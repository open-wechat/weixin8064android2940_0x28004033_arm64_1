package uz0;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class r extends vh5.d {

    /* renamed from: d */
    public Object f377002d;

    /* renamed from: e */
    public /* synthetic */ Object f377003e;

    /* renamed from: f */
    public final /* synthetic */ t f377004f;

    /* renamed from: g */
    public int f377005g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar, Continuation continuation) {
        super(continuation);
        this.f377004f = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f377003e = obj;
        this.f377005g |= Integer.MIN_VALUE;
        return this.f377004f.aa(null, null, this);
    }
}
