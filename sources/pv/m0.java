package pv;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m0 extends vh5.d {

    /* renamed from: d */
    public Object f330923d;

    /* renamed from: e */
    public /* synthetic */ Object f330924e;

    /* renamed from: f */
    public final /* synthetic */ r0 f330925f;

    /* renamed from: g */
    public int f330926g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f330925f = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f330924e = obj;
        this.f330926g |= Integer.MIN_VALUE;
        Object objA = this.f330925f.a(this);
        return objA == uh5.a.f373049d ? objA : Result.m310boximpl(objA);
    }
}
