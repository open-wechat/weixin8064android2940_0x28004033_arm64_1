package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f307521d;

    public c1(String str) {
        this.f307521d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper$3");
        String str = this.f307521d;
        if (z0.u(str) || bv3.o0.a(str, gl.m.COL_ADXML)) {
            m2.j("AdLandingPagesPreDownloadResHelper", "preDownloadAdLandingPagesForMsg", null);
            o0.g().o(str, gl.m.COL_ADXML, null, 5);
        } else {
            m2.s("AdLandingPagesPreDownloadResHelper", "preDownloadAdLandingPagesForMsg, invalid canvas", null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesPreDownloadResHelper$3");
    }
}
