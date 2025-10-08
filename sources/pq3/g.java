package pq3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f329936d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(p pVar) {
        super(0);
        this.f329936d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$checkIsNeedToShowTeachViewAndSetStar$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$checkIsNeedToShowTeachViewAndSetStar$1$1");
        p pVar = this.f329936d;
        SnsInfo snsInfoN7 = pVar.c().n7(false);
        kotlin.jvm.internal.o.d(snsInfoN7);
        SnsMethodCalculate.markStartTimeMs("doChangeStar$default", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
        pVar.a(snsInfoN7, 2, 1);
        SnsMethodCalculate.markEndTimeMs("doChangeStar$default", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$checkIsNeedToShowTeachViewAndSetStar$1$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$checkIsNeedToShowTeachViewAndSetStar$1$1");
        return f0Var;
    }
}
