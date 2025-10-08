package au3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class v {

    /* renamed from: a */
    public static final /* synthetic */ v f9362a = new v();

    public final void a(Intent intent, x xVar, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("rewriteJumpAnimIntent", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
        if (xVar == null) {
            SnsMethodCalculate.markEndTimeMs("rewriteJumpAnimIntent", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
            return;
        }
        if (intent == null) {
            SnsMethodCalculate.markEndTimeMs("rewriteJumpAnimIntent", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
            return;
        }
        if (xVar.l() == 0) {
            SnsMethodCalculate.markEndTimeMs("rewriteJumpAnimIntent", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
            return;
        }
        m2.j("IAdLandingPageJumpAnimInfo", "rewriteJumpAnimIntent forbid = " + z16 + ' ' + xVar.l(), null);
        if (z16 || xVar.l() == 1) {
            intent.putExtra("sns_landing_pages_need_enter_and_exit_animation", false);
            intent.putExtra("sns_landing_pages_is_normal_ad_animation", false);
        } else if (xVar.l() == 2) {
            int[] iArr = new int[2];
            View viewC = xVar.c();
            if (viewC == null) {
                SnsMethodCalculate.markEndTimeMs("rewriteJumpAnimIntent", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
                return;
            }
            viewC.getLocationInWindow(iArr);
            intent.putExtra("img_gallery_left", iArr[0]);
            intent.putExtra("img_gallery_top", iArr[1]);
            intent.putExtra("img_gallery_width", viewC.getWidth());
            intent.putExtra("img_gallery_height", viewC.getHeight());
            intent.putExtra("sns_landing_pages_need_enter_and_exit_animation", true);
            intent.putExtra("sns_landing_pages_is_normal_ad_animation", true);
        } else if (xVar.l() == 3) {
            int[] iArr2 = new int[2];
            View viewC2 = xVar.c();
            if (viewC2 == null) {
                SnsMethodCalculate.markEndTimeMs("rewriteJumpAnimIntent", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
                return;
            }
            viewC2.getLocationInWindow(iArr2);
            intent.putExtra("img_gallery_left", iArr2[0]);
            intent.putExtra("img_gallery_top", iArr2[1]);
            intent.putExtra("img_gallery_width", viewC2.getWidth());
            intent.putExtra("img_gallery_height", viewC2.getHeight());
            intent.putExtra("sns_landing_pages_need_enter_and_exit_animation", true);
            intent.putExtra("sns_landing_pages_is_normal_ad_animation", false);
        }
        SnsMethodCalculate.markEndTimeMs("rewriteJumpAnimIntent", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
    }
}
