package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment.MusicPickerSearchFeedFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.a7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import wq4.hr0;
import wq4.ks;

/* loaded from: classes12.dex */
public final class i0 extends a1 {
    public final hr0 L;
    public final boolean M;
    public final com.tencent.mm.plugin.vlog.model.i0 N;
    public final String P;
    public final oh5.g Q;
    public final ArrayList R;
    public final b0 S;
    public MusicPickerSearchFragment T;
    public View U;
    public TabLayout V;
    public ViewPager W;
    public long X;

    /* JADX WARN: Illegal instructions before constructor call */
    public i0(ViewGroup parent, z status, boolean z16, hr0 finderCgiType, boolean z17, com.tencent.mm.plugin.vlog.model.i0 pageType, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 4) != 0 ? false : z16;
        finderCgiType = (i16 & 8) != 0 ? hr0.kFinderBgmListTypeSearch : finderCgiType;
        z17 = (i16 & 16) != 0 ? false : z17;
        pageType = (i16 & 32) != 0 ? com.tencent.mm.plugin.vlog.model.i0.f165541d : pageType;
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(finderCgiType, "finderCgiType");
        kotlin.jvm.internal.o.g(pageType, "pageType");
        super(parent, status, z16);
        this.L = finderCgiType;
        this.M = z17;
        this.N = pageType;
        this.P = "MusicSearchInputUseFinderCgiComponent";
        this.Q = oh5.h.a(new d0(this));
        ArrayList arrayList = new ArrayList();
        this.R = arrayList;
        Context context = this.f146916g;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
        kotlin.jvm.internal.o.f(supportFragmentManager, "getSupportFragmentManager(...)");
        this.S = new b0(supportFragmentManager, arrayList);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1, qj3.b
    public void b() throws Resources.NotFoundException {
        super.b();
        if (this.M) {
            View viewA = a(R.id.ti7);
            this.U = viewA;
            TabLayout tabLayout = viewA != null ? (TabLayout) viewA.findViewById(R.id.ti8) : null;
            this.V = tabLayout;
            if (tabLayout != null) {
                Context context = this.f146916g;
                ea.i iVarL = tabLayout.l();
                Context context2 = this.f146916g;
                String string = context2.getResources().getString(R.string.o16);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                tabLayout.d(new c0(context, iVarL, 0, 0, string).f146923a, true);
                Context context3 = this.f146916g;
                ea.i iVarL2 = tabLayout.l();
                String string2 = context2.getResources().getString(R.string.f48419o15);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                tabLayout.d(new c0(context3, iVarL2, 0, 1, string2).f146923a, false);
            }
            TabLayout tabLayout2 = this.V;
            if (tabLayout2 != null) {
                tabLayout2.a(new e0(this));
            }
            View view = this.U;
            this.W = view != null ? (ViewPager) view.findViewById(R.id.ti9) : null;
            ArrayList arrayList = this.R;
            pj3.e eVar = this.E;
            f0 f0Var = new f0(this);
            com.tencent.mm.plugin.vlog.model.i0 i0Var = this.N;
            arrayList.add(new MusicPickerSearchFeedFragment(eVar, true, i0Var, f0Var));
            arrayList.add(new MusicPickerSearchFragment(this.E, true, i0Var, new g0(this)));
            ViewPager viewPager = this.W;
            if (viewPager != null) {
                viewPager.setId(View.generateViewId());
            }
            ViewPager viewPager2 = this.W;
            if (viewPager2 != null) {
                viewPager2.setAdapter(this.S);
            }
            ViewPager viewPager3 = this.W;
            if (viewPager3 != null) {
                viewPager3.setOffscreenPageLimit(arrayList.size() - 1);
            }
            ViewPager viewPager4 = this.W;
            if (viewPager4 != null) {
                viewPager4.addOnPageChangeListener(new h0(this));
            }
            this.T = (MusicPickerSearchFragment) arrayList.get(0);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1, com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a
    public void c(boolean z16) {
        if (this.M && z16) {
            return;
        }
        super.c(z16);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    public long getVideoDuration() {
        return this.X;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1
    public void i(boolean z16, b1 searchType, ks ksVar) {
        kotlin.jvm.internal.o.g(searchType, "searchType");
        ((xj3.b) ((oh5.n) this.Q).getValue()).a(this.f146914z, z16, searchType, ksVar);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1
    public int j() {
        return 10;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1
    public String l() {
        return this.P;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1
    public boolean m() {
        if (!this.M) {
            return super.m();
        }
        View view = this.U;
        return (view != null && view.getVisibility() == 0) || super.m();
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1
    public void n() {
        MusicPickerSearchFragment musicPickerSearchFragment;
        super.n();
        xj3.b bVar = (xj3.b) ((oh5.n) this.Q).getValue();
        tj3.a aVar = bVar.f424276e;
        if (aVar != null) {
            aVar.e();
        }
        bVar.f424276e = null;
        if (!this.M || (musicPickerSearchFragment = this.T) == null) {
            return;
        }
        xj3.b bVar2 = (xj3.b) musicPickerSearchFragment.f147087r.getValue();
        tj3.a aVar2 = bVar2.f424276e;
        if (aVar2 != null) {
            aVar2.e();
        }
        bVar2.f424276e = null;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1, com.tencent.mm.plugin.recordvideo.ui.editor.music.component.d
    public void q() {
        if (!this.M) {
            super.q();
            return;
        }
        if (kotlin.jvm.internal.o.b(this.A, this.f146914z)) {
            m2.s(this.P, "refreshSearchList: same string, no need to update", null);
            return;
        }
        this.A = this.f146914z;
        View view = this.U;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchFinderCgiComponent", "refreshSearchList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchFinderCgiComponent", "refreshSearchList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f146910v;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchFinderCgiComponent", "refreshSearchList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchFinderCgiComponent", "refreshSearchList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        Iterator it = this.R.iterator();
        while (it.hasNext()) {
            ((MusicPickerSearchFragment) it.next()).q();
        }
        MusicPickerSearchFragment musicPickerSearchFragment = this.T;
        if (musicPickerSearchFragment != null) {
            musicPickerSearchFragment.o0();
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1
    public boolean r() {
        return ((a7) ((m00.k0) bv4.n0.c(m00.k0.class))).Ca(m00.j0.f301604g);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1
    public void t() {
        super.t();
        if (this.M) {
            View view = this.U;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchFinderCgiComponent", "showSearchCategory", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchFinderCgiComponent", "showSearchCategory", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            Iterator it = this.R.iterator();
            while (it.hasNext()) {
                ((MusicPickerSearchFragment) it.next()).k0(false);
            }
        }
    }
}
