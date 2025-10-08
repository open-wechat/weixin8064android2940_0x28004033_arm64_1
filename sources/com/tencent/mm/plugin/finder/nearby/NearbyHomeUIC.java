package com.tencent.mm.plugin.finder.nearby;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import cg2.e;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FinderTabSelectedEvent;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.extension.reddot.p9;
import com.tencent.mm.plugin.finder.extension.reddot.q9;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.nearby.live.localcity.NearbyLiveLocalCityFragment;
import com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareFragment;
import com.tencent.mm.plugin.finder.nearby.person.NearbyPersonFragment;
import com.tencent.mm.plugin.finder.nearby.video.NearbyVideoFragment;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import d05.z;
import dl.id;
import dz0.w6;
import g12.g;
import j42.c1;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import lq1.v;
import mz.m;
import nt0.kc;
import nt0.w1;
import nz.r;
import org.json.JSONException;
import ph5.c0;
import q5.b;
import qh2.x;
import rg0.j1;
import s00.x0;
import sh2.d;
import vf2.n;
import vf2.o0;
import vf2.p0;
import wq4.al2;
import yf2.c;
import yt4.e1;
import yt4.n0;
import zf2.a;

/* loaded from: classes9.dex */
public final class NearbyHomeUIC extends UIComponent {

    /* renamed from: d */
    public boolean f114536d;

    /* renamed from: e */
    public final ArrayList f114537e;

    /* renamed from: f */
    public int f114538f;

    /* renamed from: g */
    public int f114539g;

    /* renamed from: h */
    public a f114540h;

    /* renamed from: i */
    public final o0 f114541i;

