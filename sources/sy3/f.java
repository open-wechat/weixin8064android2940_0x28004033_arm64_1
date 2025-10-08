package sy3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.q6;

/* loaded from: classes4.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f359590d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f359591e;

    public f(s sVar, int i16) {
        this.f359590d = sVar;
        this.f359591e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader$commitFakeVideo$1$6");
        ((q6) this.f359590d).a(true, this.f359591e);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader$commitFakeVideo$1$6");
    }
}
