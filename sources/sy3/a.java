package sy3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.q6;

/* loaded from: classes4.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f359554d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sr4.a f359555e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f359556f;

    public a(s sVar, sr4.a aVar, String str) {
        this.f359554d = sVar;
        this.f359555e = aVar;
        this.f359556f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader$commitFakeVideo$1$1");
        ((q6) this.f359554d).b(3, this.f359555e, this.f359556f);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.fake.BackgroundVideoFakeUploader$commitFakeVideo$1$1");
    }
}
