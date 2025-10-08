package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import od2.x4;
import wq4.gq1;
import wq4.xq1;

/* loaded from: classes9.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f343225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k72.r0 f343226e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x4 f343227f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f343228g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k72.r0 r0Var, x4 x4Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f343226e = r0Var;
        this.f343227f = x4Var;
        this.f343228g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f343226e, this.f343227f, this.f343228g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f343225d;
        x4 x4Var = this.f343227f;
        k72.r0 r0Var = this.f343226e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            xq1 xq1Var = new xq1();
            xq1Var.f414548d = this.f343228g;
            this.f343225d = 1;
            obj = r0Var.c4(x4Var, xq1Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                r0Var.f286877q = null;
                r0Var.f286878r = null;
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        gq1 gq1Var = (gq1) obj;
        if (gq1Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVController", "Request item done", null);
            i iVar = new i(x4Var);
            this.f343225d = 2;
            if (r0Var.P3(x4Var, gq1Var, iVar, this) == aVar) {
                return aVar;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveKTVController", "Request item failed", null);
        }
        r0Var.f286877q = null;
        r0Var.f286878r = null;
        return oh5.f0.f319900a;
    }
}
