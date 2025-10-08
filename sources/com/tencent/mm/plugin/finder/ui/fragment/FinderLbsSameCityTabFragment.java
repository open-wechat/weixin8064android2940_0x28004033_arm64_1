package com.tencent.mm.plugin.finder.ui.fragment;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c1;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import ap.i;
import bv4.n0;
import by1.g;
import cj2.w;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.t;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.r9;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.l1;
import com.tencent.mm.plugin.finder.viewmodel.component.u70;
import com.tencent.mm.plugin.finder.viewmodel.component.yp;
import com.tencent.mm.sdk.platformtools.m2;
import d05.u;
import dz0.w6;
import iw1.f0;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kq1.a;
import lq1.v;
import mz.m;
import oh5.n;
import ph5.z;
import qq1.c;
import tl2.q;
import tl2.r;
import tl2.s;
import to2.c0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fragment/FinderLbsSameCityTabFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "Lcom/tencent/mm/plugin/finder/view/r9;", "<init>", "()V", "tl2/q", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLbsSameCityTabFragment extends FinderHomeTabFragment implements r9 {

    /* renamed from: t, reason: collision with root package name */
    public final String f121584t;

    /* renamed from: u, reason: collision with root package name */
    public q f121585u;

    /* renamed from: v, reason: collision with root package name */
    public final k0 f121586v;

    public FinderLbsSameCityTabFragment() {
        super(R.string.f47950nt3, 35);
        this.f121584t = "FinderLbsSameCityTabFragment";
        this.f121585u = q.f365462e;
        this.f121586v = new r(this);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return z.y0(new Class[]{u70.class, l1.class, yp.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        super.T();
        ((a) ((v) n0.c(v.class))).Wd(this, "special_enter_source", Integer.valueOf(((g) ((f0) n0.c(f0.class))).ga()));
        nz.q qVar = (nz.q) n0.c(nz.q.class);
        String strValueOf = String.valueOf(t.CTRL_INDEX);
        ((m) qVar).getClass();
        ex1.a.f(strValueOf);
        yp ypVarD0 = d0();
        if (ypVarD0 != null) {
            bv4.m mVarC = n0.c(i.class);
            o.f(mVarC, "getService(...)");
            if (!((Boolean) ((o32.g) ((n) a20.f119297xd).getValue()).p()).booleanValue()) {
                m2.j("FinderLbsSameCityTabUIC", "didn't open refresh switch, return", null);
                return;
            }
            if (ypVarD0.f128409d.getValue() != null) {
                m2.j("FinderLbsSameCityTabUIC", "had refresh before! return", null);
                return;
            }
            w wVarB3 = ypVarD0.B3();
            if ((wVarB3 == null || wVarB3.F) ? false : true) {
                m2.j("FinderLbsSameCityTabUIC", "preload had not finished, return", null);
                return;
            }
            c1 c1VarA = u.f207372a.e(w6.class).a(c0.class);
            o.f(c1VarA, "get(...)");
            ((c0) c1VarA).E3(false, ypVarD0);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        super.U();
        this.f121585u = q.f365462e;
        m2.j(this.f121584t, "onUserVisibleUnFocused", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return t.CTRL_INDEX;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public void X() {
        ((u70) N(u70.class)).L3(true);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public void Y() {
        this.f121585u = q.f365463f;
        m2.j(this.f121584t, "onActionbarTouch", null);
    }

    public final yp d0() {
        if (getActivity() == null) {
            return null;
        }
        return (yp) N(yp.class);
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void f2(int i16, int i17, int i18, int i19) {
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void i(int i16, int i17, int i18, int i19) {
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void l(boolean z16, int i16, FinderHomeTabFragment fragment) {
        o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        j0 j0Var;
        super.onCreate(bundle);
        a aVar = (a) ((v) n0.c(v.class));
        aVar.Ld(this, c.FinderLbsSameCityFragment);
        aVar.sd(this, qq1.a.Finder);
        aVar.Rd(this, "FinderLbsSameCityTabFragment");
        aVar.Qd(this, true);
        aVar.ae(this, 40, 24184);
        aVar.xd(this, 12, 1, false);
        aVar.da(this, new s(this));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((FinderHomeUIC) zVar.a((AppCompatActivity) activity).a(FinderHomeUIC.class)).f125541n.add(this);
        }
        yp ypVarD0 = d0();
        if (ypVarD0 == null || (j0Var = ypVarD0.f128409d) == null) {
            return;
        }
        j0Var.observe(this, this.f121586v);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        j0 j0Var;
        super.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((FinderHomeUIC) zVar.a((AppCompatActivity) activity).a(FinderHomeUIC.class)).f125541n.remove(this);
        }
        yp ypVarD0 = d0();
        if (ypVarD0 == null || (j0Var = ypVarD0.f128409d) == null) {
            return;
        }
        j0Var.removeObserver(this.f121586v);
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void onPageScrolled(int i16, float f16, int i17) {
        if (this.f121585u != q.f365463f) {
            this.f121585u = q.f365464g;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f121585u = q.f365462e;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((a) ((v) n0.c(v.class))).Wd(this, "special_enter_source", Integer.valueOf(((g) ((f0) n0.c(f0.class))).ga()));
    }
}
