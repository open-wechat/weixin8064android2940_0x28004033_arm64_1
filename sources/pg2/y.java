package pg2;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import bv4.n0;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareUIC;
import com.tencent.mm.plugin.finder.nearby.live.square.page.NearbyLiveSquareTabFragment;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.HardTouchableLayout;
import j42.c1;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import mh4.a1;
import ph5.c0;
import rg0.j1;
import s00.x0;
import sb0.n2;
import wq4.al2;
import wq4.i52;

/* loaded from: classes9.dex */
public final class y extends UIComponent {
    public boolean A;

    /* renamed from: d, reason: collision with root package name */
    public boolean f327072d;

    /* renamed from: e, reason: collision with root package name */
    public final List f327073e;

    /* renamed from: f, reason: collision with root package name */
    public g f327074f;

    /* renamed from: g, reason: collision with root package name */
    public int f327075g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f327076h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f327077i;

    /* renamed from: m, reason: collision with root package name */
    public byte[] f327078m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f327079n;

    /* renamed from: o, reason: collision with root package name */
    public int f327080o;

    /* renamed from: p, reason: collision with root package name */
    public String f327081p;

    /* renamed from: q, reason: collision with root package name */
    public String f327082q;

    /* renamed from: r, reason: collision with root package name */
    public String f327083r;

