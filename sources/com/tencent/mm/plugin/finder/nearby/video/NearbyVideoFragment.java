package com.tencent.mm.plugin.finder.nearby.video;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/video/NearbyVideoFragment;", "Lcom/tencent/mm/plugin/finder/nearby/base/AbsNearByFragment;", "<init>", "()V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class NearbyVideoFragment extends AbsNearByFragment {
    public NearbyVideoFragment() {
        super(R.string.h7f, 1002);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return ph5.z.y0(new Class[]{jz.class, t.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        super.T();
        qh2.x.f337126a.c(this);
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        super.U();
        qh2.x.f337126a.d(this);
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return 15;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    /* renamed from: Z */
    public String getF114602t() {
        return "1002";
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public String b0() {
        return "15-1002";
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public int c0() {
        return 3;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public void d0() {
        NearbyVideoPresenter nearbyVideoPresenter = ((t) N(t.class)).f115281d;
        if (nearbyVideoPresenter != null) {
            nearbyVideoPresenter.onActionbarClick(false);
        }
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public void e0() {
        NearbyVideoPresenter nearbyVideoPresenter = ((t) N(t.class)).f115281d;
        if (nearbyVideoPresenter != null) {
            nearbyVideoPresenter.onActionbarClick(true);
        }
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public void f0() {
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Ld(this, qq1.c.NearbyVideoFragment);
        aVar.sd(this, qq1.a.PeopleNearby);
        aVar.Qd(this, true);
        aVar.ae(this, 40, 24184);
    }
}
