package vz3;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class q implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f387578d;

    public q(r rVar) {
        this.f387578d = rVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        r rVar = this.f387578d;
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness$2");
        try {
        } catch (Throwable th6) {
            m2.e("ShakeAdBusiness", "resizeBreakFrameContainer, onPreDraw exp is " + th6, null);
        }
        if (!rVar.f387543f.f386235z.isAttachedToWindow()) {
            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness$2");
            return true;
        }
        int width = rVar.f387543f.f386235z.getWidth();
        int height = rVar.f387543f.f386235z.getHeight();
        m2.j("ShakeAdBusiness", "onPreDraw, w=" + width + ", h=" + height, null);
        rVar.q(width, height);
        if (rVar.f387549o != null) {
            View viewFindViewById = rVar.m() ? rVar.f387543f.f386233x.findViewById(R.id.afc) : rVar.f387543f.f386233x.findViewById(R.id.f39407kq);
            if (viewFindViewById != null) {
                int[] iArr = new int[2];
                rVar.f387543f.f386233x.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewFindViewById.getLocationOnScreen(iArr2);
                int height2 = (iArr2[1] + viewFindViewById.getHeight()) - iArr[1];
                int width2 = rVar.f387543f.f386234y.getWidth();
                ViewGroup.LayoutParams layoutParams = rVar.f387549o.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = height2;
                rVar.f387549o.setLayoutParams(layoutParams);
                rVar.p(rVar.f387549o, width2, height2);
            } else {
                m2.e("ShakeAdBusiness", "onPreDraw, commentLayout==null", null);
            }
        } else {
            m2.e("ShakeAdBusiness", "onPreDraw, breakFrameContainer==null", null);
        }
        if (width > 0 && height > 0) {
            m2.j("ShakeAdBusiness", "onPreDraw, removeOnPreDrawListener, isAttached=true, hash=" + hashCode(), null);
            rVar.f387543f.f386235z.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        rVar.A = false;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness$2");
        return true;
    }
}
