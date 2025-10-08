package tc1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.l37;

/* loaded from: classes4.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f363550d;

    /* renamed from: e */
    public final /* synthetic */ s0 f363551e;

    /* renamed from: f */
    public final /* synthetic */ t0 f363552f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(s0 s0Var, t0 t0Var, Continuation continuation) {
        super(2, continuation);
        this.f363551e = s0Var;
        this.f363552f = t0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(this.f363551e, this.f363552f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f363550d;
        t0 t0Var = this.f363552f;
        s0 s0Var = this.f363551e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                s0Var.f363559i.setValue(o0.f363537d);
                l37 l37Var = t0Var.f363563b;
                if (l37Var != null) {
                    n0 n0Var = n0.f363535a;
                    String str = t0Var.f363562a.f403726d;
                    String str2 = l37Var.f403726d;
                    String str3 = t0Var.f363564c.f413455d;
                    this.f363550d = 1;
                    if (n0Var.d(str, str2, str3, this) == aVar) {
                        return aVar;
                    }
                } else {
                    n0 n0Var2 = n0.f363535a;
                    String str4 = t0Var.f363562a.f403726d;
                    String str5 = t0Var.f363564c.f413455d;
                    this.f363550d = 2;
                    if (n0Var2.c(str4, str5, this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i16 != 1 && i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            t0Var.f363564c.f413457f = 7;
            androidx.lifecycle.j0 j0Var = s0Var.f363555e;
            j0Var.setValue(j0Var.getValue());
            s0Var.f363559i.setValue(o0.f363538e);
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.UserInfoRevokeViewModel", "onRevokeBtnClick, revoke fail since " + e16, null);
            s0Var.f363559i.setValue(o0.f363539f);
        }
        return oh5.f0.f319900a;
    }
}
