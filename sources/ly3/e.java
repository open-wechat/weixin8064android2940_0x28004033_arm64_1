package ly3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class e extends ky3.i {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f301337c;

    public e(f fVar) {
        this.f301337c = fVar;
        fVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setDetail", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation");
        fVar.f301341d = true;
        SnsMethodCalculate.markEndTimeMs("setDetail", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation");
    }

    @Override // ky3.i
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation$toDetailBackAnimation$1");
        this.f301337c.a(j16);
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation$toDetailBackAnimation$1");
    }
}
