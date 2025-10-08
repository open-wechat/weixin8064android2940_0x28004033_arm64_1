package o72;

import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.bn1;
import wq4.cn1;
import wq4.ox3;
import zd2.v0;
import zd2.w0;

/* loaded from: classes.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f317080d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f317081e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(q qVar, Continuation continuation) {
        super(2, continuation);
        this.f317081e = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f317081e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f317080d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                bn1 bn1Var = new bn1();
                q qVar = this.f317081e;
                bn1Var.set(1, i4.f235504a.a(10017));
                int i17 = 2;
                bn1Var.set(2, com.tencent.mm.protobuf.g.b(((zd2.x0) qVar.business(zd2.x0.class)).f444314n));
                bn1Var.set(3, Long.valueOf(((zd2.x0) qVar.business(zd2.x0.class)).f444317q.getLong(0)));
                bn1Var.set(4, Long.valueOf(((zd2.x0) qVar.business(zd2.x0.class)).f444313m));
                if (!((w0) qVar.business(w0.class)).A3()) {
                    i17 = 1;
                }
                bn1Var.set(5, Integer.valueOf(i17));
                bn1Var.set(6, ((v0) qVar.business(v0.class)).f444185n);
                ox3 ox3Var = (ox3) ((zd2.x0) qVar.business(zd2.x0.class)).f444317q.getCustom(47);
                bn1Var.set(7, ox3Var != null ? ox3Var.getString(1) : null);
                bn1Var.set(8, np2.c.e(qVar.B3()));
                com.tencent.mm.modelbase.i iVarD = bn1Var.d();
                this.f317080d = 1;
                obj = ch0.h.a(iVarD, 0L, null, this, 3, null);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (cn1) obj;
        } catch (Exception e16) {
            m2.e("FinderLiveScreenShotShareEntranceController", "#onEntranceClick FinderLiveGetPosterInfoResp err:" + e16, null);
            return null;
        }
    }
}
