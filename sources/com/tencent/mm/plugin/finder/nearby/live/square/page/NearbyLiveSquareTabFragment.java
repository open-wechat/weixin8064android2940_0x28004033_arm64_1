package com.tencent.mm.plugin.finder.nearby.live.square.page;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.pointers.PBool;
import hg2.a;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import lq1.v;
import mh2.d;
import mz.m;
import ng2.b;
import ng2.c;
import ng2.e;
import nz.q;
import ph5.z;
import qh2.w;
import qh2.x;
import wq4.i52;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/live/square/page/NearbyLiveSquareTabFragment;", "Lcom/tencent/mm/plugin/finder/nearby/base/AbsNearByFragment;", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class NearbyLiveSquareTabFragment extends AbsNearByFragment {

    /* renamed from: s */
    public final i52 f114605s;

    /* renamed from: t */
    public i52 f114606t;

    /* renamed from: u */
    public int f114607u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyLiveSquareTabFragment(i52 tabInfo, i52 i52Var, int i16, i iVar) {
        super(R.string.h7d, 1005);
        i52Var = (i16 & 2) != 0 ? null : i52Var;
        o.g(tabInfo, "tabInfo");
        this.f114605s = tabInfo;
        this.f114606t = i52Var;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return z.y0(new Class[]{jz.class, e.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        super.T();
        x.f337126a.c(this);
        a.f261455a.b(this);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            w wVar = (w) zVar.a((AppCompatActivity) activity).a(w.class);
            wVar.f337119i = "";
            wVar.f337120m = 0L;
            wVar.f337121n = true;
        }
        q qVar = (q) n0.c(q.class);
        String strValueOf = String.valueOf(getF114601s());
        ((m) qVar).getClass();
        PBool pBool = ex1.a.f224458a;
        ex1.a.f224472o = strValueOf != null ? strValueOf : "";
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
        return getActivity() != null ? ((jz) N(jz.class)).f126830m : this.f114607u;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public String Y() {
        return String.valueOf(this.f114605s.getInteger(0));
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public String b0() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(getF114601s());
        sb6.append('-');
        i52 i52Var = this.f114605s;
        sb6.append(i52Var != null ? Integer.valueOf(i52Var.getInteger(0)) : "");
        return sb6.toString();
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public int c0() {
        return 3;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public void d0() {
        c cVar = ((e) N(e.class)).f311140e;
        if (cVar != null) {
            cVar.L(false);
        } else {
            o.o("liveFriendsPresenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
    public void e0() {
        c cVar = ((e) N(e.class)).f311140e;
        if (cVar != null) {
            cVar.L(true);
        } else {
            o.o("liveFriendsPresenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        ((kq1.a) ((v) n0.c(v.class))).Wc(this);
        ((kq1.a) ((v) n0.c(v.class))).Ld(this, qq1.c.NearbyLiveSquareTabFragment);
        ((kq1.a) ((v) n0.c(v.class))).sd(this, qq1.a.FinderLive);
        ((kq1.a) ((v) n0.c(v.class))).Rd(this, "NearbyLiveSquareTabFragment");
        ((kq1.a) ((v) n0.c(v.class))).ae(this, 40, 25388);
        ((kq1.a) ((v) n0.c(v.class))).da(this, new b(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        String string2;
        o.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        Bundle arguments = getArguments();
        boolean z16 = true;
        if (arguments != null) {
            arguments.getInt("key_use_dark_style", 1);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            int integer = arguments2.getInt("key_from_comment_scene");
            if (integer != 9500001 && integer != 9500002 && integer != 9500004 && integer != 9500003) {
                z16 = false;
            }
            i52 i52Var = this.f114605s;
            if (!z16) {
                integer = (integer * 100000) + i52Var.getInteger(0);
            }
            this.f114607u = integer;
            ((jz) N(jz.class)).f126830m = this.f114607u;
            d dVar = d.f304978a;
            d.f304983f.put(i52Var.getInteger(0), Integer.valueOf(this.f114607u));
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string2 = arguments3.getString("key_click_tab_context_id")) != null) {
            ((jz) N(jz.class)).f126836q = string2;
        }
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string = arguments4.getString("key_click_tab_id")) == null) {
            string = "";
        }
        this.f114547q = string;
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        ((e) N(e.class)).onRequestPermissionsResult(i16, permissions, grantResults);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ((jz) d05.z.f207384a.b(this).a(jz.class)).onDestroy();
    }
}