    /* renamed from: s, reason: collision with root package name */
    public String f327084s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f327085t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f327086u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f327087v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f327088w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f327089x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f327090y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f327091z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f327073e = new LinkedList();
        this.f327081p = "";
        this.f327082q = "";
        this.f327083r = "";
        this.f327084s = "";
        this.f327085t = oh5.h.a(new l(this));
        this.f327086u = oh5.h.a(new v(this));
        this.f327087v = oh5.h.a(new j(this));
        this.f327088w = oh5.h.a(new w(this));
        this.f327089x = oh5.h.a(new x(this));
        this.f327090y = oh5.h.a(new m(this));
    }

    public final void B3(List list) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        androidx.viewpager.widget.a adapter;
        View view;
        ViewPager viewPager = null;
        if (this.A) {
            m2.j("NearbyLiveSquareTabLayoutUIC", "buildTab hasBuildTab:" + this.A, null);
            return;
        }
        if (!this.f327091z) {
            m2.j("NearbyLiveSquareTabLayoutUIC", "buildTab onUserVisibleFocused:" + this.f327091z, null);
            return;
        }
        Fragment fragment = getFragment();
        kotlin.jvm.internal.o.d(fragment);
        if (fragment.isDetached()) {
            m2.j("NearbyLiveSquareTabLayoutUIC", "buildTab after fragment detached", null);
            return;
        }
        Fragment fragment2 = getFragment();
        kotlin.jvm.internal.o.d(fragment2);
        if (fragment2.getView() == null) {
            m2.j("NearbyLiveSquareTabLayoutUIC", "buildTab view is null", null);
            return;
        }
        boolean zIsEmpty = list.isEmpty();
        oh5.g gVar = this.f327089x;
        if (zIsEmpty) {
            m2.j("NearbyLiveSquareTabLayoutUIC", "buildTab liveTabList:" + list, null);
            ((FinderViewPager) ((oh5.n) gVar).getValue()).setVisibility(8);
            D3().setVisibility(8);
            return;
        }
        D3().setVisibility(0);
        ((FinderViewPager) ((oh5.n) gVar).getValue()).setVisibility(0);
        boolean z16 = this.f327072d;
        m2.j("NearbyLiveSquareTabLayoutUIC", "checkIfHideTabs isHideTabs:" + z16, null);
        D3().setVisibility(z16 ? 8 : 0);
        ((TextView) ((oh5.n) this.f327090y).getValue()).setVisibility(((LinkedList) this.f327073e).size() == 0 ? 0 : 8);
        Fragment fragment3 = getFragment();
        kotlin.jvm.internal.o.d(fragment3);
        al2 al2VarJ3 = ((jz) d05.z.f207384a.b(fragment3).a(jz.class)).J3();
        LinkedList linkedList = new LinkedList();
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            i52 i52Var = (i52) obj;
            Bundle bundle = new Bundle();
            bundle.putByteArray("nearby_live_square_tab_info_key", i52Var.toByteArray());
            bundle.putInt("key_from_comment_scene", al2VarJ3.getInteger(5));
            bundle.putString("key_click_tab_context_id", al2VarJ3.getString(2));
            Fragment fragment4 = getFragment();
            kotlin.jvm.internal.o.e(fragment4, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment");
            bundle.putString("key_click_tab_id", ((AbsNearByFragment) fragment4).getF114547q());
            bundle.putInt("key_use_dark_style", this.f327079n ? 1 : 0);
            bundle.putString("key_by_pass", this.f327081p);
            bundle.putBoolean("nearby_live_target_auto_refresh_params_key", this.f327076h);
            int i18 = this.f327075g;
            if ((i18 == 0 && i16 == 0) || i18 == i52Var.getInteger(0)) {
                bundle.putBoolean("nearby_live_target_auto_refresh_params_key", this.f327077i);
                bundle.putByteArray("nearby_live_target_last_buffer_params_key", this.f327078m);
            }
            NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment = new NearbyLiveSquareTabFragment(i52Var, null, 2, null);
            nearbyLiveSquareTabFragment.f114545o = String.valueOf(i52Var.getString(1));
            nearbyLiveSquareTabFragment.setArguments(bundle);
            linkedList.add(nearbyLiveSquareTabFragment);
            i16 = i17;
        }
        int i19 = 0;
        for (Object obj2 : linkedList) {
            int i26 = i19 + 1;
            if (i19 < 0) {
                c0.p();
                throw null;
            }
            NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment2 = (NearbyLiveSquareTabFragment) obj2;
            i iVar = new i(E3().l(), nearbyLiveSquareTabFragment2.f114546p, this.f327079n);
            String title = nearbyLiveSquareTabFragment2.f114545o;
            kotlin.jvm.internal.o.g(title, "title");
            TextView textView = iVar.f327052d;
            if (textView != null) {
                textView.setText(title);
            }
            iVar.f327050b = i19;
            i52 i52Var2 = nearbyLiveSquareTabFragment2.f114605s;
            iVar.f327051c = i52Var2 != null ? i52Var2.getInteger(0) : 0;
            E3().d(iVar.f327049a, false);
            i19 = i26;
        }
        E3().a(new k(this));
        Fragment fragment5 = getFragment();
        kotlin.jvm.internal.o.d(fragment5);
        NearbyLiveSquareUIC nearbyLiveSquareUIC = (NearbyLiveSquareUIC) d05.z.f207384a.b(fragment5).a(NearbyLiveSquareUIC.class);
        nearbyLiveSquareUIC.getClass();
        nearbyLiveSquareUIC.f114588p.addAll(list);
        LinkedList linkedList2 = nearbyLiveSquareUIC.f114587o;
        linkedList2.addAll(linkedList);
        Fragment fragment6 = nearbyLiveSquareUIC.getFragment();
        if (fragment6 != null && (view = fragment6.getView()) != null) {
            viewPager = (ViewPager) view.findViewById(R.id.p16);
        }
        if (viewPager != null) {
            Fragment fragment7 = nearbyLiveSquareUIC.getFragment();
            kotlin.jvm.internal.o.d(fragment7);
            FragmentManager childFragmentManager = fragment7.getChildFragmentManager();
            kotlin.jvm.internal.o.f(childFragmentManager, "getChildFragmentManager(...)");
            viewPager.setAdapter(new yf2.c(childFragmentManager, linkedList2));
            viewPager.addOnPageChangeListener(nearbyLiveSquareUIC.f114590r);
            viewPager.setOffscreenPageLimit(2);
            viewPager.post(new jg2.b(nearbyLiveSquareUIC, viewPager));
            int iIntValue = ((Number) a20.f118939a.Z0().p()).intValue();
            if (iIntValue > 0) {
                Context context = viewPager.getContext();
                try {
                    Field declaredField = ViewPager.class.getDeclaredField("mScroller");
                    kotlin.jvm.internal.o.f(declaredField, "getDeclaredField(...)");
                    declaredField.setAccessible(true);
                    declaredField.set(viewPager, new c1(context, iIntValue));
                } catch (Exception e16) {
                    m2.n("ViewPagerExt", e16, "", new Object[0]);
                }
            }
        }
        if (viewPager != null && (adapter = viewPager.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        this.A = true;
    }

    public final AbsNearByFragment C3() {
        if (getFragment() == null) {
            m2.s("NearbyLiveSquareTabLayoutUIC", "getActivityFragment return for fragment is null.", null);
            return null;
        }
        Fragment fragment = getFragment();
        kotlin.jvm.internal.o.d(fragment);
        if (fragment.getActivity() == null) {
            m2.s("NearbyLiveSquareTabLayoutUIC", "getActivityFragment return for activity is null.", null);
            return null;
        }
        Fragment fragment2 = getFragment();
        kotlin.jvm.internal.o.d(fragment2);
        return ((NearbyLiveSquareUIC) d05.z.f207384a.b(fragment2).a(NearbyLiveSquareUIC.class)).C3();
    }

    public final HardTouchableLayout D3() {
        return (HardTouchableLayout) ((oh5.n) this.f327086u).getValue();
    }

    public final TabLayout E3() {
        return (TabLayout) ((oh5.n) this.f327088w).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        int integer;
        byte[] byteArray;
        Fragment fragment = getFragment();
        kotlin.jvm.internal.o.d(fragment);
        Bundle arguments = getArguments();
        this.f327079n = arguments != null && arguments.getInt("key_use_dark_style", 1) == 1;
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString("key_by_pass") : null;
        if (string == null) {
            string = "";
        }
        this.f327081p = string;
        Bundle arguments3 = getArguments();
        String string2 = arguments3 != null ? arguments3.getString("key_feed_export_id") : null;
        if (string2 == null) {
            string2 = "";
        }
        this.f327082q = string2;
        Bundle arguments4 = getArguments();
        String string3 = arguments4 != null ? arguments4.getString("key_feed_nonce_id") : null;
        if (string3 == null) {
            string3 = "";
        }
        this.f327083r = string3;
        Bundle arguments5 = getArguments();
        String string4 = arguments5 != null ? arguments5.getString("key_page_title") : null;
        this.f327084s = string4 != null ? string4 : "";
        Bundle arguments6 = getArguments();
        this.f327080o = arguments6 != null ? arguments6.getInt("key_request_scene") : 0;
        m2.j("NearbyLiveSquareTabLayoutUIC", "onCreate isForceNightMode:" + this.f327079n + " fetchTabListScene:" + this.f327080o + " byPass:" + this.f327081p, null);
        boolean z16 = this.f327079n;
        oh5.g gVar = this.f327085t;
        if (z16) {
            ((ConstraintLayout) ((oh5.n) gVar).getValue()).setBackgroundColor(getResources().getColor(R.color.f35353u));
        } else {
            ((ConstraintLayout) ((oh5.n) gVar).getValue()).setBackgroundDrawable(getResources().getDrawable(R.drawable.asq));
        }
        View view = (View) ((oh5.n) this.f327087v).getValue();
        if (view != null) {
            if (((v4) ((x0) n0.c(x0.class))).je() && g12.g.f235098a.b()) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/live/square/tab/NearbyLiveSquareTabLayoutUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/nearby/live/square/tab/NearbyLiveSquareTabLayoutUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setOnClickListener(new n(this));
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/live/square/tab/NearbyLiveSquareTabLayoutUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/nearby/live/square/tab/NearbyLiveSquareTabLayoutUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        Bundle arguments7 = getArguments();
        if (arguments7 == null || (byteArray = arguments7.getByteArray("nearby_live_target_square_page_params_key")) == null) {
            integer = 0;
        } else {
            com.tencent.mm.protobuf.f from = new i52().parseFrom(byteArray);
            kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveTabInfo");
            integer = ((i52) from).getInteger(0);
        }
        this.f327075g = integer;
        Bundle arguments8 = getArguments();
        this.f327076h = arguments8 != null ? arguments8.getBoolean("nearby_live_all_auto_refresh_params_key", false) : false;
        Bundle arguments9 = getArguments();
        this.f327077i = arguments9 != null ? arguments9.getBoolean("nearby_live_target_auto_refresh_params_key", false) : false;
        Bundle arguments10 = getArguments();
        this.f327078m = arguments10 != null ? arguments10.getByteArray("nearby_live_target_last_buffer_params_key") : null;
        D3().setOnSingleClickListener(new p(this));
        D3().setOnDoubleClickListener(new r(this));
        View view2 = fragment.getView();
        View viewFindViewById = view2 != null ? view2.findViewById(R.id.afd) : null;
        d05.z zVar = d05.z.f207384a;
        ag2.m mVar = ((ng2.a) zVar.b(fragment).a(ng2.a.class)).f311136d;
        FinderViewPager finderViewPager = (FinderViewPager) ((oh5.n) this.f327089x).getValue();
        kotlin.jvm.internal.o.f(finderViewPager, "<get-viewPager>(...)");
        mVar.getClass();
        mVar.f3164c = viewFindViewById;
        mVar.f3165d = finderViewPager;
        int[] iArr = mVar.f3166e;
        finderViewPager.getLocationOnScreen(iArr);
        m2.j("FinderLivePageScrollGuideHelper", "setTargetView pos[" + iArr[0] + ", " + iArr[1] + "] targetView:" + finderViewPager, null);
        al2 al2VarJ3 = ((jz) zVar.b(fragment).a(jz.class)).J3();
        if (this.f327074f == null) {
            this.f327074f = new g(getContext(), this.f327080o, this.f327081p, this.f327082q, this.f327083r, this.f327084s);
        }
        boolean z17 = this.f327080o == 0;
        g gVar2 = this.f327074f;
        if (gVar2 != null) {
            gVar2.a(al2VarJ3, false, z17, new t(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        g gVar = this.f327074f;
        if (gVar != null) {
            j1.d().s(4210, gVar);
        }
        m2.j("NearbyLiveSquareTabLayoutUIC", "onDestroy", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        a1 a1Var;
        if (!(((v4) ((x0) n0.c(x0.class))).je() && g12.g.f235098a.b()) || (a1Var = (a1) n0.c(a1.class)) == null) {
            return;
        }
        ((n2) a1Var).da(125, getContext());
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        super.onUserVisibleFocused();
        this.f327091z = true;
        B3(this.f327073e);
        m2.j("NearbyLiveSquareTabLayoutUIC", "onUserVisibleFocused", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
        super.onUserVisibleUnFocused();
        this.f327091z = false;
    }
}
