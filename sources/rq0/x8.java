package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y8 f348491d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f348492e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8(y8 y8Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f348491d = y8Var;
        this.f348492e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x8(this.f348491d, this.f348492e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (this.f348491d.B != b7.f347809h) {
            return Boolean.FALSE;
        }
        y8 y8Var = this.f348491d;
        boolean zBooleanValue = ((Boolean) kotlinx.coroutines.l.e(y8Var.f348522x, new w8(y8Var, null))).booleanValue();
        if (zBooleanValue) {
            js0.m7 m7Var = (js0.m7) this.f348491d.E3().O3();
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.m4(m7Var, null), 3, null);
        }
        if (!this.f348492e && zBooleanValue) {
            y8 y8Var2 = this.f348491d;
            b7 b7Var = b7.f347810i;
            y8Var2.B = b7Var;
            y8Var2.f348524z.postValue(b7Var);
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
