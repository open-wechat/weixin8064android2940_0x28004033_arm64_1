package au3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public interface x {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f9363a = 0;

    static void e(View view, x xVar) {
        SnsMethodCalculate.markStartTimeMs("setIAdLandingPageJumpAnimInfoFromView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo");
        SnsMethodCalculate.markStartTimeMs("setIAdLandingPageJumpAnimInfoFromView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
        if (view != null) {
            view.setTag(R.id.ptl, xVar);
        }
        SnsMethodCalculate.markEndTimeMs("setIAdLandingPageJumpAnimInfoFromView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
        SnsMethodCalculate.markEndTimeMs("setIAdLandingPageJumpAnimInfoFromView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo");
    }

    static void f(Intent intent, x xVar, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("rewriteJumpAnimIntent", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo");
        v.f9362a.a(intent, xVar, z16);
        SnsMethodCalculate.markEndTimeMs("rewriteJumpAnimIntent", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo");
    }

    static boolean g(x xVar) {
        SnsMethodCalculate.markStartTimeMs("isOverrideSystemTransition", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo");
        SnsMethodCalculate.markStartTimeMs("isOverrideSystemTransition", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
        if (xVar == null) {
            SnsMethodCalculate.markEndTimeMs("isOverrideSystemTransition", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
        } else {
            z = xVar.l() == 2 || xVar.l() == 3;
            SnsMethodCalculate.markEndTimeMs("isOverrideSystemTransition", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("isOverrideSystemTransition", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo");
        return z;
    }

    static x j(View view) {
        SnsMethodCalculate.markStartTimeMs("tryGetIAdLandingPageJumpAnimInfoFromView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo");
        SnsMethodCalculate.markStartTimeMs("tryGetIAdLandingPageJumpAnimInfoFromView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
        Object tag = view != null ? view.getTag(R.id.ptl) : null;
        x xVar = tag instanceof x ? (x) tag : null;
        SnsMethodCalculate.markEndTimeMs("tryGetIAdLandingPageJumpAnimInfoFromView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
        SnsMethodCalculate.markEndTimeMs("tryGetIAdLandingPageJumpAnimInfoFromView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo");
        return xVar;
    }

    u a();

    String b();

    View c();

    w d();

    List h();

    com.tencent.mm.plugin.sns.ui.listener.i i();

    List k();

    int l();
}
