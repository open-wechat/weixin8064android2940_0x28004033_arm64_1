package aw3;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.g0;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.h0;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0;
import com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView;
import com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ GLTwistRoateCardsView f10177d;

    public l(GLTwistRoateCardsView gLTwistRoateCardsView) {
        this.f10177d = gLTwistRoateCardsView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$5");
        GLTwistRoateCardsView gLTwistRoateCardsView = this.f10177d;
        if (GLTwistRoateCardsView.h(gLTwistRoateCardsView) != null) {
            g0 g0Var = (g0) GLTwistRoateCardsView.h(gLTwistRoateCardsView);
            g0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("onPrepareCard", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$9");
            i0 i0Var = g0Var.f153371a;
            h0 h0VarE = i0.e(i0Var);
            String str = h0VarE.f153373a;
            StringBuilder sb6 = new StringBuilder("onPrepareCard, twistId=");
            sb6.append(str);
            sb6.append(", ext=");
            String str2 = h0VarE.f153374b;
            sb6.append(str2);
            m2.j("AdLandingPageEggCardHelper", sb6.toString(), null);
            i0.c(i0Var).e0(str, str2);
            try {
                if (TextUtils.isEmpty(str)) {
                    TwistCoverView.g(i0.a(i0Var).r7(), 2);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1572, 8);
                } else {
                    TwistCoverView.g(i0.a(i0Var).r7(), 1);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1572, 7);
                }
            } catch (Throwable th6) {
                m2.e("AdLandingPageEggCardHelper", "twist report exp=" + th6.toString(), null);
            }
            i0.g(i0Var, com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0.P(i0.c(i0Var).X()));
            if (i0.f(i0Var) != null) {
                SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                GLTwistRoateCardsView gLTwistRoateCardsView2 = i0Var.f153379c;
                SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                gLTwistRoateCardsView2.setAnimCardView(i0.f(i0Var));
                View viewF = i0.f(i0Var);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList);
                ie0.a.d(viewF, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$9", "onPrepareCard", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewF.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(viewF, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper$9", "onPrepareCard", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            } else {
                m2.e("AdLandingPageEggCardHelper", "mTwistCardAnimView==null", null);
            }
            SnsMethodCalculate.markEndTimeMs("onPrepareCard", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$9");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$5");
    }
}
