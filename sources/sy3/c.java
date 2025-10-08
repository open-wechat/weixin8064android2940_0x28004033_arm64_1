package sy3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.q6;

/* loaded from: classes4.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f359563d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sr4.a f359564e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f359565f;

    public c(s sVar, sr4.a aVar, String str) {
        this.f359563d = sVar;
        this.f359564e = aVar;
        this.f359565f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader$commitFakeVideo$1$3");
        ((q6) this.f359563d).b(3, this.f359564e, this.f359565f);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader$commitFakeVideo$1$3");
    }
}
