package qe2;

import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.b34;
import wq4.cb4;
import wq4.db4;
import wq4.eb4;
import wq4.mm1;
import wq4.pd3;
import wq4.ys1;
import wq4.zs1;
import zd2.m4;
import zd2.r4;

/* loaded from: classes3.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f336170d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f336171e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(v0 v0Var, Continuation continuation) {
        super(2, continuation);
        this.f336171e = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f336171e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        boolean z16;
        v0 v0Var;
        Object objA;
        boolean z17;
        cb4 cb4Var;
        db4 db4Var;
        eb4 eb4Var;
        db4 db4Var2;
        eb4 eb4Var2;
        db4 db4Var3;
        eb4 eb4Var3;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f336170d;
        v0 v0Var2 = this.f336171e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m4 m4Var = r4.f444050p;
            String strK3 = v0Var2.K3();
            long j16 = v0Var2.K;
            long j17 = v0Var2.f336275J;
            pd3 pd3Var = new pd3();
            pd3Var.set(0, 3);
            ys1 ys1Var = new ys1();
            ys1Var.f415482d = 1;
            ys1Var.f415483e = v0Var2.I;
            ys1Var.f415484f = "";
            ys1Var.f415485g = "";
            pd3Var.set(1, new com.tencent.mm.protobuf.g(ys1Var.toByteArray()));
            this.f336170d = 1;
            z16 = true;
            v0Var = v0Var2;
            objA = m4Var.a("FinderLiveLotteryAudienceUIC", strK3, null, j16, j17, pd3Var, zs1.class, this);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objA = obj;
            z16 = true;
            v0Var = v0Var2;
        }
        zs1 zs1Var = (zs1) objA;
        StringBuilder sb6 = new StringBuilder("page resume,coupon updateInfo:");
        sb6.append(ah0.b0.b(zs1Var != 0 ? zs1Var : ""));
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryAudienceUIC", sb6.toString(), null);
        if ((zs1Var != 0 ? zs1Var.f416358e : null) != null) {
            v0Var.U3(zs1Var.f416357d == 2 ? z16 ? 1 : 0 : false);
            mm1 mm1Var = v0Var.R;
            cb4 cb4Var2 = (mm1Var == null || (db4Var3 = (db4) mm1Var.getCustom(11)) == null || (eb4Var3 = (eb4) db4Var3.getCustom(z16 ? 1 : 0)) == null) ? null : (cb4) eb4Var3.getCustom(0);
            if (cb4Var2 != null) {
                cb4Var2.set(z16 ? 1 : 0, Integer.valueOf(zs1Var.f416357d));
            }
            mm1 mm1Var2 = v0Var.R;
            cb4 cb4Var3 = (mm1Var2 == null || (db4Var2 = (db4) mm1Var2.getCustom(11)) == null || (eb4Var2 = (eb4) db4Var2.getCustom(z16 ? 1 : 0)) == null) ? null : (cb4) eb4Var2.getCustom(0);
            if (cb4Var3 != null) {
                b34 b34Var = zs1Var.f416358e;
                cb4Var3.set(3, b34Var != null ? b34Var.f395275g : null);
            }
            mm1 mm1Var3 = v0Var.R;
            if (mm1Var3 == null || (db4Var = (db4) mm1Var3.getCustom(11)) == null || (eb4Var = (eb4) db4Var.getCustom(z16 ? 1 : 0)) == null) {
                z17 = false;
                cb4Var = null;
            } else {
                z17 = false;
                cb4Var = (cb4) eb4Var.getCustom(0);
            }
            if (cb4Var != null) {
                b34 b34Var2 = zs1Var.f416358e;
                cb4Var.set(2, b34Var2 != null ? b34Var2.f395274f : null);
            }
            b34 b34Var3 = zs1Var.f416358e;
            String str = b34Var3 != null ? b34Var3.f395274f : null;
            if (str != null && str.length() != 0) {
                z16 = z17;
            }
            if (z16) {
                StringBuilder sb7 = new StringBuilder("page resume,button_text:");
                b34 b34Var4 = zs1Var.f416358e;
                sb7.append(b34Var4 != null ? b34Var4.f395274f : null);
                sb7.append('!');
                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveLotteryAudienceUIC", sb7.toString(), null);
            } else {
                TextView textViewF3 = v0Var.F3();
                b34 b34Var5 = zs1Var.f416358e;
                textViewF3.setText(b34Var5 != null ? b34Var5.f395274f : null);
            }
        }
        return oh5.f0.f319900a;
    }
}
