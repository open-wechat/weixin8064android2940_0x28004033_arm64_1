package com.tencent.mm.plugin.profile.ui.tab;

import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.biz.FinderBizProfileFragment;
import org.json.JSONException;
import pp2.ba;

/* loaded from: classes13.dex */
public final class p3 extends androidx.viewpager.widget.p {

    /* renamed from: d */
    public final /* synthetic */ ContactWidgetTabBizInfo f145311d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f145312e;

    public p3(ContactWidgetTabBizInfo contactWidgetTabBizInfo, kotlin.jvm.internal.h0 h0Var) {
        this.f145311d = contactWidgetTabBizInfo;
        this.f145312e = h0Var;
    }

    @Override // androidx.viewpager.widget.p, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) throws JSONException {
        ba baVar;
        ContactWidgetTabBizInfo contactWidgetTabBizInfo = this.f145311d;
        if (contactWidgetTabBizInfo.S == null || this.f145312e.f292782d == null) {
            return;
        }
        w2 w2Var = contactWidgetTabBizInfo.A;
        if (w2Var == null) {
            kotlin.jvm.internal.o.o("pagerAdapter");
            throw null;
        }
        Fragment fragment = (Fragment) ph5.n0.Y(w2Var.f145467i, i16);
        if (fragment != null) {
            if (kotlin.jvm.internal.o.b(fragment, contactWidgetTabBizInfo.S)) {
                androidx.lifecycle.m1 m1Var = contactWidgetTabBizInfo.S;
                baVar = m1Var instanceof ba ? (ba) m1Var : null;
                if (baVar != null) {
                    ((FinderBizProfileFragment) baVar).u0();
                    return;
                }
                return;
            }
            androidx.lifecycle.m1 m1Var2 = contactWidgetTabBizInfo.S;
            baVar = m1Var2 instanceof ba ? (ba) m1Var2 : null;
            if (baVar != null) {
                ((FinderBizProfileFragment) baVar).t0();
            }
        }
    }
}
