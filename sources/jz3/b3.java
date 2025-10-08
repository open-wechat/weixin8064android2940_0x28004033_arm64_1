package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class b3 extends vh5.d {

    /* renamed from: d */
    public Object f284931d;

    /* renamed from: e */
    public /* synthetic */ Object f284932e;

    /* renamed from: f */
    public final /* synthetic */ f3 f284933f;

    /* renamed from: g */
    public int f284934g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(f3 f3Var, Continuation continuation) {
        super(continuation);
        this.f284933f = f3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem$loadCustomItemInfo$1");
        this.f284932e = obj;
        this.f284934g |= Integer.MIN_VALUE;
        Object objE = this.f284933f.E(this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem$loadCustomItemInfo$1");
        return objE;
    }
}
