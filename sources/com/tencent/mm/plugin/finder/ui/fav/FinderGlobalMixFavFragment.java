package com.tencent.mm.plugin.finder.ui.fav;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Set;
import kotlin.Metadata;
import ph5.c1;
import ph5.o1;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fav/FinderGlobalMixFavFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderGlobalMixFavFragment extends FinderHomeTabFragment {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f121464x = 0;

    /* renamed from: t, reason: collision with root package name */
    public boolean f121465t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f121466u;

    /* renamed from: v, reason: collision with root package name */
    public long f121467v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f121468w = oh5.h.a(new y(this));

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return o1.a(j0.class);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        super.T();
        m2.j("Finder.GlobalMixFavFragment", hashCode() + " onUserVisibleFocused inFragment=" + this.f121466u, null);
        this.f121465t = true;
        this.f121467v = SystemClock.elapsedRealtime();
        this.f121466u = true;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            jz jzVar = activity instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) activity).a(jz.class) : null;
            if (jzVar != null) {
                al2 al2VarJ3 = jzVar.J3();
                lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
                qq1.c cVar = qq1.c.MainUI;
                ((kq1.a) vVar).Zb(50196, "page_in", c1.j(new oh5.l("ref_commentscene", Integer.valueOf(al2VarJ3.getInteger(5))), new oh5.l("finder_tab_context_id", al2VarJ3.getString(2)), new oh5.l("finder_context_id", al2VarJ3.getString(1)), new oh5.l("finder_username", np2.c.e(activity)), new oh5.l("sub_tab_type", Integer.valueOf(((j0) d05.z.f207384a.b(this).a(j0.class)).f121501w != 0 ? 2 : 1)), new oh5.l("comment_scene", 349)), 1, false);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        super.U();
        m2.j("Finder.GlobalMixFavFragment", hashCode() + " onUserVisibleUnFocused inFragment=" + this.f121466u, null);
        d0("onUserVisibleUnFocused");
        this.f121466u = false;
    }

    public final void d0(String str) {
        FragmentActivity activity;
        if (!this.f121466u || (activity = getActivity()) == null) {
            return;
        }
        long jElapsedRealtime = this.f121467v > 0 ? SystemClock.elapsedRealtime() - this.f121467v : 0L;
        this.f121467v = 0L;
        m2.j("Finder.GlobalMixFavFragment", str + " reportPageOut timeCost=" + jElapsedRealtime, null);
        jz jzVar = activity instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) activity).a(jz.class) : null;
        if (jzVar != null) {
            al2 al2VarJ3 = jzVar.J3();
            lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
            qq1.c cVar = qq1.c.MainUI;
            ((kq1.a) vVar).Zb(50196, "page_out", c1.j(new oh5.l("stay_time", Long.valueOf(jElapsedRealtime)), new oh5.l("ref_commentscene", Integer.valueOf(al2VarJ3.getInteger(5))), new oh5.l("finder_tab_context_id", al2VarJ3.getString(2)), new oh5.l("finder_context_id", al2VarJ3.getString(1)), new oh5.l("finder_username", np2.c.e(activity)), new oh5.l("sub_tab_type", Integer.valueOf(((j0) d05.z.f207384a.b(this).a(j0.class)).f121501w == 0 ? 1 : 2)), new oh5.l("comment_scene", 349)), 1, false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.f45096e64;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        m2.j("Finder.GlobalMixFavFragment", hashCode() + " onCreate inFragment=" + this.f121466u, null);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m2.j("Finder.GlobalMixFavFragment", hashCode() + " onDestroy", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m2.j("Finder.GlobalMixFavFragment", hashCode() + " onPause inFragment=" + this.f121466u, null);
        d0("onPause");
        this.f121466u = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m2.j("Finder.GlobalMixFavFragment", hashCode() + " onResume inFragment=" + this.f121466u, null);
        ((j0) d05.z.f207384a.b(this).a(j0.class)).f121502x = (di5.l) ((oh5.n) this.f121468w).getValue();
        if (!this.f121466u && this.f121465t) {
            this.f121467v = SystemClock.elapsedRealtime();
        }
        this.f121466u = true;
    }
}
