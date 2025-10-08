package com.tencent.mm.plugin.finder.nearby.person;

import android.content.Context;
import android.os.Bundle;
import android.widget.ListView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.sdk.platformtools.m;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lh2.a0;
import lh2.b0;
import lh2.c0;
import lh2.z;
import lq1.v;
import ph5.o1;
import qh2.u;
import qh2.x;
import qq1.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/person/NearbyPersonFragment;", "Lcom/tencent/mm/plugin/finder/nearby/base/AbsNearByFragment;", "<init>", "()V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class NearbyPersonFragment extends AbsNearByFragment {
    public NearbyPersonFragment() {
        super(R.string.h7e, 1003);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return o1.a(NearbyPersonV1UIC.class);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        super.T();
        x.f337126a.c(this);
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        super.U();
        x.f337126a.d(this);
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return 77;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    /* renamed from: Z */
    public String getF114602t() {
        return "1003";
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public String b0() {
        return "77-1003";
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public int c0() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public void d0() {
        if (getActivity() == null) {
            m2.s("MicroMsg.UIComponentFragment", "onActionbarClick()", null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public void e0() {
        if (getActivity() == null) {
            m2.s("MicroMsg.UIComponentFragment", "onActionbarDoubleClick()", null);
            return;
        }
        ListView listView = ((NearbyPersonV1UIC) N(NearbyPersonV1UIC.class)).f115156h;
        ArrayList arrayList = new ArrayList();
        arrayList.add(listView);
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC", "onActionbarDoubleClick", "()V", "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_", "scrollToTop", "(Landroid/widget/ListView;)V");
        m.a((ListView) arrayList.get(0));
        a.f(obj, "com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC", "onActionbarDoubleClick", "()V", "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_", "scrollToTop", "(Landroid/widget/ListView;)V");
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public void f0() {
        if (getActivity() == null) {
            m2.s("MicroMsg.UIComponentFragment", "onMenuClick()", null);
            return;
        }
        NearbyPersonV1UIC nearbyPersonV1UIC = (NearbyPersonV1UIC) N(NearbyPersonV1UIC.class);
        i1 i1Var = new i1((Context) nearbyPersonV1UIC.getActivity(), 1, false);
        nearbyPersonV1UIC.H = i1Var;
        i1Var.f198461i = z.f298172d;
        i1Var.f198469q = new a0(nearbyPersonV1UIC);
        i1Var.A = b0.f298124a;
        i1Var.p(c0.f298128d);
        i1 i1Var2 = nearbyPersonV1UIC.H;
        if (i1Var2 != null) {
            i1Var2.u();
        }
        u.f337101a.b(5L);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        kq1.a aVar = (kq1.a) ((kq1.a) ((v) n0.c(v.class))).Ld(this, c.NearbyPersonFragment);
        aVar.sd(this, qq1.a.PeopleNearby);
        aVar.Qd(this, true);
        aVar.ae(this, 40, 24184);
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        ((NearbyPersonV1UIC) N(NearbyPersonV1UIC.class)).onRequestPermissionsResult(i16, permissions, grantResults);
    }
}
