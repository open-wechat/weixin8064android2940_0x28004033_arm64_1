package com.tencent.mm.plugin.finder.nearby.person;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.LbsSayHiEvent;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.plugin.finder.extension.reddot.p9;
import com.tencent.mm.plugin.finder.extension.reddot.q9;
import com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.report.service.c1;
import com.tencent.mm.plugin.report.service.f0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.w7;
import com.tencent.mm.storage.x7;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import d05.u;
import g70.f;
import h70.j;
import ie0.a;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import lh2.b;
import lh2.c;
import lh2.h;
import lh2.m;
import lh2.n;
import lh2.q;
import lh2.s;
import lh2.t;
import lh2.v;
import lh2.x;
import lh2.y;
import nt0.na;
import o20.g;
import oq4.l;
import org.json.JSONException;
import pp2.f5;
import r53.i3;
import rg0.j1;
import rt.a0;
import rt.z;
import ru0.e;
import ru0.p;
import to2.c0;
import tw4.t0;
import ur.d;
import vr.v1;
import wq4.fy5;
import wq4.pv3;
import yt4.e1;
import yt4.g0;
import yt4.h0;
import yt4.n0;

/* loaded from: classes9.dex */
public final class NearbyPersonV1UIC extends c {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public i1 H;
    public final IListener I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f115154J;

    /* renamed from: g, reason: collision with root package name */
    public ViewGroup f115155g;

    /* renamed from: h, reason: collision with root package name */
    public ListView f115156h;

    /* renamed from: i, reason: collision with root package name */
    public View f115157i;

    /* renamed from: m, reason: collision with root package name */
    public r3 f115158m;

    /* renamed from: n, reason: collision with root package name */
    public h f115159n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f115160o;

    /* renamed from: p, reason: collision with root package name */
    public List f115161p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f115162q;

    /* renamed from: r, reason: collision with root package name */
    public int f115163r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f115164s;

    /* renamed from: t, reason: collision with root package name */
    public e f115165t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f115166u;

    /* renamed from: v, reason: collision with root package name */
    public b f115167v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f115168w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f115169x;

    /* renamed from: y, reason: collision with root package name */
    public final ru0.c f115170y;

