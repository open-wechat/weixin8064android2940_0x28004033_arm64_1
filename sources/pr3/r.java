package pr3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.adxml.AdJumpKefuConfirmInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import ox0.i2;

/* loaded from: classes4.dex */
public final class r extends f1 implements ht4.o0 {

    /* renamed from: q, reason: collision with root package name */
    public TextView f330354q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f330355r;

    /* renamed from: s, reason: collision with root package name */
    public MMRoundCornerImageView f330356s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f330357t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f330358u;

    /* renamed from: v, reason: collision with root package name */
    public Button f330359v;

    /* renamed from: w, reason: collision with root package name */
    public LinearLayout f330360w;

    /* renamed from: x, reason: collision with root package name */
    public LinearLayout f330361x;

    /* renamed from: y, reason: collision with root package name */
    public View f330362y;

    @Override // pr3.f1
    public void a(ct3.a contentSizeAttr, Intent intent) {
        Context context;
        RoundedCornerFrameLayout roundedCornerFrameLayoutF;
        SnsMethodCalculate.markStartTimeMs("configHalfScreenContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
        kotlin.jvm.internal.o.g(contentSizeAttr, "contentSizeAttr");
        kotlin.jvm.internal.o.g(intent, "intent");
        if (g() == null) {
            SnsMethodCalculate.markEndTimeMs("configHalfScreenContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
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
        SnsMethodCalculate.markStartTimeMs("adjustKefuHalfScreenLayout", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
        LinearLayout linearLayout = this.f330360w;
        int height = linearLayout != null ? linearLayout.getHeight() : 0;
        LinearLayout linearLayout2 = this.f330361x;
        int height2 = linearLayout2 != null ? linearLayout2.getHeight() : 0;
        View viewH4 = h();
        int i16 = iB - height2;
        int iB2 = is4.a.b(viewH4 != null ? viewH4.getContext() : null, 20) + i16;
        LinearLayout linearLayout3 = this.f330361x;
        ViewGroup.LayoutParams layoutParams3 = linearLayout3 != null ? linearLayout3.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.topMargin = i16;
        }
        if (iB2 < height) {
            int i17 = height - iB2;
            View viewH5 = h();
            int iB3 = is4.a.b(viewH5 != null ? viewH5.getContext() : null, 24);
            View viewH6 = h();
            int iB4 = is4.a.b(viewH6 != null ? viewH6.getContext() : null, 48) - (i17 / 2);
            if (i17 > iB3 * 2) {
                View view = this.f330362y;
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/helper/halfscreen/AdHalfScreenKefuConfirmHelper", "adjustKefuHalfScreenLayout", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/helper/halfscreen/AdHalfScreenKefuConfirmHelper", "adjustKefuHalfScreenLayout", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                iB3 = iB4;
            }
            TextView textView = this.f330354q;
            ViewGroup.LayoutParams layoutParams5 = textView != null ? textView.getLayoutParams() : null;
            LinearLayout.LayoutParams layoutParams6 = layoutParams5 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams5 : null;
            if (layoutParams6 != null) {
                layoutParams6.topMargin = iB3;
            }
            MMRoundCornerImageView mMRoundCornerImageView = this.f330356s;
            Object layoutParams7 = mMRoundCornerImageView != null ? mMRoundCornerImageView.getLayoutParams() : null;
            LinearLayout.LayoutParams layoutParams8 = layoutParams7 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams7 : null;
            if (layoutParams8 != null) {
                layoutParams8.topMargin = iB3;
            }
        }
        SnsMethodCalculate.markEndTimeMs("adjustKefuHalfScreenLayout", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
        super.a(contentSizeAttr, intent);
        SnsMethodCalculate.markEndTimeMs("configHalfScreenContainer", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x016e  */
    @Override // pr3.f1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(android.content.Intent r15) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pr3.r.b(android.content.Intent):void");
    }

    @Override // pr3.f1
    public int i(ct3.a contentSizeAttr) {
        SnsMethodCalculate.markStartTimeMs("getTopContainerMaxHeight", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
        kotlin.jvm.internal.o.g(contentSizeAttr, "contentSizeAttr");
        SnsMethodCalculate.markStartTimeMs("initVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
        if (h() == null) {
            SnsMethodCalculate.markEndTimeMs("initVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
        } else {
            int iD = (contentSizeAttr.d() * 3) / 4;
            SnsMethodCalculate.markStartTimeMs("setInitVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
            contentSizeAttr.f205895g = iD;
            SnsMethodCalculate.markEndTimeMs("setInitVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
            SnsMethodCalculate.markEndTimeMs("initVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
        }
        int iD2 = (contentSizeAttr.d() - contentSizeAttr.c()) + contentSizeAttr.b();
        SnsMethodCalculate.markEndTimeMs("getTopContainerMaxHeight", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
        return iD2;
    }

    public final void j(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("updateOpenIMDescWording", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
        if (!(str2 == null || str2.length() == 0)) {
            if (kotlin.jvm.internal.o.b("3552365301", str)) {
                str2 = "@" + str2;
            }
            TextView textView = this.f330358u;
            if (textView != null) {
                textView.setText(str2);
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateOpenIMDescWording", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        AdJumpKefuConfirmInfo adJumpKefuConfirmInfoD;
        AdJumpKefuConfirmInfo adJumpKefuConfirmInfoD2;
        AdJumpKefuConfirmInfo adJumpKefuConfirmInfoD3;
        SnsMethodCalculate.markStartTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
        if (str == null || str.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
            return;
        }
        if (u0Var == null) {
            SnsMethodCalculate.markEndTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
            return;
        }
        mx0.b0 b0Var = (mx0.b0) bv4.n0.c(mx0.b0.class);
        mt3.y yVarG = g();
        String strB = null;
        String strB2 = (yVarG == null || (adJumpKefuConfirmInfoD3 = yVarG.d()) == null) ? null : adJumpKefuConfirmInfoD3.b();
        mt3.y yVarG2 = g();
        String strDa = ((i2) b0Var).da(u0Var, strB2, (yVarG2 == null || (adJumpKefuConfirmInfoD2 = yVarG2.d()) == null) ? null : adJumpKefuConfirmInfoD2.c());
        mt3.y yVarG3 = g();
        if (yVarG3 != null && (adJumpKefuConfirmInfoD = yVarG3.d()) != null) {
            strB = adJumpKefuConfirmInfoD.b();
        }
        j(strB, strDa);
        SnsMethodCalculate.markEndTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
    }
}
