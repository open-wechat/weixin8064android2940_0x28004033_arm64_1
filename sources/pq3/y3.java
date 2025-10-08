package pq3;

import com.tencent.mm.plugin.sns.SnsStarListDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class y3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f330128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsStarListDataUIC f330129e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(List list, SnsStarListDataUIC snsStarListDataUIC, Continuation continuation) {
        super(2, continuation);
        this.f330128d = list;
        this.f330129e = snsStarListDataUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$initFixData$2");
        y3 y3Var = new y3(this.f330128d, this.f330129e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$initFixData$2");
        return y3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$initFixData$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$initFixData$2");
        y3 y3Var = (y3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y3Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$initFixData$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$initFixData$2");
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0442 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x041f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 1219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pq3.y3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
