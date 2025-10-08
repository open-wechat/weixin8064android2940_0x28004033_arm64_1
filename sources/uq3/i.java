package uq3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f374933d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f374934e;

    public i(j jVar, String str) {
        this.f374934e = jVar;
        this.f374933d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo$2$1");
        k kVar = this.f374934e.f374949a;
        Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(this.f374933d, null);
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
        kVar.f374963g = bitmapF;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo$2$1");
    }
}
