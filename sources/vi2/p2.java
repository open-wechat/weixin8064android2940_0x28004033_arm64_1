package vi2;

import android.content.Intent;
import android.os.Build;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import dz0.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import pp2.k9;
import wq4.a72;
import wq4.o71;
import wq4.oh5;
import wq4.qv3;
import wq4.u71;
import wq4.v71;

/* loaded from: classes2.dex */
public final class p2 extends UIComponent {

    /* renamed from: d */
    public b32.j1 f382335d;

    /* renamed from: e */
    public WxRecyclerView f382336e;

    /* renamed from: f */
    public final ArrayList f382337f;

    /* renamed from: g */
    public boolean f382338g;

    /* renamed from: h */
    public boolean f382339h;

    /* renamed from: i */
    public final oh5.g f382340i;

    /* renamed from: m */
    public final oh5.g f382341m;

    /* renamed from: n */
    public final oh5.g f382342n;

    /* renamed from: o */
    public final oh5.g f382343o;

    /* renamed from: p */
    public boolean f382344p;

    /* renamed from: q */
    public final oh5.g f382345q;

    /* renamed from: r */
    public u71 f382346r;

    /* renamed from: s */
    public String f382347s;

    /* renamed from: t */
    public boolean f382348t;

    /* renamed from: u */
    public final oh5.g f382349u;

