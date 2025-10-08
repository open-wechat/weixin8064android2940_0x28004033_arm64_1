package pq3;

import com.tencent.mm.plugin.sns.SnsStarListDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f329884d;

    /* renamed from: e, reason: collision with root package name */
    public Object f329885e;

    /* renamed from: f, reason: collision with root package name */
    public Object f329886f;

    /* renamed from: g, reason: collision with root package name */
    public int f329887g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SnsStarListDataUIC f329888h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(SnsStarListDataUIC snsStarListDataUIC, Continuation continuation) {
        super(2, continuation);
        this.f329888h = snsStarListDataUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$loadData$1");
        a4 a4Var = new a4(this.f329888h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$loadData$1");
        return a4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$loadData$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$loadData$1");
        Object objInvokeSuspend = ((a4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$loadData$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$loadData$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02e8  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 1120
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pq3.a4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