    /* renamed from: z, reason: collision with root package name */
    public long f115171z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyPersonV1UIC(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        new LinkedList();
        this.f115161p = new LinkedList();
        this.f115163r = 1;
        this.f115170y = new q(this);
        this.D = true;
        this.E = true;
        this.G = true;
        final b0 b0Var = b0.f50648d;
        this.I = new IListener<LbsSayHiEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC$sayHiListener$1
            {
                this.__eventId = -772738789;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LbsSayHiEvent event = (LbsSayHiEvent) iEvent;
                o.g(event, "event");
                x3.h(new v(this.f115172d));
                return false;
            }
        };
    }

    public static final void B3(NearbyPersonV1UIC nearbyPersonV1UIC) {
        nearbyPersonV1UIC.getClass();
        if (!((c0) ((b32.i1) u.f207372a.e(f5.class).c(b32.i1.class))).A3()) {
            nearbyPersonV1UIC.K3();
            nearbyPersonV1UIC.I3();
            return;
        }
        if (!((e1) ((n0) bv4.n0.c(n0.class))).ga(h0.LOCAION, g0.f439609t, new m(nearbyPersonV1UIC))) {
            nearbyPersonV1UIC.E3();
            return;
        }
        m2.j("NearbyPersonUIC", "handleOnStartLoadData return for permission:" + nearbyPersonV1UIC.f115154J, null);
    }

    public final boolean C3() {
        boolean zA3 = ((c0) ((b32.i1) u.f207372a.e(f5.class).c(b32.i1.class))).A3();
        this.f115154J = zA3;
        return zA3;
    }

    public final void D3() {
        if (!this.F) {
            m2.j("NearbyPersonUIC", "shouldTryRequestFirstPageAgain return for isOnResume:" + this.F, null);
            return;
        }
        if (!this.C) {
            m2.j("NearbyPersonUIC", "shouldTryRequestFirstPageAgain return for isOnUserVisibleFocused:" + this.C, null);
            return;
        }
        if (this.f115154J) {
            m2.j("NearbyPersonUIC", "shouldTryRequestFirstPageAgain return for lastOnPauseHasPermission:" + this.f115154J, null);
            return;
        }
        if (!((c0) ((b32.i1) u.f207372a.e(f5.class).c(b32.i1.class))).A3()) {
            m2.j("NearbyPersonUIC", "shouldTryRequestFirstPageAgain return for permission:" + this.f115154J, null);
            return;
        }
        m2.j("NearbyPersonUIC", "shouldTryRequestFirstPageAgain requestInit", null);
        m2.s("NearbyPersonUIC", "dismissPermissionView", null);
        View viewFindViewById = getRootView().findViewById(R.id.hzf);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC", "dismissPermissionView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewFindViewById, "com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC", "dismissPermissionView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        E3();
    }

    public final void E3() {
        int iO;
        Map map;
        m2.j("NearbyPersonUIC", "fetchDataInternal hasLoadData:" + this.A, null);
        if (this.A) {
            return;
        }
        L3();
        if (k2.l()) {
            Map mapC = da.c(((oy1.e) ((e0) bv4.n0.c(e0.class))).Fa(d0.clicfg_nearby_ad, "", true), "lbsads", null);
            if (mapC != null && (iO = x8.O((String) mapC.get(".lbsads.$count"), 0)) > 0) {
                int i16 = 0;
                while (true) {
                    map = this.f298127f;
                    if (i16 >= iO) {
                        break;
                    }
                    StringBuilder sb6 = new StringBuilder(".lbsads.lbsad");
                    sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
                    String string = sb6.toString();
                    lh2.a aVar = new lh2.a();
                    aVar.f298107a = (String) mapC.get(string + ".$id");
                    aVar.f298108b = x8.O((String) mapC.get(string + ".$pos"), 0);
                    aVar.f298109c = x8.O((String) mapC.get(string + ".$close_times"), 0);
                    aVar.f298110d = x8.O((String) mapC.get(string + ".$show_times"), Integer.MAX_VALUE);
                    aVar.f298111e = (String) mapC.get(string + ".name");
                    aVar.f298112f = (String) mapC.get(string + ".desc");
                    aVar.f298113g = (String) mapC.get(string + ".icon");
                    aVar.f298114h = x8.O((String) mapC.get(string + ".jump.$type"), 0);
                    aVar.f298115i = (String) mapC.get(string + ".jump");
                    String str = aVar.f298107a;
                    o.d(str);
                    ((HashMap) map).put(str, aVar);
                    i16++;
                }
                String str2 = (String) j1.u().d().m(y2.USERINFO_NEAR_BY_AD_STRING_SYNC, null);
                if (str2 != null) {
                    for (String str3 : (String[]) wk5.n0.b0(str2, new String[]{"\\|"}, false, 0, 6, null).toArray(new String[0])) {
                        String[] strArr = (String[]) wk5.n0.b0(str3, new String[]{":"}, false, 0, 6, null).toArray(new String[0]);
                        if (strArr.length == 3) {
                            lh2.a aVar2 = (lh2.a) ((HashMap) map).get(strArr[0]);
                            if (aVar2 != null) {
                                aVar2.f298116j = x8.O(strArr[1], 0);
                                aVar2.f298117k = x8.O(strArr[2], 0);
                            }
                        }
                    }
                }
            }
        }
        this.A = true;
    }

    public final boolean F3(pv3 pv3Var) {
        fy5 fy5Var = pv3Var.f407704w;
        return fy5Var != null && (fy5Var.f399500d & 1) > 0;
    }

    public final void G3() {
        int i16;
        LinkedList linkedList = new LinkedList();
        int size = this.f115161p.size();
        int i17 = 0;
        int i18 = 0;
        while (true) {
            if (i18 >= size) {
                break;
            }
            if (!(((pv3) this.f115161p.get(i18)).f407694m == 10000)) {
                linkedList.add(this.f115161p.get(i18));
            }
            i18++;
        }
        this.f115161p.clear();
        this.f115161p = linkedList;
        m2.j("NearbyPersonUIC", "mergeADItemList friendList size:" + this.f115161p.size(), null);
        boolean zIsEmpty = this.f115161p.isEmpty() ^ true;
        Map map = this.f298127f;
        for (String str : ((HashMap) map).keySet()) {
            if (zIsEmpty) {
                lh2.a aVar = (lh2.a) ((HashMap) map).get(str);
                o.d(aVar);
                if (!aVar.f298119m && ((i16 = aVar.f298109c) < 1 || aVar.f298116j < i16)) {
                    if (aVar.f298117k < aVar.f298110d) {
                        List list = this.f115161p;
                        int i19 = aVar.f298108b;
                        int size2 = (i19 < 0 || i19 > list.size()) ? this.f115161p.size() : aVar.f298108b + i17;
                        String str2 = aVar.f298107a;
                        String str3 = aVar.f298113g;
                        String str4 = aVar.f298111e;
                        String str5 = aVar.f298112f;
                        String str6 = aVar.f298115i;
                        ((d60.e) ((e60.e) bv4.n0.c(e60.e.class))).getClass();
                        sb3.c cVar = new sb3.c();
                        cVar.f407694m = 10000;
                        cVar.f407688d = str2;
                        cVar.f407707z = str3;
                        cVar.f407693i = str5;
                        cVar.f407689e = str4;
                        cVar.f407690f = str6;
                        list.add(size2, cVar);
                        i17++;
                    }
                }
            }
        }
    }

    public final void I3() {
        boolean zGa;
        Object objL = j1.u().d().l(274436, null);
        if (cv0.c.f(objL instanceof String ? (String) objL : null)) {
            j jVar = (j) bv4.n0.c(j.class);
            AppCompatActivity activity = getActivity();
            ((f) jVar).getClass();
            zGa = pp4.u.d(activity, "android.permission.ACCESS_FINE_LOCATION", true);
            if (!zGa) {
                if (j1.u().d().o(y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC, false)) {
                    j jVar2 = (j) bv4.n0.c(j.class);
                    AppCompatActivity activity2 = getActivity();
                    ((f) jVar2).getClass();
                    pp4.u.i(activity2, "android.permission.ACCESS_FINE_LOCATION", ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS);
                } else {
                    dr.c0 c0Var = (dr.c0) bv4.n0.c(dr.c0.class);
                    AppCompatActivity activity3 = getActivity();
                    String string = getActivity().getString(R.string.f48233gh2, k2.d());
                    ((cr.a) c0Var).getClass();
                    c01.b.c(activity3, string, 30764, true);
                }
            }
        } else {
            zGa = ((f) ((j) bv4.n0.c(j.class))).ga(getActivity(), new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS, null, null);
        }
        m2.j("NearbyPersonUIC", "requestLocationPermission checkLocation:" + zGa, null);
    }

    public final void J3() {
        m2.j("NearbyPersonUIC", "showLbsTips", null);
        e60.e eVar = (e60.e) bv4.n0.c(e60.e.class);
        AppCompatActivity activity = getActivity();
        ((d60.e) eVar).getClass();
        ((d) ((v1) bv4.n0.c(v1.class))).f375172d.e(activity);
    }

    public final void K3() {
        m2.s("NearbyPersonUIC", "showNoPermissionView", null);
        View viewFindViewById = getRootView().findViewById(R.id.hzf);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC", "showPermissionView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewFindViewById, "com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC", "showPermissionView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getRootView().findViewById(R.id.hzg).setOnClickListener(new lh2.e0(this));
    }

    public final void L3() {
        j1.d().a(148, this);
        j1.d().a(1087, this);
        this.f115158m = tw4.e1.P(getActivity(), getString(R.string.f46545yv), getString(R.string.h69), true, true, new lh2.d0(this));
        this.f115166u = false;
        this.f115169x = false;
        ((n20.e) ((g) bv4.n0.c(g.class))).getClass();
        p pVarD = p.d();
        this.f115165t = pVarD;
        if (pVarD != null) {
            pVarD.j(this.f115170y, true, false, false);
        }
        c1.e(22, 10);
    }

    public final void M3() {
        ((d60.e) ((e60.e) bv4.n0.c(e60.e.class))).getClass();
        if (!oo4.a.c()) {
            ((d60.e) ((e60.e) bv4.n0.c(e60.e.class))).getClass();
            if (!oo4.a.b()) {
                return;
            }
        }
        View view = null;
        if (this.f115157i != null) {
            ListView listView = this.f115156h;
            o.d(listView);
            listView.removeHeaderView(this.f115157i);
            this.f115157i = null;
        }
        View viewInflate = View.inflate(getActivity(), R.layout.c6_, null);
        View viewFindViewById = viewInflate.findViewById(R.id.m9z);
        o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById;
        j1.b().c();
        int iE1 = ((x7) ((u1) ((i3) j1.s(i3.class))).Ca()).e1();
        if (iE1 == 0) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC", "getSayHiLayout", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewInflate, "com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC", "getSayHiLayout", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            a.d(viewInflate, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC", "getSayHiLayout", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(viewInflate, "com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC", "getSayHiLayout", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setText(getActivity().getResources().getQuantityString(R.plurals.f45664a1, iE1, Integer.valueOf(iE1)));
            View viewFindViewById2 = viewInflate.findViewById(R.id.f42245jd0);
            o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
            ImageView imageView = (ImageView) viewFindViewById2;
            w7 w7VarD1 = ((x7) ((u1) ((i3) j1.s(i3.class))).Ca()).d1();
            if (w7VarD1 != null) {
                ((w) ((z) bv4.n0.c(z.class))).aa(imageView, w7VarD1.field_sayhiuser);
            }
            viewInflate.setOnClickListener(new lh2.j(this));
            qh2.u.f337101a.b(11L);
            view = viewInflate;
        }
        this.f115157i = view;
        if (view != null) {
            ListView listView2 = this.f115156h;
            o.d(listView2);
            listView2.addHeaderView(this.f115157i);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.c7d;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws NumberFormatException {
        f0.a(11);
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("LBSShowBindPhone");
        if (strD != null) {
            if (strD.length() > 0) {
                try {
                    Integer numValueOf = Integer.valueOf(strD);
                    o.d(numValueOf);
                    numValueOf.intValue();
                } catch (Exception unused) {
                }
            }
        }
        this.f115163r = x8.j1((Integer) j1.u().d().l(16386, null), 1);
        this.f115159n = new h(this, getActivity());
        ListView listView = (ListView) getRootView().findViewById(R.id.k5q);
        this.f115156h = listView;
        if (listView != null) {
            if (this.f115155g == null) {
                LinearLayout linearLayout = new LinearLayout(getActivity());
                this.f115155g = linearLayout;
                linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
                ViewGroup viewGroup = this.f115155g;
                o.e(viewGroup, "null cannot be cast to non-null type android.widget.LinearLayout");
                ((LinearLayout) viewGroup).setGravity(17);
            }
            this.f115160o = true;
            listView.addHeaderView(this.f115155g);
        }
        ListView listView2 = this.f115156h;
        if (listView2 != null) {
            listView2.setAdapter((ListAdapter) this.f115159n);
        }
        ListView listView3 = this.f115156h;
        if (listView3 != null) {
            listView3.setOnItemClickListener(new n(this));
        }
        ListView listView4 = this.f115156h;
        if (listView4 != null) {
            listView4.setOnTouchListener(new lh2.o(this));
        }
        this.f115171z = System.currentTimeMillis();
        C3();
        m2.j("NearbyPersonUIC", "onCreate", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        rw4.g gVar;
        f0.e(11);
        j1.d().s(148, this);
        j1.d().s(1087, this);
        m2.j("NearbyPersonUIC", "dismissTipDialog", null);
        r3 r3Var = this.f115158m;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f115158m = null;
        e eVar = this.f115165t;
        if (eVar != null) {
            ((p) eVar).k(this.f115170y);
        }
        ((w) ((a0) bv4.n0.c(a0.class))).getClass();
        b1.aa().a();
        h hVar = this.f115159n;
        if (hVar != null && (gVar = hVar.f298140e) != null) {
            gVar.a();
            hVar.f298140e = null;
        }
        if (((LinkedList) this.f115161p).size() > 0) {
            String string = "";
            for (lh2.a aVar : ((HashMap) this.f298127f).values()) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string);
                sb6.append('|');
                sb6.append(aVar.f298107a);
                sb6.append(':');
                sb6.append(aVar.f298116j);
                sb6.append(':');
                int i16 = aVar.f298117k + 1;
                aVar.f298117k = i16;
                sb6.append(i16);
                string = sb6.toString();
            }
            j1.u().d().x(y2.USERINFO_NEAR_BY_AD_STRING_SYNC, string);
        }
        qh2.u.c(qh2.u.f337101a, null, null, null, null, 0L, 100L, 0L, 0L, 0L, 0L, 0L, 0L, System.currentTimeMillis() - this.f115171z, 4063, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        m2.j("NearbyPersonUIC", "onPause", null);
        e eVar = this.f115165t;
        if (eVar != null) {
            ((p) eVar).k(this.f115170y);
        }
        this.I.dead();
        this.f115169x = true;
        this.F = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        m2.j("NearbyPersonUIC", "onRequestPermissionsResult requestCode:" + i16 + " grantResults[0]:" + grantResults[0], null);
        if (i16 == 79 || i16 == 153) {
            if (grantResults[0] == 0) {
                D3();
            } else {
                m2.j(NearbyVideoPresenter.TAG, "onRequestPermissionsResult return for grant.", null);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        m2.j("NearbyPersonUIC", "onResume", null);
        this.F = true;
        if (!this.G) {
            D3();
        }
        M3();
        h hVar = this.f115159n;
        o.d(hVar);
        hVar.notifyDataSetChanged();
        j1.b().c();
        if (((x7) ((u1) ((i3) j1.s(i3.class))).Ca()).e1() == 0) {
            ListView listView = this.f115156h;
            o.d(listView);
            listView.removeHeaderView(null);
        }
        this.I.alive();
        this.f115169x = false;
        this.G = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0348  */
    @Override // lh2.c, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r24, int r25, java.lang.String r26, com.tencent.mm.modelbase.n1 r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 884
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        C3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() throws JSONException {
        com.tencent.mm.ui.widget.dialog.g0 g0VarA;
        super.onUserVisibleFocused();
        na naVarB = na.b();
        if (!this.E || naVarB == null || x8.K0(naVarB.d()) || x8.j1(Integer.valueOf(naVarB.f314349b), 0) == 0) {
            this.E = true;
            l.h(getContext(), "nearby", ".ui.NearbyPersonalInfoUI");
            ah0.v.T(200L, new s(this));
            return;
        }
        this.C = true;
        lh2.u uVar = new lh2.u(this);
        t tVar = new t(this);
        if (this.B || !j1.u().d().n(4104, true)) {
            uVar.invoke();
        } else {
            View viewInflate = View.inflate(getActivity(), R.layout.bpr, null);
            AppCompatActivity activity = getActivity();
            x xVar = new x(uVar);
            y yVar = new y(tVar);
            if ((activity instanceof Activity) && activity.isFinishing()) {
                g0VarA = null;
            } else {
                com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(activity);
                f0Var.g(R.string.f46545yv);
                f0Var.d(-1);
                com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
                aVar.L = viewInflate;
                f0Var.f(R.string.f46478x1);
                aVar.E = xVar;
                f0Var.e(R.string.f45986ig);
                aVar.F = yVar;
                aVar.G = new t0(yVar);
                g0VarA = f0Var.a();
                g0VarA.show();
                tw4.e1.a(activity, g0VarA);
            }
            g0VarA.show();
            qh2.u.f337101a.b(15L);
            this.B = true;
        }
        if (!this.D) {
            D3();
        }
        p9 p9Var = q9.f100003a;
        AppCompatActivity activity2 = getActivity();
        o.g(activity2, "activity");
        p9Var.m(3, ((jz) d05.z.f207384a.a(activity2).a(jz.class)).J3());
        this.D = false;
        m2.j("NearbyPersonUIC", "onUserVisibleFocused", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
        super.onUserVisibleUnFocused();
        this.C = false;
        m2.j("NearbyPersonUIC", "onUserVisibleUnFocused", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyPersonV1UIC(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
        new LinkedList();
        this.f115161p = new LinkedList();
        this.f115163r = 1;
        this.f115170y = new q(this);
        this.D = true;
        this.E = true;
        this.G = true;
        final b0 b0Var = b0.f50648d;
        this.I = new IListener<LbsSayHiEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC$sayHiListener$1
            {
                this.__eventId = -772738789;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LbsSayHiEvent event = (LbsSayHiEvent) iEvent;
                o.g(event, "event");
                x3.h(new v(this.f115172d));
                return false;
            }
        };
    }
}
