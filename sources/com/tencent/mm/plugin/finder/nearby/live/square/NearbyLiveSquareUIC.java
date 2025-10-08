package com.tencent.mm.plugin.finder.nearby.live.square;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FinderTabSelectedEvent;
import com.tencent.mm.plugin.finder.assist.i9;
import com.tencent.mm.plugin.finder.nearby.live.square.page.NearbyLiveSquareTabFragment;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import d05.z;
import dl.id;
import ig2.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import jg2.c;
import jg2.d;
import jg2.e;
import kd2.g;
import kotlin.jvm.internal.o;
import mz.m;
import nt0.kc;
import nz.r;
import qh2.x;
import wq4.i52;

/* loaded from: classes9.dex */
public final class NearbyLiveSquareUIC extends UIComponent {

    /* renamed from: d */
    public FinderViewPager f114579d;

    /* renamed from: e */
    public boolean f114580e;

    /* renamed from: f */
    public a f114581f;

    /* renamed from: g */
    public g f114582g;

    /* renamed from: h */
    public i52 f114583h;

    /* renamed from: i */
    public long f114584i;

    /* renamed from: m */
    public String f114585m;

    /* renamed from: n */
    public int f114586n;

    /* renamed from: o */
    public final LinkedList f114587o;

    /* renamed from: p */
    public final LinkedList f114588p;

    /* renamed from: q */
    public boolean f114589q;

    /* renamed from: r */
    public final c f114590r;

    /* renamed from: s */
    public final IListener f114591s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyLiveSquareUIC(MMFragmentActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f114584i = -1L;
        this.f114585m = "";
        this.f114586n = -1;
        LinkedList linkedList = new LinkedList();
        this.f114587o = linkedList;
        this.f114588p = new LinkedList();
        this.f114590r = new c(this, getActivity(), linkedList);
        final b0 b0Var = b0.f50648d;
        this.f114591s = new IListener<FinderTabSelectedEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareUIC$eventListener$1
            {
                this.__eventId = -1371931232;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Resources.NotFoundException {
                FinderTabSelectedEvent event = (FinderTabSelectedEvent) iEvent;
                o.g(event, "event");
                id idVar = event.f51675g;
                if (idVar == null) {
                    return true;
                }
                this.f114592d.F3(idVar.f213142a);
                return true;
            }
        };
    }

    public static final void B3(NearbyLiveSquareUIC nearbyLiveSquareUIC) {
        String strX;
        Fragment fragment = nearbyLiveSquareUIC.getFragment();
        o.d(fragment);
        String str = ((jz) z.f207384a.b(fragment).a(jz.class)).f126832o;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        Intent intent = new Intent();
        intent.putExtra("key_context_id", str);
        intent.putExtra("key_click_tab_context_id", hg2.a.f261457c);
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragmentC3 = nearbyLiveSquareUIC.C3();
        if (nearbyLiveSquareTabFragmentC3 != null && (strX = nearbyLiveSquareTabFragmentC3.X()) != null) {
            str2 = strX;
        }
        intent.putExtra("key_click_sub_tab_context_id", str2);
        a aVar = nearbyLiveSquareUIC.f114581f;
        if (aVar != null) {
            aVar.a(intent);
        } else {
            o.o("liveSearchHelper");
            throw null;
        }
    }

    public static void G3(NearbyLiveSquareUIC nearbyLiveSquareUIC, int i16, boolean z16, Bundle bundle, int i17, Object obj) throws Resources.NotFoundException {
        if ((i17 & 2) != 0) {
            z16 = true;
        }
        if ((i17 & 4) != 0) {
            bundle = null;
        }
        StringBuilder sb6 = new StringBuilder("setCurrentTabIndex size:");
        LinkedList linkedList = nearbyLiveSquareUIC.f114587o;
        sb6.append(linkedList.size());
        sb6.append(" index:");
        sb6.append(i16);
        sb6.append(" withAnim:");
        sb6.append(z16);
        sb6.append(" args:");
        sb6.append(bundle);
        m2.j("NearbyLiveSquareUIC", sb6.toString(), null);
        if (i16 >= 0 && i16 < linkedList.size()) {
            if (bundle != null) {
                ((NearbyLiveSquareTabFragment) linkedList.get(i16)).getClass();
            }
            FinderViewPager finderViewPager = nearbyLiveSquareUIC.f114579d;
            if (finderViewPager != null) {
                finderViewPager.setCurrentItem(i16, z16);
            }
        }
    }

    public final NearbyLiveSquareTabFragment C3() {
        FinderViewPager finderViewPager;
        Fragment fragment = getFragment();
        o.d(fragment);
        int currentItem = (fragment.getView() == null || (finderViewPager = this.f114579d) == null) ? this.f114586n : finderViewPager.getCurrentItem();
        if (currentItem >= 0) {
            LinkedList linkedList = this.f114587o;
            if (currentItem < linkedList.size() && linkedList.size() != 0) {
                return (NearbyLiveSquareTabFragment) linkedList.get(currentItem);
            }
        }
        return null;
    }

