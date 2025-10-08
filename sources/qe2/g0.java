package qe2;

import android.content.res.Resources;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.cb5;
import wq4.mb4;
import wq4.mm1;
import wq4.pd3;
import wq4.tx1;
import zd2.m4;
import zd2.r4;

/* loaded from: classes3.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f336159d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f336160e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(v0 v0Var, Continuation continuation) {
        super(2, continuation);
        this.f336160e = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f336160e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        int i16;
        v0 v0Var;
        Object objA;
        mb4 mb4Var;
        cb5 cb5Var;
        String string;
        mb4 mb4Var2;
        cb5 cb5Var2;
        mb4 mb4Var3;
        mb4 mb4Var4;
        cb5 cb5Var3;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f336159d;
        v0 v0Var2 = this.f336160e;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            m4 m4Var = r4.f444050p;
            String strK3 = v0Var2.K3();
            long j16 = v0Var2.K;
            long j17 = v0Var2.f336275J;
            pd3 pd3Var = new pd3();
            pd3Var.set(0, 1);
            mm1 mm1Var = v0Var2.R;
            pd3Var.set(1, (mm1Var == null || (mb4Var = (mb4) mm1Var.getCustom(12)) == null || (cb5Var = (cb5) mb4Var.getCustom(1)) == null) ? null : cb5Var.getByteString(2));
            this.f336159d = 1;
            i16 = 1;
            v0Var = v0Var2;
            objA = m4Var.a("FinderLiveLotteryAudienceUIC", strK3, null, j16, j17, pd3Var, tx1.class, this);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i17 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objA = obj;
            i16 = 1;
            v0Var = v0Var2;
        }
        tx1 tx1Var = (tx1) objA;
        StringBuilder sb6 = new StringBuilder("page resume,red packet is_received from:");
        mm1 mm1Var2 = v0Var.R;
        sb6.append((mm1Var2 == null || (mb4Var4 = (mb4) mm1Var2.getCustom(12)) == null || (cb5Var3 = (cb5) mb4Var4.getCustom(i16)) == null) ? null : Boolean.valueOf(cb5Var3.getBoolean(0)));
        sb6.append(" to ");
        sb6.append(tx1Var != null ? Boolean.valueOf(tx1Var.getBoolean(0)) : null);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryAudienceUIC", sb6.toString(), null);
        if (tx1Var != null) {
            mm1 mm1Var3 = v0Var.R;
            cb5 cb5Var4 = (mm1Var3 == null || (mb4Var3 = (mb4) mm1Var3.getCustom(12)) == null) ? null : (cb5) mb4Var3.getCustom(i16);
            if (cb5Var4 != null) {
                cb5Var4.set(0, Boolean.valueOf(tx1Var.getBoolean(0)));
            }
            mm1 mm1Var4 = v0Var.R;
            if (mm1Var4 == null || (mb4Var2 = (mb4) mm1Var4.getCustom(12)) == null || (cb5Var2 = (cb5) mb4Var2.getCustom(i16)) == null || (string = cb5Var2.getString(4)) == null) {
                string = "";
            }
            v0Var.T3(string, tx1Var.getBoolean(0));
        }
        return oh5.f0.f319900a;
    }
}
