package iv3;

import android.content.Context;
import android.os.Build;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class r4 {
    public r4(kotlin.jvm.internal.i iVar) {
    }

    public static final boolean a(r4 r4Var, Context context) {
        SnsMethodCalculate.markStartTimeMs("access$isWeakDevice", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$Companion");
        r4Var.getClass();
        SnsMethodCalculate.markStartTimeMs("isWeakDevice", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$Companion");
        int i16 = Build.VERSION.SDK_INT;
        boolean z16 = true;
        if (i16 <= 28) {
            com.tencent.mm.sdk.platformtools.m2.j("AdSocialPatComponent", "isWeakDevice is true, for os version, sdk is " + i16, null);
            SnsMethodCalculate.markEndTimeMs("isWeakDevice", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$Companion");
        } else {
            int[] iArrC = ka.c(context);
            if (iArrC[0] * iArrC[1] <= 921600) {
                com.tencent.mm.sdk.platformtools.m2.j("AdSocialPatComponent", "isWeakDevice is true, for screen size, screenWidth is " + iArrC[0] + ", screenHeight is " + iArrC[1], null);
                SnsMethodCalculate.markEndTimeMs("isWeakDevice", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$Companion");
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("AdSocialPatComponent", "isWeakDevice, ret is false", null);
                SnsMethodCalculate.markEndTimeMs("isWeakDevice", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$Companion");
                z16 = false;
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$isWeakDevice", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$Companion");
        return z16;
    }
}
