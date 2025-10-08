package o04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView;

/* loaded from: classes4.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsStoryHeaderView f315873d;

    public b(SnsStoryHeaderView snsStoryHeaderView) {
        this.f315873d = snsStoryHeaderView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView$2");
        int i16 = SnsStoryHeaderView.f160790x;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
        this.f315873d.a();
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView$2");
    }
}
