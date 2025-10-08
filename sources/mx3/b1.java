package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f307514d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f307515e;

    public b1(String str, String str2) {
        this.f307514d = str;
        this.f307515e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper$2");
        String str = this.f307514d;
        boolean zU = z0.u(str);
        String str2 = this.f307515e;
        if (zU || bv3.o0.a(str, gl.m.COL_ADXML)) {
            m2.j("AdLandingPagesPreDownloadResHelper", "preDownloadAdLandingPagesForSnsObject, snsId=" + str2, null);
            o0.g().o(str, gl.m.COL_ADXML, null, 4);
        } else {
            m2.s("AdLandingPagesPreDownloadResHelper", "preDownloadAdLandingPagesForSnsObject, invalid canvas, snsId=" + str2, null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper$2");
    }
}
