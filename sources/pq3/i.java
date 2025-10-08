package pq3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f329956d;

    /* renamed from: e */
    public final /* synthetic */ SnsInfo f329957e;

    /* renamed from: f */
    public final /* synthetic */ int f329958f;

    /* renamed from: g */
    public final /* synthetic */ int f329959g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p pVar, SnsInfo snsInfo, int i16, int i17) {
        super(0);
        this.f329956d = pVar;
        this.f329957e = snsInfo;
        this.f329958f = i16;
        this.f329959g = i17;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStar$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStar$1");
        SnsMethodCalculate.markStartTimeMs("access$doChangeStarInternal", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
        this.f329956d.b(this.f329957e, this.f329958f, this.f329959g);
        SnsMethodCalculate.markEndTimeMs("access$doChangeStarInternal", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStar$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStar$1");
        return f0Var;
    }
}
