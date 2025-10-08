package er0;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d extends vh5.d {

    /* renamed from: d */
    public Object f223251d;

    /* renamed from: e */
    public /* synthetic */ Object f223252e;

    /* renamed from: f */
    public final /* synthetic */ k f223253f;

    /* renamed from: g */
    public int f223254g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k kVar, Continuation continuation) {
        super(continuation);
        this.f223253f = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f223252e = obj;
        this.f223254g |= Integer.MIN_VALUE;
        Object objC = this.f223253f.c(this);
        return objC == uh5.a.f373049d ? objC : Result.m310boximpl(objC);
    }
}
