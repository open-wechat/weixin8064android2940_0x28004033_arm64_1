package pq3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class x4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f330119d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f330120e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f330121f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f330122g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(c5 c5Var, SnsInfo snsInfo, View view, Context context) {
        super(0);
        this.f330119d = c5Var;
        this.f330120e = snsInfo;
        this.f330121f = view;
        this.f330122g = context;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.TimelineStarHelper$cancelStar$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.TimelineStarHelper$cancelStar$1");
        View view = this.f330121f;
        SnsMethodCalculate.markStartTimeMs("doChangeStarInternal$default", "com.tencent.mm.plugin.sns.TimelineStarHelper");
        c5 c5Var = this.f330119d;
        c5Var.getClass();
        SnsMethodCalculate.markStartTimeMs("doChangeStarInternal", "com.tencent.mm.plugin.sns.TimelineStarHelper");
        SnsInfo snsInfo = this.f330120e;
        String snsId = snsInfo.getSnsId();
        long jN = com.tencent.mm.plugin.sns.storage.r2.n(snsId);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimelineStarHelper", "feedId: " + snsId + ",, action: 2", null);
        Context context = this.f330122g;
        kotlinx.coroutines.l.d(c5Var.f329914a, null, null, new a5(2, jN, snsId, snsInfo, com.tencent.mm.ui.widget.dialog.r3.g(context, context.getString(R.string.f49006jf1), false, 0, null), context, c5Var, view, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("doChangeStarInternal", "com.tencent.mm.plugin.sns.TimelineStarHelper");
        SnsMethodCalculate.markEndTimeMs("doChangeStarInternal$default", "com.tencent.mm.plugin.sns.TimelineStarHelper");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.TimelineStarHelper$cancelStar$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.TimelineStarHelper$cancelStar$1");
        return f0Var;
    }
}