    /* renamed from: v */
    public boolean f382350v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f382337f = new ArrayList();
        this.f382340i = oh5.h.a(new z1(activity));
        this.f382341m = oh5.h.a(m1.f382307d);
        this.f382342n = oh5.h.a(o2.f382327d);
        this.f382343o = oh5.h.a(new l1(this, activity));
        this.f382345q = oh5.h.a(k1.f382294d);
        this.f382347s = "";
        this.f382349u = oh5.h.b(oh5.i.f319905f, new i1(this));
    }

    public static final void B3(p2 p2Var) {
        p2Var.getClass();
        Intent intent = new Intent();
        b32.j1 j1Var = p2Var.f382335d;
        if (j1Var == null) {
            kotlin.jvm.internal.o.o("locationWidget");
            throw null;
        }
        a72 a72Var = ((um2.b) j1Var).f374331g;
        if (a72Var != null) {
            intent.putExtra("key_location", a72Var.toByteArray());
        }
        u71 u71Var = p2Var.f382346r;
        if (u71Var != null) {
            a72 a72Var2 = new a72();
            a72Var2.set(0, Float.valueOf(u71Var.getFloat(0)));
            a72Var2.set(1, Float.valueOf(u71Var.getFloat(1)));
            intent.putExtra("key_material_location", a72Var2.toByteArray());
        }
        intent.putExtra("key_enable_store_promotion", p2Var.K3());
        intent.putExtra("key_is_from_media", p2Var.f382348t);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        AppCompatActivity context = p2Var.getActivity();
        j0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        oh5.g gVar = c70.f119444a;
        String str = ((Boolean) ((o32.g) ((oh5.n) c70.G).getValue()).p()).booleanValue() ? "com.tencent.mm.plugin.finder.activity.poi.ui.FinderPoiNormalLbsListUI" : "com.tencent.mm.plugin.finder.activity.poi.ui.FinderPoiLbsListUI";
        j15.c cVar = new j15.c();
        cVar.f276078a.f276079a = context;
        cVar.d(intent);
        cVar.a(str);
        cVar.g(20000);
    }

    public final void C3() {
        AppCompatActivity activity = getActivity();
        if (!(activity instanceof androidx.lifecycle.y)) {
            activity = null;
        }
        if (activity == null) {
            return;
        }
        g32.n nVar = new g32.n(np2.c.e(getActivity()), 1, 1, np2.c.d(getActivity()));
        nVar.q(getActivity(), getActivity().getResources().getString(R.string.zq), 500L);
        nVar.j().I(activity).K(new j1(this));
    }

    public final boolean D3() {
        if (Build.VERSION.SDK_INT < 29) {
            return true;
        }
        try {
            int iA = u3.j.a(getContext(), "android.permission.ACCESS_MEDIA_LOCATION");
            com.tencent.mm.sdk.platformtools.m2.j("PostLocationUIC", "checkMediaPermission selfPermission:" + iA, null);
            return iA == 0;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("PostLocationUIC", e16, "", new Object[0]);
            return false;
        }
    }

    public final oh5.l E3() {
        return (oh5.l) ((oh5.n) this.f382345q).getValue();
    }

    public final boolean F3() {
        return ((Boolean) ((oh5.n) this.f382343o).getValue()).booleanValue();
    }

    public final void G3(boolean z16) {
        char c16;
        String str;
        u71 u71Var = new u71();
        u71Var.set(0, Float.valueOf(((Number) E3().f319907d).floatValue()));
        u71Var.set(1, Float.valueOf(((Number) E3().f319908e).floatValue()));
        if (!z16) {
            StringBuilder sb6 = new StringBuilder("[getFinderLbsList] disallow materialLocation, materialLocation:[");
            u71 u71Var2 = this.f382346r;
            sb6.append(u71Var2 != null ? Float.valueOf(u71Var2.getFloat(0)) : null);
            sb6.append(',');
            u71 u71Var3 = this.f382346r;
            sb6.append(u71Var3 != null ? Float.valueOf(u71Var3.getFloat(1)) : null);
            sb6.append(']');
            com.tencent.mm.sdk.platformtools.m2.j("PostLocationUIC", sb6.toString(), null);
            this.f382346r = null;
        }
        oh5.g gVar = c70.f119444a;
        if (((Boolean) ((o32.g) ((oh5.n) c70.G).getValue()).p()).booleanValue()) {
            c16 = ',';
            str = "PostLocationUIC";
            g32.c1.f235388t.b(getActivity(), "", u71Var, null, this.f382346r, null, false, 0, new n1(this, u71Var));
        } else {
            c16 = ',';
            str = "PostLocationUIC";
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ma5.g gVarJ = new g32.r0(1, null, u71Var, "", 0, 0, np2.c.e(getContext()), this.f382346r, ((jz) ((k9) d05.z.f207384a.a(activity).c(k9.class))).J3(), false).j();
            gVarJ.I(getActivity());
            ah0.v.S(gVarJ, new o1(this, u71Var));
        }
        StringBuilder sb7 = new StringBuilder("[getFinderLbsList] useMaterialLocation:");
        sb7.append(z16);
        sb7.append(" curLocation:[");
        sb7.append(u71Var.getFloat(0));
        sb7.append(c16);
        sb7.append(u71Var.getFloat(1));
        sb7.append("] materialLocation:[");
        u71 u71Var4 = this.f382346r;
        sb7.append(u71Var4 != null ? Float.valueOf(u71Var4.getFloat(0)) : null);
        sb7.append(c16);
        u71 u71Var5 = this.f382346r;
        sb7.append(u71Var5 != null ? Float.valueOf(u71Var5.getFloat(1)) : null);
        sb7.append(']');
        com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
        ah0.v.V(new p1(this));
    }

    public final List I3(u71 curLocation, String curCity, List list) {
        kotlin.jvm.internal.o.g(curLocation, "curLocation");
        kotlin.jvm.internal.o.g(curCity, "curCity");
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            loop0: while (true) {
                boolean z16 = false;
                while (it.hasNext()) {
                    v71 v71Var = (v71) it.next();
                    if (((o71) v71Var.getCustom(6)) != null) {
                        o71 o71Var = (o71) v71Var.getCustom(6);
                        if (o71Var == null || o71Var.getInteger(1) != 1) {
                            break;
                        }
                        z16 = true;
                    } else {
                        String string = v71Var.getString(0);
                        if (!(string == null || string.length() == 0)) {
                            qv3 qv3Var = new qv3();
                            qv3Var.f408526d = v71Var.getString(0);
                            qv3Var.f408527e = v71Var.getString(1);
                            LinkedList linkedList = new LinkedList();
                            oh5 oh5Var = new oh5();
                            oh5Var.c(v71Var.getString(3));
                            linkedList.add(oh5Var);
                            qv3Var.f408532m = linkedList;
                            if (z16) {
                                qv3Var.A = this.f382347s;
                                qv3Var.f408544y = this.f382346r != null ? r3.getFloat(0) : 0.0d;
                                qv3Var.f408545z = this.f382346r != null ? r3.getFloat(1) : 0.0d;
                            } else {
                                qv3Var.A = curCity;
                                qv3Var.f408544y = curLocation.getFloat(0);
                                qv3Var.f408545z = curLocation.getFloat(1);
                            }
                            arrayList.add(qv3Var);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final boolean J3() {
        b32.j1 j1Var = this.f382335d;
        if (j1Var == null) {
            kotlin.jvm.internal.o.o("locationWidget");
            throw null;
        }
        a72 a72Var = ((um2.b) j1Var).f374331g;
        if (x8.K0(a72Var != null ? a72Var.getString(3) : null)) {
            if (x8.K0(a72Var != null ? a72Var.getString(2) : null)) {
                return false;
            }
        }
        return true;
    }

    public final boolean K3() {
        if (!((Boolean) ((oh5.n) this.f382341m).getValue()).booleanValue()) {
            return false;
        }
        q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(getActivity()), false, 2, null);
        return ((bVarT != null ? bVarT.D0().getInteger(41) : 0) & 2) != 0;
    }

    public final boolean L3() {
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_POST_STORE_PROMOTE_DIALOG_SHOW_COUNT_INT_SYNC, 0);
        StringBuilder sb6 = new StringBuilder("[isShowLimitOk] showCount:");
        sb6.append(iR);
        sb6.append(" showLimit:");
        oh5.g gVar = this.f382342n;
        sb6.append(((Number) ((oh5.n) gVar).getValue()).intValue());
        com.tencent.mm.sdk.platformtools.m2.j("PostLocationUIC", sb6.toString(), null);
        return iR < ((Number) ((oh5.n) gVar).getValue()).intValue();
    }

    public final void M3(List list) {
        if ((list == null || list.isEmpty()) || K3() || F3()) {
            b32.j1 j1Var = this.f382335d;
            if (j1Var == null) {
                kotlin.jvm.internal.o.o("locationWidget");
                throw null;
            }
            ((um2.b) j1Var).e();
        } else {
            StringBuilder sb6 = new StringBuilder("[onGetLbsList] success\uff0clist=");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                qv3 qv3Var = (qv3) it.next();
                arrayList.add(qv3Var.f408526d + '-' + qv3Var.f408527e);
            }
            sb6.append(arrayList);
            com.tencent.mm.sdk.platformtools.m2.j("PostLocationUIC", sb6.toString(), null);
            b32.j1 j1Var2 = this.f382335d;
            if (j1Var2 == null) {
                kotlin.jvm.internal.o.o("locationWidget");
                throw null;
            }
            ((um2.b) j1Var2).e();
            Iterator it5 = list.iterator();
            while (it5.hasNext()) {
                this.f382337f.add(new sf2.b2((qv3) it5.next()));
            }
            WxRecyclerView wxRecyclerView = this.f382336e;
            if (wxRecyclerView == null) {
                kotlin.jvm.internal.o.o("lbsRecyclerView");
                throw null;
            }
            androidx.recyclerview.widget.c2 adapter = wxRecyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            WxRecyclerView wxRecyclerView2 = this.f382336e;
            if (wxRecyclerView2 == null) {
                kotlin.jvm.internal.o.o("lbsRecyclerView");
                throw null;
            }
            wxRecyclerView2.setVisibility(0);
        }
        if (K3()) {
            b32.j1 j1Var3 = this.f382335d;
            if (j1Var3 != null) {
                ((um2.b) j1Var3).a().setLocationName(getActivity().getResources().getString(R.string.m1a));
                return;
            } else {
                kotlin.jvm.internal.o.o("locationWidget");
                throw null;
            }
        }
        if (F3() && L3()) {
            b32.j1 j1Var4 = this.f382335d;
            if (j1Var4 != null) {
                ((um2.b) j1Var4).a().setLocationRightTips(getActivity().getResources().getString(R.string.m1_));
            } else {
                kotlin.jvm.internal.o.o("locationWidget");
                throw null;
            }
        }
    }

    public final void N3(Intent intent) {
        if (intent != null) {
            WxRecyclerView wxRecyclerView = this.f382336e;
            if (wxRecyclerView == null) {
                kotlin.jvm.internal.o.o("lbsRecyclerView");
                throw null;
            }
            wxRecyclerView.setVisibility(8);
            b32.j1 j1Var = this.f382335d;
            if (j1Var == null) {
                kotlin.jvm.internal.o.o("locationWidget");
                throw null;
            }
            um2.b bVar = (um2.b) j1Var;
            Intent intent2 = bVar.f374333i;
            if (intent2 == null) {
                kotlin.jvm.internal.o.o("intent");
                throw null;
            }
            intent2.putExtra("saveLocation", true);
            Intent intent3 = bVar.f374333i;
            if (intent3 == null) {
                kotlin.jvm.internal.o.o("intent");
                throw null;
            }
            String stringExtra = intent.getStringExtra("get_poi_name");
            boolean z16 = x8.f182599a;
            if (stringExtra == null) {
                stringExtra = "";
            }
            intent3.putExtra("get_poi_name", stringExtra);
            Intent intent4 = bVar.f374333i;
            if (intent4 == null) {
                kotlin.jvm.internal.o.o("intent");
                throw null;
            }
            String stringExtra2 = intent.getStringExtra("get_city");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            intent4.putExtra("get_city", stringExtra2);
            Intent intent5 = bVar.f374333i;
            if (intent5 == null) {
                kotlin.jvm.internal.o.o("intent");
                throw null;
            }
            intent5.putExtra("get_lat", intent.getFloatExtra("get_lat", 0.0f));
            Intent intent6 = bVar.f374333i;
            if (intent6 == null) {
                kotlin.jvm.internal.o.o("intent");
                throw null;
            }
            intent6.putExtra("get_lng", intent.getFloatExtra("get_lng", 0.0f));
            Intent intent7 = bVar.f374333i;
            if (intent7 == null) {
                kotlin.jvm.internal.o.o("intent");
                throw null;
            }
            String stringExtra3 = intent.getStringExtra("get_poi_address");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            intent7.putExtra("get_poi_address", stringExtra3);
            Intent intent8 = bVar.f374333i;
            if (intent8 == null) {
                kotlin.jvm.internal.o.o("intent");
                throw null;
            }
            String stringExtra4 = intent.getStringExtra("get_poi_classify_id");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            intent8.putExtra("get_poi_classify_id", stringExtra4);
            Intent intent9 = bVar.f374333i;
            if (intent9 == null) {
                kotlin.jvm.internal.o.o("intent");
                throw null;
            }
            intent9.putExtra("key_is_multi_store_promotion", intent.getBooleanExtra("key_is_multi_store_promotion", false));
            Intent intent10 = bVar.f374333i;
            if (intent10 == null) {
                kotlin.jvm.internal.o.o("intent");
                throw null;
            }
            String stringExtra5 = intent.getStringExtra("key_product_id");
            intent10.putExtra("key_product_id", stringExtra5 != null ? stringExtra5 : "");
            b32.j1 j1Var2 = this.f382335d;
            if (j1Var2 == null) {
                kotlin.jvm.internal.o.o("locationWidget");
                throw null;
            }
            ((um2.b) j1Var2).d(false);
            b32.j1 j1Var3 = this.f382335d;
            if (j1Var3 == null) {
                kotlin.jvm.internal.o.o("locationWidget");
                throw null;
            }
            a72 a72Var = ((um2.b) j1Var3).f374331g;
            if (a72Var != null) {
                this.f382348t = intent.getBooleanExtra("key_is_from_media", false);
                if (x8.K0(a72Var.getString(3)) && x8.K0(a72Var.getString(2))) {
                    fk2.k2.W(fk2.k2.f230402a, 3, a72Var, 0, 4, null);
                } else {
                    fk2.k2.W(fk2.k2.f230402a, intent.getBooleanExtra("get_poi_is_search", false) ? 4 : 2, a72Var, 0, 4, null);
                }
            }
        }
    }

    public final void O3(View view, String str, int i16) {
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(view, str);
        kq1.a aVar2 = (kq1.a) aVar.ae(view, i16, 25496);
        aVar2.xd(view, i16, 1, false);
        aVar2.da(view, new a2(view, str, this));
    }

    public final void P3() {
        b32.j1 j1Var = this.f382335d;
        if (j1Var == null) {
            kotlin.jvm.internal.o.o("locationWidget");
            throw null;
        }
        if (((um2.b) j1Var).f374331g != null) {
            return;
        }
        boolean zA3 = ((to2.c0) d05.u.f207372a.e(w6.class).a(to2.c0.class)).A3();
        boolean zSa = ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).sa(yt4.h0.LOCAION, yt4.g0.f439603n);
        ArrayList arrayList = this.f382337f;
        int i16 = 1;
        if (zA3 && zSa) {
            i16 = true ^ arrayList.isEmpty() ? 2 : 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("PostLocationUIC", "[updateSubLbsFlag] subLbsFlag:" + i16 + " hasPermission:" + zA3 + " hasBusinessPermission:" + zSa + " lbsList.size:" + arrayList.size(), null);
        fk2.k2 k2Var = fk2.k2.f230402a;
        FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
        if (finderFeedReportObject == null) {
            return;
        }
        finderFeedReportObject.setSubLbsFlag(i16);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        if (i16 == 1001) {
            this.f382344p = D3();
            com.tencent.mm.sdk.platformtools.m2.j("PostLocationUIC", "[onRequestPermissionsResult] hasMediaLocationPermission:" + this.f382344p, null);
        }
    }
}