    public final int D3() {
        i52 i52Var;
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragmentC3 = C3();
        int integer = 0;
        if (nearbyLiveSquareTabFragmentC3 != null && (i52Var = nearbyLiveSquareTabFragmentC3.f114605s) != null) {
            integer = i52Var.getInteger(0);
        }
        return E3(integer);
    }

    public final int E3(int i16) {
        Iterator it = this.f114588p.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i17 = -1;
                break;
            }
            if (((i52) it.next()).getInteger(0) == i16) {
                break;
            }
            i17++;
        }
        if (i17 >= 0) {
            return i17;
        }
        m2.e("NearbyLiveSquareUIC", "[getIndex] tabId=" + i16 + " is invalid.", null);
        return 0;
    }

    public final void F3(int i16) throws Resources.NotFoundException {
        FinderViewPager finderViewPager;
        int iE3 = E3(i16);
        if (!(iE3 >= 0 && iE3 < this.f114587o.size()) || (finderViewPager = this.f114579d) == null) {
            return;
        }
        finderViewPager.setCurrentItem(iE3);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.c79;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (this.f114582g != null) {
            return;
        }
        o.o("livePostHelper");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        i52 i52Var;
        String string;
        byte[] byteArray;
        View view;
        View view2;
        View view3;
        Bundle arguments = getArguments();
        this.f114589q = arguments != null && arguments.getInt("key_use_dark_style", 1) == 1;
        Fragment fragment = getFragment();
        this.f114579d = (fragment == null || (view3 = fragment.getView()) == null) ? null : (FinderViewPager) view3.findViewById(R.id.p16);
        Fragment fragment2 = getFragment();
        View viewFindViewById = (fragment2 == null || (view2 = fragment2.getView()) == null) ? null : view2.findViewById(R.id.afd);
        if (this.f114589q) {
            FinderViewPager finderViewPager = this.f114579d;
            if (finderViewPager != null) {
                finderViewPager.setBackgroundColor(getResources().getColor(R.color.u));
            }
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(getResources().getColor(R.color.u));
            }
        } else {
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(getResources().getColor(R.color.BW_93));
            }
            FinderViewPager finderViewPager2 = this.f114579d;
            if (finderViewPager2 != null) {
                finderViewPager2.setBackgroundColor(getResources().getColor(R.color.BW_100));
            }
        }
        Fragment fragment3 = getFragment();
        this.f114579d = (fragment3 == null || (view = fragment3.getView()) == null) ? null : (FinderViewPager) view.findViewById(R.id.p16);
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (byteArray = arguments2.getByteArray("nearby_live_target_square_page_params_key")) == null) {
            i52Var = null;
        } else {
            f from = new i52().parseFrom(byteArray);
            o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveTabInfo");
            i52Var = (i52) from;
        }
        this.f114583h = i52Var;
        Bundle arguments3 = getArguments();
        this.f114584i = arguments3 != null ? arguments3.getLong("nearby_live_target_object_id_params_key", -1L) : -1L;
        Bundle arguments4 = getArguments();
        String str = "";
        String string2 = arguments4 != null ? arguments4.getString("nearby_live_target_nonce_id_params_key", "") : null;
        if (string2 == null) {
            string2 = "";
        }
        this.f114585m = string2;
        StringBuilder sb6 = new StringBuilder("onCreate targetTabInfo=");
        i52 i52Var2 = this.f114583h;
        sb6.append(i52Var2 != null ? Integer.valueOf(i52Var2.getInteger(0)) : null);
        sb6.append('-');
        i52 i52Var3 = this.f114583h;
        sb6.append(i52Var3 != null ? i52Var3.getString(1) : null);
        sb6.append(" targetObjectId:");
        sb6.append(this.f114584i);
        sb6.append(" targetObjectNonceId:");
        sb6.append(this.f114585m);
        m2.j("NearbyLiveSquareUIC", sb6.toString(), null);
        this.f114591s.alive();
        this.f114582g = new g(getActivity());
        this.f114581f = new a(getActivity());
        FinderViewPager finderViewPager3 = this.f114579d;
        if (finderViewPager3 != null) {
            finderViewPager3.setEnableViewPagerScroll(true);
        }
        this.f114580e = true;
        Fragment fragment4 = getFragment();
        o.d(fragment4);
        z zVar = z.f207384a;
        String str2 = ((jz) zVar.b(fragment4).a(jz.class)).f126832o;
        if (str2 == null) {
            str2 = "";
        }
        String enterClickTabContextID = "1001-" + kc.c();
        View viewFindViewById2 = getActivity().findViewById(R.id.meo);
        if (viewFindViewById2 != null) {
            if (g12.g.f235098a.b()) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/live/square/NearbyLiveSquareUIC", "initSearchItem", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/nearby/live/square/NearbyLiveSquareUIC", "initSearchItem", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setOnClickListener(new d(this));
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/live/square/NearbyLiveSquareUIC", "initSearchItem", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/nearby/live/square/NearbyLiveSquareUIC", "initSearchItem", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        View viewFindViewById3 = getActivity().findViewById(R.id.md6);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(new e(this));
        }
        ((m) ((r) n0.c(r.class))).da(str2);
        ((m) ((r) n0.c(r.class))).fa(enterClickTabContextID);
        x xVar = x.f337126a;
        o.g(enterClickTabContextID, "enterClickTabContextID");
        x.f337127b = str2;
        long jC = kc.c();
        x.f337128c = jC;
        x.f337129d = jC;
        if (getFragment() instanceof NearbyLiveSquareFragment) {
            Fragment fragment5 = getFragment();
            o.e(fragment5, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareFragment");
            String str3 = ((jz) zVar.b((NearbyLiveSquareFragment) fragment5).a(jz.class)).f126836q;
            if (str3 == null) {
                str3 = "";
            }
            Bundle arguments5 = getArguments();
            if (arguments5 != null && (string = arguments5.getString("key_by_pass")) != null) {
                str = string;
            }
            hg2.a aVar = hg2.a.f261455a;
            Fragment fragment6 = getFragment();
            o.e(fragment6, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareFragment");
            aVar.a(str2, (NearbyLiveSquareFragment) fragment6, str3, str);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        g gVar = this.f114582g;
        if (gVar == null) {
            o.o("livePostHelper");
            throw null;
        }
        m2.j("Finder.FinderLivePostForNearby", "reset()", null);
        i9 i9Var = gVar.f288465e;
        if (i9Var != null) {
            i9Var.f96778e = 0;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onPreDestroyed() {
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragmentC3;
        i52 i52Var;
        super.onPreDestroyed();
        cg2.e eVar = cg2.e.f23654a;
        cg2.e.f23655b = false;
        cg2.e.f23656c.clear();
        synchronized (eVar.e()) {
            eVar.e().clear();
        }
        vf2.n0 n0Var = vf2.n0.f381356a;
        int integer = (!this.f114580e || (nearbyLiveSquareTabFragmentC3 = C3()) == null || (i52Var = nearbyLiveSquareTabFragmentC3.f114605s) == null) ? 0 : i52Var.getInteger(0);
        Fragment fragment = getFragment();
        int i16 = fragment != null ? ((jz) z.f207384a.b(fragment).a(jz.class)).f126830m : 0;
        m2.j("NearbyConfig", "saveExitLiveTabId tabId:" + integer + " commentScene: " + i16, null);
        vf2.n0.f381358c = SystemClock.elapsedRealtime();
        vf2.n0.f381359d.put(i16, Integer.valueOf(integer));
        hg2.a.f261456b = "";
        hg2.a.f261458d = "";
        hg2.a.f261457c = "";
        hg2.a.f261459e = true;
        hg2.a.f261463i = false;
        hg2.a.f261460f = "";
        hg2.a.f261461g = -1;
        hg2.a.f261462h = -1;
        this.f114591s.dead();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        if (this.f114582g == null) {
            o.o("livePostHelper");
            throw null;
        }
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragmentC3 = C3();
        if (nearbyLiveSquareTabFragmentC3 != null) {
            nearbyLiveSquareTabFragmentC3.onRequestPermissionsResult(i16, permissions, grantResults);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        FinderViewPager finderViewPager;
        if (!y72.e.f432722a.c() || (finderViewPager = this.f114579d) == null) {
            return;
        }
        finderViewPager.setNeedInterceptFitWindow(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyLiveSquareUIC(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
        this.f114584i = -1L;
        this.f114585m = "";
        this.f114586n = -1;
        LinkedList linkedList = new LinkedList();
        this.f114587o = linkedList;
        this.f114588p = new LinkedList();
        this.f114590r = new c(this, getActivity(), linkedList);
        final b0 b0Var = b0.f50648d;
        this.f114591s = new IListener<FinderTabSelectedEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareUIC$eventListener$1
            {
                this.__eventId = -1371931232;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Resources.NotFoundException {
                FinderTabSelectedEvent event = (FinderTabSelectedEvent) iEvent;
                o.g(event, "event");
                id idVar = event.f51675g;
                if (idVar == null) {
                    return true;
                }
                this.f114592d.F3(idVar.f213142a);
                return true;
            }
        };
    }
}
