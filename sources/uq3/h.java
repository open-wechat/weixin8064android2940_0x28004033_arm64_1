package uq3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f374921d;

    /* renamed from: e */
    public final /* synthetic */ k f374922e;

    public h(k kVar, String str) {
        this.f374922e = kVar;
        this.f374921d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo$1");
        Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(this.f374921d, null);
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
        this.f374922e.f374963g = bitmapF;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo$1");
    }
}
