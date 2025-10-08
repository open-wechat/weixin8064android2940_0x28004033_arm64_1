package md2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.dd;
import qb2.nc;
import wq4.dt1;
import wq4.iz3;
import wq4.ms0;

/* loaded from: classes.dex */
public final class t3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f304201d;

    /* renamed from: e */
    public final /* synthetic */ tb2.e f304202e;

    /* renamed from: f */
    public final /* synthetic */ iz3 f304203f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(tb2.e eVar, iz3 iz3Var, Continuation continuation) {
        super(2, continuation);
        this.f304202e = eVar;
        this.f304203f = iz3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t3(this.f304202e, this.f304203f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f304201d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            dd ddVarK = nc.f334681a.k(this.f304202e);
            if (ddVarK == null) {
                return null;
            }
            this.f304201d = 1;
            qb2.e4 e4Var = (qb2.e4) ddVarK;
            StringBuilder sb6 = new StringBuilder("[setAudioBg] liveRoomImg = ");
            iz3 iz3Var = this.f304203f;
            sb6.append(ah0.b0.g(iz3Var));
            com.tencent.mm.sdk.platformtools.m2.j(e4Var.f334293d, sb6.toString(), null);
            long j16 = ((zd2.x0) e4Var.l(zd2.x0.class)).f444317q.getLong(0);
            long j17 = ((zd2.x0) e4Var.l(zd2.x0.class)).f444313m;
            ms0 ms0Var = new ms0();
            ms0Var.set(0, 7);
            ms0Var.set(1, com.tencent.mm.protobuf.g.b(iz3Var.toByteArray()));
            obj = ch0.h.a(new rb2.f1(j16, j17, 1, ms0Var), 0L, null, this, 3, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (dt1) obj;
    }
}
