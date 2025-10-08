package ty3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import y45.l3;

/* loaded from: classes3.dex */
public final class r implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlexibleVideoView f368201a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f368202b;

    public r(FlexibleVideoView flexibleVideoView, v vVar) {
        this.f368201a = flexibleVideoView;
        this.f368202b = vVar;
    }

    @Override // y45.l3
    public void a() {
        SnsMethodCalculate.markStartTimeMs(w71.m.NAME, "com.tencent.mm.plugin.sns.ui.flexible.FlexibleScaleUIC$onCreate$1");
        View.OnLongClickListener qVar = new q(this.f368202b);
        FlexibleVideoView flexibleVideoView = this.f368201a;
        flexibleVideoView.v(flexibleVideoView, qVar);
        SnsMethodCalculate.markEndTimeMs(w71.m.NAME, "com.tencent.mm.plugin.sns.ui.flexible.FlexibleScaleUIC$onCreate$1");
    }
}
