package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes4.dex */
public abstract class d0 {
    public static void a(String str, String str2, String str3, int i16, e0 e0Var) {
        SnsMethodCalculate.markStartTimeMs("tryDownloadCDNFile", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper");
        String str4 = str2 + str3;
        if (!x8.K0(str4)) {
            if (w6.k(str4)) {
                m2.j("MicroMsg.AdLandingPageDownloadFileHelper", "cdn file %s is already exists", str4);
                x3.h(new b0(e0Var, str4));
                SnsMethodCalculate.markEndTimeMs("tryDownloadCDNFile", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper");
                return;
            }
            new u(str, str2, str3, i16, new c0(e0Var, str, i16, str4)).execute(new Void[0]);
        }
        SnsMethodCalculate.markEndTimeMs("tryDownloadCDNFile", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper");
    }

    public static void b(String str, String str2, boolean z16, int i16, int i17, e0 e0Var) {
        SnsMethodCalculate.markStartTimeMs("tryDownloadSmallFile", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper");
        if (x8.K0(str2)) {
            x3.h(new a0(e0Var));
        } else {
            if (w6.k(str2)) {
                m2.j("MicroMsg.AdLandingPageDownloadFileHelper", "small file %s is already exists", str2);
                x3.h(new v(e0Var, str2));
                SnsMethodCalculate.markEndTimeMs("tryDownloadSmallFile", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper");
                return;
            }
            new f0(str, str2, z16, i16, i17, new z(e0Var, str, i16)).execute(new Void[0]);
        }
        SnsMethodCalculate.markEndTimeMs("tryDownloadSmallFile", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadFileHelper");
    }
}
