package ke2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.requestsong.FinderLiveRequestedSongPlayListTabView;
import com.tencent.mm.plugin.finder.live.widget.wu;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import od2.f9;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.x0;
import pp2.qa;
import wq4.sq1;
import yc2.i4;

/* loaded from: classes9.dex */
public final class k0 extends com.tencent.mm.plugin.finder.live.widget.d0 {
    public final k72.r0 H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public TabLayout f288879J;
    public ViewPager K;
    public wu L;
    public l0 M;
    public int N;
    public sq1 P;
    public final List Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Context context, k72.r0 controller) {
        super(context, false, null, 0.75f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.H = controller;
        this.Q = ph5.c0.i(new oh5.l(Integer.valueOf(R.string.f47704mo2), Integer.valueOf(R.string.f47705mo3)), new oh5.l(Integer.valueOf(R.string.f47702mo0), Integer.valueOf(R.string.f47703mo1)), new oh5.l(Integer.valueOf(R.string.mnm), Integer.valueOf(R.string.mnn)));
    }

    public static final void Q(k0 k0Var) {
        RecyclerView songRv;
        l0 l0Var = k0Var.M;
        if (l0Var != null) {
            x0 it = ji5.p.l(0, l0Var.getCount()).iterator();
            while (((ji5.j) it).f280347f) {
                int iB = it.b();
                FinderLiveRequestedSongPlayListTabView finderLiveRequestedSongPlayListTabView = (FinderLiveRequestedSongPlayListTabView) l0Var.f288885f.get(iB);
                if (finderLiveRequestedSongPlayListTabView != null && (songRv = finderLiveRequestedSongPlayListTabView.getSongRv()) != null) {
                    int i16 = iB == k0Var.N ? 0 : 8;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i16));
                    Collections.reverse(arrayList);
                    ie0.a.d(songRv, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestedPlayListPanel", "enableScrollForSelectedPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    songRv.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(songRv, "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestedPlayListPanel", "enableScrollForSelectedPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    songRv.setNestedScrollingEnabled(iB == k0Var.N);
                }
            }
        }
    }

    public static final void R(k0 k0Var, int i16, int i17) {
        List list = k0Var.Q;
        Context context = k0Var.f111497e;
        String string = i17 == 0 ? context.getString(((Number) ((oh5.l) list.get(i16)).f319908e).intValue()) : context.getString(((Number) ((oh5.l) list.get(i16)).f319907d).intValue(), String.valueOf(i17));
        kotlin.jvm.internal.o.d(string);
        TabLayout tabLayout = k0Var.f288879J;
        if (tabLayout == null) {
            kotlin.jvm.internal.o.o("tabLayout");
            throw null;
        }
        ea.i iVarK = tabLayout.k(i16);
        if (iVarK != null) {
            iVarK.f(string);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.I = rootView;
        P();
        View view = this.I;
        if (view == null) {
            kotlin.jvm.internal.o.o("myRoot");
            throw null;
        }
        View viewFindViewById = view.findViewById(R.id.f43529s92);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f288879J = (TabLayout) viewFindViewById;
        View view2 = this.I;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("myRoot");
            throw null;
        }
        View viewFindViewById2 = view2.findViewById(R.id.s_x);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        ViewPager viewPager = (ViewPager) viewFindViewById2;
        this.K = viewPager;
        viewPager.setOffscreenPageLimit(this.Q.size() - 1);
        View view3 = this.I;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("myRoot");
            throw null;
        }
        View viewFindViewById3 = view3.findViewById(R.id.rtg);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.L = new wu((ViewGroup) viewFindViewById3, this.H, this.E);
        kotlinx.coroutines.x0 x0Var = this.E;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new f0(this, null), 3, null);
        }
        kotlinx.coroutines.x0 x0Var2 = this.E;
        if (x0Var2 != null) {
            kotlinx.coroutines.l.d(x0Var2, null, null, new h0(this, null), 3, null);
        }
        wu wuVar = this.L;
        if (wuVar != null) {
            wuVar.e(1, f9.f318165q, 1, null);
        } else {
            kotlin.jvm.internal.o.o("singingSongWidget");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public boolean D() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void E() {
        super.E();
        wu wuVar = this.L;
        if (wuVar != null) {
            wuVar.c();
        } else {
            kotlin.jvm.internal.o.o("singingSongWidget");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void F() {
        super.F();
        wu wuVar = this.L;
        if (wuVar != null) {
            wuVar.c();
        } else {
            kotlin.jvm.internal.o.o("singingSongWidget");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void H() throws JSONException, Resources.NotFoundException {
        S(true);
        this.H.f4(3);
        wu wuVar = this.L;
        if (wuVar != null) {
            wuVar.e(2, f9.f318165q, 1, null);
        } else {
            kotlin.jvm.internal.o.o("singingSongWidget");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void I(com.tencent.mm.plugin.finder.live.widget.d0 d0Var, boolean z16, int i16) throws JSONException, Resources.NotFoundException {
        super.I(d0Var, z16, i16);
        S(false);
    }

    public final void S(boolean z16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", z16 ? 2 : 1);
        jSONObject.put("pos", 2);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, i4.Q1, jSONObject.toString(), null, 4, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void f() throws Resources.NotFoundException {
        List listI = ph5.c0.i(0, 1, 2);
        l0 l0Var = new l0(this.f111497e, listI);
        this.M = l0Var;
        ViewPager viewPager = this.K;
        if (viewPager == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        viewPager.setAdapter(l0Var);
        TabLayout tabLayout = this.f288879J;
        if (tabLayout == null) {
            kotlin.jvm.internal.o.o("tabLayout");
            throw null;
        }
        ViewPager viewPager2 = this.K;
        if (viewPager2 == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        tabLayout.setupWithViewPager(viewPager2);
        j0 j0Var = new j0(this, listI);
        ViewPager viewPager3 = this.K;
        if (viewPager3 == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        viewPager3.addOnPageChangeListener(j0Var);
        View view = this.I;
        if (view != null) {
            view.post(new i0(j0Var, this));
        } else {
            kotlin.jvm.internal.o.o("myRoot");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View j() {
        TextView textView = new TextView(this.f111497e);
        textView.setText(textView.getContext().getString(R.string.mnb));
        textView.setTextColor(textView.getContext().getColor(R.color.Link_100));
        textView.setTextSize(15.0f);
        sj.a(textView);
        return textView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.dsm;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public String y() {
        String string = this.f111497e.getString(R.string.mnk);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
