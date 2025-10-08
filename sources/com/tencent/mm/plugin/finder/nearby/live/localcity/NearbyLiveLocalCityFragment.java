package com.tencent.mm.plugin.finder.nearby.live.localcity;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import eg2.d;
import hg2.a;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lq1.v;
import nt0.kc;
import ph5.z;
import qh2.x;
import qq1.c;
import wq4.i52;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/live/localcity/NearbyLiveLocalCityFragment;", "Lcom/tencent/mm/plugin/finder/nearby/base/AbsNearByFragment;", "<init>", "()V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class NearbyLiveLocalCityFragment extends AbsNearByFragment {

    /* renamed from: s, reason: collision with root package name */
    public i52 f114572s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f114573t;

    public NearbyLiveLocalCityFragment() {
        super(R.string.h7d, 1006);
        this.f114573t = true;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return z.y0(new Class[]{jz.class, d.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        super.T();
        i52 i52Var = this.f114572s;
        a aVar = a.f261455a;
        if (i52Var == null) {
            i52 i52Var2 = new i52();
            this.f114572s = i52Var2;
            i52Var2.set(0, 88889);
            String str = "8003-" + kc.c();
            x xVar = x.f337126a;
            aVar.a(x.f337127b, this, str, "");
        }
        x.f337126a.c(this);
        aVar.b(this);
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        super.U();
        x.f337126a.d(this);
        a.f261455a.c(this);
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return 112;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public String Y() {
        i52 i52Var = this.f114572s;
        return String.valueOf(i52Var != null ? Integer.valueOf(i52Var.getInteger(0)) : null);
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    /* renamed from: Z */
    public String getF114602t() {
        return "8003";
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public String b0() {
        StringBuilder sb6 = new StringBuilder("112-");
        i52 i52Var = this.f114572s;
        sb6.append(i52Var != null ? Integer.valueOf(i52Var.getInteger(0)) : "");
        return sb6.toString();
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public int c0() {
        return 3;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public void d0() {
        eg2.a aVar = ((d) N(d.class)).f221194e;
        if (aVar != null) {
            aVar.L(false);
        } else {
            o.o("liveFriendsPresenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public void e0() {
        eg2.a aVar = ((d) N(d.class)).f221194e;
        if (aVar != null) {
            aVar.L(true);
        } else {
            o.o("liveFriendsPresenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        kq1.a aVar = (kq1.a) ((kq1.a) ((v) n0.c(v.class))).Ld(this, c.NearbyLiveLocalCityFragment);
        aVar.sd(this, qq1.a.PeopleNearby);
        aVar.Qd(this, true);
        aVar.ae(this, 40, 24184);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        a.f261456b = "";
        a.f261458d = "";
        a.f261457c = "";
        a.f261459e = true;
        a.f261463i = false;
        a.f261460f = "";
        a.f261461g = -1;
        a.f261462h = -1;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (getActivity() != null) {
            a.f261455a.c(this);
        }
        a.f261463i = true;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment, com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.f114573t && getActivity() != null) {
            a.f261455a.b(this);
        }
        this.f114573t = false;
        a.f261463i = false;
    }
}
