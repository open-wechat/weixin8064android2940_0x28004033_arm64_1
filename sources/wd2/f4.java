package wd2;

import android.content.Intent;
import android.content.res.Resources;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f390870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p4 f390871e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kd2.h f390872f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(p4 p4Var, kd2.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f390871e = p4Var;
        this.f390872f = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f4(this.f390871e, this.f390872f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f390870d;
        p4 p4Var = this.f390871e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kd2.g0 g0Var = p4Var.f391033r;
            this.f390870d = 1;
            obj = g0Var.g(this.f390872f, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        kd2.p pVar = (kd2.p) obj;
        Intent intent = null;
        if (pVar instanceof kd2.m) {
            com.tencent.mm.sdk.platformtools.m2.j(p4Var.f391022d, "startLiveCheck failed, errCode:" + ((kd2.m) pVar).f288480a, null);
        } else if (pVar instanceof kd2.o) {
            com.tencent.mm.sdk.platformtools.m2.j(p4Var.f391022d, "startLiveCheck continueLive", null);
            p4Var.f391033r.b(((kd2.o) pVar).f288482a);
        } else if (pVar instanceof kd2.n) {
            com.tencent.mm.sdk.platformtools.m2.j(p4Var.f391022d, "startLiveCheck success", null);
            Intent intent2 = p4Var.f391035t;
            if (intent2 != null) {
                intent = new Intent();
                intent.putExtras(intent2);
            }
            p4Var.f391033r.c(intent, ((kd2.n) pVar).f288481a, false);
        }
        return oh5.f0.f319900a;
    }
}
