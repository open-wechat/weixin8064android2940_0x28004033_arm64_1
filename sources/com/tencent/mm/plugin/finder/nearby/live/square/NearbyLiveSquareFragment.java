package com.tencent.mm.plugin.finder.nearby.live.square;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.NearbyHomeUIC;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.nearby.live.square.page.NearbyLiveSquareTabFragment;
import com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;
import dz0.pa;
import java.util.Set;
import kd2.d;
import kd2.e;
import kd2.f;
import kd2.g;
import kd2.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import md2.j4;
import ng2.a;
import np2.c;
import nt0.kc;
import pg2.y;
import ph5.z;
import pp2.qa;
import q12.b;
import qh2.x;
import yc2.c3;
import yc2.d3;
import yc2.h0;
import yc2.h4;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/live/square/NearbyLiveSquareFragment;", "Lcom/tencent/mm/plugin/finder/nearby/base/AbsNearByFragment;", "<init>", "()V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class NearbyLiveSquareFragment extends AbsNearByFragment {
    public NearbyLiveSquareFragment() {
        super(R.string.h7d, 1001);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return z.y0(new Class[]{jz.class, a.class, y.class, NearbyLiveSquareUIC.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragmentC3;
        super.T();
        if (getActivity() == null || (nearbyLiveSquareTabFragmentC3 = ((NearbyLiveSquareUIC) N(NearbyLiveSquareUIC.class)).C3()) == null) {
            return;
        }
        nearbyLiveSquareTabFragmentC3.T();
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        super.U();
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragmentC3 = ((NearbyLiveSquareUIC) N(NearbyLiveSquareUIC.class)).C3();
        if (nearbyLiveSquareTabFragmentC3 != null) {
            nearbyLiveSquareTabFragmentC3.U();
        }
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return 94;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    /* renamed from: Z */
    public String getF114547q() {
        return "1001";
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public String b0() {
        return "";
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public int c0() {
        return 3;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public void e0() {
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragmentC3 = ((NearbyLiveSquareUIC) N(NearbyLiveSquareUIC.class)).C3();
        if (nearbyLiveSquareTabFragmentC3 != null) {
            nearbyLiveSquareTabFragmentC3.e0();
        }
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public void f0() {
        boolean z16;
        boolean z17;
        g gVar = ((NearbyLiveSquareUIC) N(NearbyLiveSquareUIC.class)).f114582g;
        if (gVar == null) {
            o.o("livePostHelper");
            throw null;
        }
        m2.j("Finder.FinderLivePostForNearby", "prepare()", null);
        m mVarC = n0.c(qa.class);
        o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        g0 g0Var = gVar.f288466f;
        qa.te(qaVar, 2, g0Var.f288469b, g0Var.f288470c, null, 8, null);
        Activity activity = gVar.f288464d;
        String strE = c.e(activity);
        boolean z18 = false;
        if (w4.s(activity)) {
            z16 = true;
        } else {
            r1 r1Var = new r1(activity);
            r1Var.g(activity.getResources().getString(R.string.dls));
            r1Var.n(activity.getResources().getString(R.string.vi));
            r1Var.l(kd2.a.f288439a);
            r1Var.o();
            m2.e("Finder.FinderLivePostForNearby", "checkNetworkAvailable() network problem", null);
            z16 = false;
        }
        if (z16) {
            m2.j("Finder.FinderLivePostForNearby", "checkAccountValid()", null);
            if (x8.K0(strE)) {
                m2.j("Finder.FinderLivePostForNearby", "checkAccountValid() need create finder contact.", null);
                ((h0) n0.c(h0.class)).getClass();
                h4 h4Var = h0.f433913i;
                d3 d3Var = d3.f433831f;
                h4Var.getClass();
                h4Var.f433942b0 = d3Var;
                m mVarC2 = n0.c(pa.class);
                o.f(mVarC2, "getService(...)");
                FinderBottomCustomDialogHelper.INSTANCE.showCreateFinderUserDialog(activity, 3, null);
                z17 = false;
            } else {
                z17 = true;
            }
            if (z17) {
                b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
                if (bVarV2 != null && bVarV2.E0()) {
                    z18 = true;
                }
                if (z18) {
                    j4.f304079a.O();
                } else {
                    ((h0) n0.c(h0.class)).getClass();
                    h4 h4Var2 = h0.f433913i;
                    d3 d3Var2 = d3.f433830e;
                    h4Var2.getClass();
                    h4Var2.f433942b0 = d3Var2;
                    if (g12.g.f235098a.b()) {
                        m mVarC3 = n0.c(pa.class);
                        o.f(mVarC3, "getService(...)");
                        pa.vd((pa) mVarC3, gVar.f288464d, strE, new kd2.c(gVar), d.f288452d, null, false, 48, null);
                    } else {
                        m mVarC4 = n0.c(pa.class);
                        o.f(mVarC4, "getService(...)");
                        pa.vd((pa) mVarC4, gVar.f288464d, strE, new e(gVar), f.f288458d, null, false, 48, null);
                    }
                    m mVarC5 = n0.c(qa.class);
                    o.f(mVarC5, "getService(...)");
                    qa.te((qa) mVarC5, 3, g0Var.f288469b, g0Var.f288470c, null, 8, null);
                }
            } else {
                m2.e("Finder.FinderLivePostForNearby", "prepare() checkAccountValid failed", null);
            }
        } else {
            m2.e("Finder.FinderLivePostForNearby", "prepare() checkNetworkAvailable failed", null);
        }
        ((h0) n0.c(h0.class)).yc(c3.f433775e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0419  */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Integer, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.Integer, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r4v22, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h0(android.app.Activity r48) {
        /*
            Method dump skipped, instructions count: 1310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareFragment.h0(android.app.Activity):void");
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        y72.m.f432745a.g();
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m2.j("NearbyLiveSquareFragment", "onPause()", null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (((NearbyHomeUIC) zVar.a((AppCompatActivity) activity).a(NearbyHomeUIC.class)).B3() instanceof NearbyLiveSquareFragment) {
                x.f337126a.d(((NearbyLiveSquareUIC) N(NearbyLiveSquareUIC.class)).C3());
            }
        }
        hg2.a.f261463i = true;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment, com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m2.j("NearbyLiveSquareFragment", "onResume()", null);
        x xVar = x.f337126a;
        x.f337129d = kc.c();
        hg2.a.f261463i = false;
    }
}
