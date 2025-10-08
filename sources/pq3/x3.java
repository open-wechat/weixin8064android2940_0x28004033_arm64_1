package pq3;

import com.tencent.mm.plugin.sns.SnsStarListDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x3 extends vh5.d {

    /* renamed from: d */
    public Object f330114d;

    /* renamed from: e */
    public Object f330115e;

    /* renamed from: f */
    public /* synthetic */ Object f330116f;

    /* renamed from: g */
    public final /* synthetic */ SnsStarListDataUIC f330117g;

    /* renamed from: h */
    public int f330118h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(SnsStarListDataUIC snsStarListDataUIC, Continuation continuation) {
        super(continuation);
        this.f330117g = snsStarListDataUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$getDataFromLocal$1");
        this.f330116f = obj;
        this.f330118h |= Integer.MIN_VALUE;
        Object objC3 = SnsStarListDataUIC.C3(this.f330117g, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$getDataFromLocal$1");
        return objC3;
    }
}
