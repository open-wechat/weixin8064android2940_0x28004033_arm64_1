package sy3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.q6;

/* loaded from: classes4.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f359559d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sr4.a f359560e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f359561f;

    public b(s sVar, sr4.a aVar, String str) {
        this.f359559d = sVar;
        this.f359560e = aVar;
        this.f359561f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader$commitFakeVideo$1$2");
        ((q6) this.f359559d).b(1, this.f359560e, this.f359561f);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader$commitFakeVideo$1$2");
    }
}
