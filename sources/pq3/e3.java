package pq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes13.dex */
public final class e3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f329926d;

    public e3(String str) {
        this.f329926d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.SnsFinderPostManager$saveFinderPostDataOfPhotos$task$1");
        g3.a(g3.f329942a, this.f329926d);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.SnsFinderPostManager$saveFinderPostDataOfPhotos$task$1");
    }
}
