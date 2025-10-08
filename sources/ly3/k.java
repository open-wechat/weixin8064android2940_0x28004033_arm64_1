package ly3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class k extends ky3.j {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f301362c;

    public k(l lVar) {
        this.f301362c = lVar;
        lVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setDetail", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation");
        lVar.f301367d = true;
        SnsMethodCalculate.markEndTimeMs("setDetail", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation");
    }

    @Override // ky3.j
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation$toDetailClickAnimation$1");
        this.f301362c.a(j16);
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation$toDetailClickAnimation$1");
    }
}
