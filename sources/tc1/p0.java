package tc1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f363543d;

    /* renamed from: e */
    public int f363544e;

    /* renamed from: f */
    public final /* synthetic */ s0 f363545f;

    /* renamed from: g */
    public final /* synthetic */ String f363546g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(s0 s0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f363545f = s0Var;
        this.f363546g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p0(this.f363545f, this.f363546g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        androidx.lifecycle.j0 j0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f363544e;
        s0 s0Var = this.f363545f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.lifecycle.j0 j0Var2 = s0Var.f363555e;
                n0 n0Var = n0.f363535a;
                String str = this.f363546g;
                this.f363543d = j0Var2;
                this.f363544e = 1;
                Object objA = n0Var.a(str, this);
                if (objA == aVar) {
                    return aVar;
                }
                j0Var = j0Var2;
                obj = objA;
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j0Var = (androidx.lifecycle.j0) this.f363543d;
                ResultKt.throwOnFailure(obj);
            }
            j0Var.setValue(obj);
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.UserInfoRevokeViewModel", "<init>, getUsageInfo fail since " + e16, null);
            s0Var.f363554d.finish();
        }
        return oh5.f0.f319900a;
    }
}