    /* renamed from: m */
    public final IListener f114542m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyHomeUIC(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        ArrayList arrayListD = ((((long) w1.o()) & 512) > 0L ? 1 : ((((long) w1.o()) & 512) == 0L ? 0 : -1)) == 0 ? c0.d(new NearbyVideoFragment(), new NearbyLiveLocalCityFragment(), new NearbyPersonFragment()) : c0.d(new NearbyVideoFragment(), new NearbyLiveLocalCityFragment());
        this.f114537e = arrayListD;
        this.f114538f = 1;
        this.f114539g = 1002;
        this.f114541i = new o0(activity, this, arrayListD);
        final b0 b0Var = b0.f50648d;
        this.f114542m = new IListener<FinderTabSelectedEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.nearby.NearbyHomeUIC$eventListener$1
            {
                this.__eventId = -1371931232;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderTabSelectedEvent event = (FinderTabSelectedEvent) iEvent;
                o.g(event, "event");
                id idVar = event.f51675g;
                if (idVar == null) {
                    return true;
                }
                this.f114543d.E3(idVar.f213142a);
                return true;
            }
        };
    }

    public final AbsNearByFragment B3() {
        a aVar = this.f114540h;
        FinderViewPager finderViewPager = aVar != null ? aVar.f444594b : null;
        if (finderViewPager == null) {
            m2.e("NearbyHomeUIC", "[getActiveFragment] viewPager==null lastIndex=" + this.f114538f, null);
        }
        int currentItem = finderViewPager != null ? finderViewPager.getCurrentItem() : this.f114538f;
        if (currentItem < 0) {
            return null;
        }
        ArrayList arrayList = this.f114537e;
        if (currentItem >= arrayList.size() || arrayList.size() == 0) {
            return null;
        }
        return (AbsNearByFragment) arrayList.get(currentItem);
    }

    public final int C3(int i16) {
        Iterator it = this.f114537e.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i17 = -1;
                break;
            }
            if (((AbsNearByFragment) it.next()).f114546p == i16) {
                break;
            }
            i17++;
        }
        if (i17 >= 0) {
            return i17;
        }
        m2.e("Finder.HomeUIC", "[getIndex] type=" + i16 + " is invalid.", null);
        return 0;
    }

    public final void D3(int i16, boolean z16) {
        String str;
        switch (i16) {
            case 1001:
                str = ".ui.nearby.Live";
                break;
            case 1002:
                str = ".ui.nearby.FinderVideo";
                break;
            case 1003:
                str = ".ui.nearby.Person";
                break;
            default:
                str = null;
                break;
        }
        if (str != null) {
            if (!z16) {
                ((e1) ((n0) bv4.n0.c(n0.class))).lb(str);
            } else {
                this.f114539g = i16;
                ((e1) ((n0) bv4.n0.c(n0.class))).hb(str);
            }
        }
    }

    public final void E3(int i16) {
        int iC3 = C3(i16);
        StringBuilder sb6 = new StringBuilder("setCurrentTabIndex size:");
        ArrayList arrayList = this.f114537e;
        sb6.append(arrayList.size());
        sb6.append(" index:");
        sb6.append(iC3);
        sb6.append(" args:null");
        m2.j("NearbyHomeUIC", sb6.toString(), null);
        if (iC3 >= 0 && iC3 < arrayList.size()) {
            a aVar = this.f114540h;
            FinderViewPager finderViewPager = aVar != null ? aVar.f444594b : null;
            if (finderViewPager == null) {
                return;
            }
            finderViewPager.setCurrentItem(iC3);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.c6c;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        a aVar;
        FinderViewPager finderViewPager;
        vf2.n0 n0Var = vf2.n0.f381356a;
        int iB = n0Var.b();
        m2.j("NearbyHomeUIC", "[onCreate] targetTabType=" + iB, null);
        sh2.a aVar2 = d.f356473a;
        aVar2.c("nearbyHomeOnCreate");
        aVar2.f356462e = getActivity().hashCode();
        this.f114542m.alive();
        View viewFindViewById = findViewById(R.id.k60);
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        FinderViewPager finderViewPager2 = (FinderViewPager) b.a(viewFindViewById, R.id.p16);
        if (finderViewPager2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(R.id.p16)));
        }
        this.f114540h = new a(linearLayout, linearLayout, finderViewPager2);
        finderViewPager2.setEnableViewPagerScroll(true);
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        o.f(supportFragmentManager, "getSupportFragmentManager(...)");
        ArrayList arrayList = this.f114537e;
        finderViewPager2.setAdapter(new c(supportFragmentManager, arrayList));
        finderViewPager2.addOnPageChangeListener(this.f114541i);
        finderViewPager2.setOffscreenPageLimit(3);
        finderViewPager2.post(new p0(this, iB));
        int iIntValue = ((Number) a20.f118939a.Z0().p()).intValue();
        if (iIntValue > 0 && (aVar = this.f114540h) != null && (finderViewPager = aVar.f444594b) != null) {
            Context context = finderViewPager2.getContext();
            try {
                Field declaredField = ViewPager.class.getDeclaredField("mScroller");
                o.f(declaredField, "getDeclaredField(...)");
                declaredField.setAccessible(true);
                declaredField.set(finderViewPager, new c1(context, iIntValue));
            } catch (Exception e16) {
                m2.n("ViewPagerExt", e16, "", new Object[0]);
            }
        }
        AppCompatActivity activity = getActivity();
        o.g(activity, "activity");
        z zVar = z.f207384a;
        String str = ((jz) zVar.a(activity).a(jz.class)).f126832o;
        String str2 = str != null ? str : "";
        String enterClickTabContextID = n0Var.d() + '-' + kc.c();
        ((v4) ((x0) bv4.n0.c(x0.class))).Ca(getActivity(), null);
        ((m) ((r) bv4.n0.c(r.class))).da(str2);
        ((m) ((r) bv4.n0.c(r.class))).fa(enterClickTabContextID);
        x xVar = x.f337126a;
        o.g(enterClickTabContextID, "enterClickTabContextID");
        x.f337127b = str2;
        long jC = kc.c();
        x.f337128c = jC;
        x.f337129d = jC;
        this.f114536d = true;
        E3(iB);
        if (g.f235098a.b()) {
            m2.s("NearbyHomeUIC", "prepareLiveSquare not NearbyLiveSquareFragment", null);
        } else if (arrayList.get(1) instanceof NearbyLiveSquareFragment) {
            Object obj = arrayList.get(1);
            o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareFragment");
            ((NearbyLiveSquareFragment) obj).h0(getActivity());
            AppCompatActivity activity2 = getActivity();
            o.g(activity2, "activity");
            ((n) zVar.a(activity2).a(n.class)).E3();
        } else {
            m2.s("NearbyHomeUIC", "prepareLiveSquare return for !is NearbyLiveSquareFragment", null);
        }
        j1.u().d().x(y2.USERINFO_FINDER_ENTER_NEARBY_LONG_SYNC, Long.valueOf(kc.c()));
        ((w6) bv4.n0.c(w6.class)).ke().Q("NearbyEntrance");
        kq1.a aVar3 = (kq1.a) ((v) bv4.n0.c(v.class));
        aVar3.Rd(this, NearbyHomeUIC.class.getSimpleName());
        ((kq1.a) aVar3.Ld(this, qq1.c.NearbyHomeUI)).sd(this, qq1.a.NewNearBy);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        int iB;
        this.f114542m.dead();
        mh2.d.f304978a.g();
        vf2.n0 n0Var = vf2.n0.f381356a;
        if (this.f114536d) {
            AbsNearByFragment absNearByFragmentB3 = B3();
            iB = absNearByFragmentB3 != null ? absNearByFragmentB3.f114546p : 1001;
        } else {
            iB = n0Var.b();
        }
        m2.j("NearbyConfig", "saveExitTabType tabType:" + iB, null);
        j1.u().d().x(y2.USERINFO_FINDER_NEARBY_LAST_TAB_TYPE_INT_SYNC, Integer.valueOf(iB));
        j1.u().d().x(y2.USERINFO_FINDER_EXIT_NEARBY_LONG_SYNC, Long.valueOf(kc.c()));
        e eVar = e.f23654a;
        e.f23655b = false;
        e.f23656c.clear();
        synchronized (eVar.e()) {
            eVar.e().clear();
        }
        D3(this.f114539g, false);
        m2.j("NearbyHomeUIC", "onDestroy fragments:" + this.f114537e, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        m2.j("NearbyHomeUIC", "onPause()", null);
        AbsNearByFragment absNearByFragmentB3 = B3();
        if (absNearByFragmentB3 instanceof NearbyLiveSquareFragment) {
            return;
        }
        x.f337126a.d(absNearByFragmentB3);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws JSONException {
        String f114547q;
        m2.j("NearbyHomeUIC", "onResume()", null);
        x xVar = x.f337126a;
        x.f337129d = kc.c();
        d.f356473a.c("nearbyHomeOnResume");
        Activity context = getContext();
        o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        p9 p9Var = q9.f100003a;
        p9Var.n(1, al2VarJ3);
        AbsNearByFragment absNearByFragmentB3 = B3();
        if (absNearByFragmentB3 == null || (f114547q = absNearByFragmentB3.getF114602t()) == null) {
            f114547q = "";
        }
        p9Var.l(1, al2VarJ3, 0, f114547q);
        p9Var.m(1, al2VarJ3);
    }
}
