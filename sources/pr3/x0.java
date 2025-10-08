package pr3;

import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.i2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.uic.AdHalfScreenFloatPreferenceUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.vas.VASCommonFragment;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import dz0.w6;
import pp2.f5;

/* loaded from: classes4.dex */
public final class x0 extends f1 {
    @Override // pr3.f1
    public void a(ct3.a contentSizeAttr, Intent intent) {
        Context context;
        RoundedCornerFrameLayout roundedCornerFrameLayoutF;
        SnsMethodCalculate.markStartTimeMs("configHalfScreenContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenWeComProfileHelper");
        kotlin.jvm.internal.o.g(contentSizeAttr, "contentSizeAttr");
        kotlin.jvm.internal.o.g(intent, "intent");
        if (g() == null) {
            SnsMethodCalculate.markEndTimeMs("configHalfScreenContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenWeComProfileHelper");
            return;
        }
        int iA = contentSizeAttr.a(g().a());
        View viewH = h();
        int iB = iA - is4.a.b(viewH != null ? viewH.getContext() : null, 28);
        FrameLayout frameLayoutC = c();
        ViewGroup.LayoutParams layoutParams = frameLayoutC != null ? frameLayoutC.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.height = iB;
        }
        if (marginLayoutParams != null) {
            View viewH2 = h();
            marginLayoutParams.topMargin = is4.a.b(viewH2 != null ? viewH2.getContext() : null, 28);
        }
        FrameLayout frameLayoutE = e();
        ViewGroup.LayoutParams layoutParams2 = frameLayoutE != null ? frameLayoutE.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.height = iB;
        }
        View viewH3 = h();
        if (viewH3 != null && (context = viewH3.getContext()) != null && (roundedCornerFrameLayoutF = f()) != null) {
            roundedCornerFrameLayoutF.setBackgroundColor(context.getResources().getColor(R.color.f35445ae2));
        }
        super.a(contentSizeAttr, intent);
        SnsMethodCalculate.markEndTimeMs("configHalfScreenContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenWeComProfileHelper");
    }

    @Override // pr3.f1
    public void b(Intent intent) {
        FragmentManager supportFragmentManager;
        SnsMethodCalculate.markStartTimeMs("createHalfScreen", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenWeComProfileHelper");
        kotlin.jvm.internal.o.g(intent, "intent");
        Object objClone = intent.clone();
        kotlin.jvm.internal.o.e(objClone, "null cannot be cast to non-null type android.content.Intent");
        Intent intent2 = (Intent) objClone;
        d05.j0.a(intent2, AdHalfScreenFloatPreferenceUIC.class);
        d05.j0.a(intent2, ob3.l.class);
        boolean z16 = false;
        VASCommonFragment vASCommonFragmentB = j45.o0.b("com.tencent.mm.plugin.profile.ui.ContactInfoUI", intent2, false, 4, null);
        vASCommonFragmentB.V(w0.f330390d);
        View viewH = h();
        Context context = viewH != null ? viewH.getContext() : null;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null && (supportFragmentManager = mMActivity.getSupportFragmentManager()) != null && !supportFragmentManager.isDestroyed()) {
            z16 = true;
        }
        if (z16) {
            i2 i2VarBeginTransaction = mMActivity.getSupportFragmentManager().beginTransaction();
            i2VarBeginTransaction.k(R.id.cgi, vASCommonFragmentB, null);
            i2VarBeginTransaction.f();
        }
        SnsMethodCalculate.markEndTimeMs("createHalfScreen", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenWeComProfileHelper");
    }

    @Override // pr3.f1
    public int i(ct3.a contentSizeAttr) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("getTopContainerMaxHeight", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenWeComProfileHelper");
        kotlin.jvm.internal.o.g(contentSizeAttr, "contentSizeAttr");
        SnsMethodCalculate.markStartTimeMs("initVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenWeComProfileHelper");
        if (h() == null) {
            SnsMethodCalculate.markEndTimeMs("initVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenWeComProfileHelper");
        } else {
            f5 f5Var = (f5) bv4.n0.c(f5.class);
            Context context = h().getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((w6) f5Var).getClass();
            int iC = nk.c(context);
            Point pointB = nk.b(a3.f181960a);
            int i17 = pointB.x;
            int i18 = pointB.y;
            System.nanoTime();
            boolean z16 = oj.y() || oj.Q() || oj.A();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (z16) {
                i16 = i18 - iC;
            } else {
                if (i18 >= i17) {
                    i17 = i18;
                }
                i16 = i17 - iC;
            }
            int iA = (int) (i16 * eo2.a.f222480a.a(context));
            SnsMethodCalculate.markStartTimeMs("setInitVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
            contentSizeAttr.f205895g = iA;
            SnsMethodCalculate.markEndTimeMs("setInitVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
            SnsMethodCalculate.markEndTimeMs("initVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenWeComProfileHelper");
        }
        int iD = (contentSizeAttr.d() - contentSizeAttr.c()) + contentSizeAttr.b();
        SnsMethodCalculate.markEndTimeMs("getTopContainerMaxHeight", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenWeComProfileHelper");
        return iD;
    }
}
