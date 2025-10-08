package vz3;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class b implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vu3.d f387539d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f387540e;

    public b(c cVar, vu3.d dVar) {
        this.f387540e = cVar;
        this.f387539d = dVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness$2");
        vu3.d dVar = this.f387539d;
        if (!dVar.f386235z.isAttachedToWindow()) {
            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness$2");
            return true;
        }
        int width = dVar.f386235z.getWidth();
        int height = dVar.f386235z.getHeight();
        m2.j("BaseFullCardAdBusiness", "onPreDraw, w=" + width + ", h=" + height, null);
        c cVar = this.f387540e;
        cVar.q(width, height);
        if (cVar.f387549o != null) {
            View viewFindViewById = cVar.m() ? dVar.f386233x.findViewById(R.id.afc) : dVar.f386233x.findViewById(R.id.f39407kq);
            if (viewFindViewById != null) {
                int[] iArr = new int[2];
                dVar.f386233x.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewFindViewById.getLocationOnScreen(iArr2);
                int height2 = (iArr2[1] + viewFindViewById.getHeight()) - iArr[1];
                int width2 = dVar.f386234y.getWidth();
                ViewGroup.LayoutParams layoutParams = cVar.f387549o.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = height2;
                cVar.f387549o.setLayoutParams(layoutParams);
                cVar.p(cVar.f387549o, width2, height2);
            } else {
                m2.e("BaseFullCardAdBusiness", "onPreDraw, commentLayout==null", null);
            }
        } else {
            m2.e("BaseFullCardAdBusiness", "onPreDraw, breakFrameContainer==null", null);
        }
        if (width > 0 && height > 0) {
            m2.j("BaseFullCardAdBusiness", "onPreDraw, removeOnPreDrawListener, isAttached=true, hash=" + hashCode(), null);
            dVar.f386235z.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness$2");
        return true;
    }
}
