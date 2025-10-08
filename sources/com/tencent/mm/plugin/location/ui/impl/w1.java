package com.tencent.mm.plugin.location.ui.impl;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.location.Location;
import android.os.Bundle;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eclipsesource.mmv8.Platform;
import com.tencent.map.geolocation.sapp.TencentLocationUtils;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mapsdk.raster.model.LatLngBounds;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinishSelectPOIStruct;
import com.tencent.mm.plugin.finder.service.p3;
import com.tencent.mm.plugin.location.ui.MyPoiPoint;
import com.tencent.mm.plugin.location.ui.PoiHeaderView;
import com.tencent.mm.plugin.location.ui.PoiPoint;
import com.tencent.mm.plugin.location.ui.SimpleImageView;
import com.tencent.mm.plugin.location_soso.api.SoSoMapView;
import com.tencent.mm.pluginsdk.location.LocationIntent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.base.MMLoadMoreListView;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.InputPanelFrameLayout;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.w6;
import com.tencent.tencentmap.mapsdk.map.CameraUpdateFactory;
import com.tencent.tencentmap.mapsdk.map.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.CustomLocationProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import pp2.f5;
import wq4.ab3;
import wq4.bb3;
import wq4.nh5;

/* loaded from: classes13.dex */
public class w1 extends w implements com.tencent.mm.modelbase.u0, yt4.k0 {
    public View A;
    public final Map A1;
    public TextView B;
    public boolean B1;
    public LinearLayout C;
    public final d0 C1;
    public MyPoiPoint D;
    public Location D1;
    public double E;
    public r3 E1;
    public double F;
    public final CustomLocationProvider.MyLocationSource F1;
    public double G;
    public boolean G1;
    public double H;
    public final ru0.c H1;
    public String I;
    public boolean I1;

    /* renamed from: J */
    public boolean f136244J;
    public boolean J1;
    public String K;
    public boolean K1;
    public RelativeLayout L;
    public boolean L1;
    public int M;
    public int N;
    public int P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public FrameLayout T;
    public int U;
    public long V;
    public long W;
    public long X;
    public int Y;
    public boolean Z;

    /* renamed from: i */
    public PoiHeaderView f136245i;

    /* renamed from: l1 */
    public final int[] f136246l1;

    /* renamed from: m */
    public FrameLayout f136247m;

    /* renamed from: n */
    public PickPoi f136248n;

    /* renamed from: o */
    public MMLoadMoreListView f136249o;

    /* renamed from: p */
    public MMLoadMoreListView f136250p;

    /* renamed from: p0 */
    public int f136251p0;

    /* renamed from: p1 */
    public int[] f136252p1;

    /* renamed from: q */
    public View f136253q;

    /* renamed from: q1 */
    public View f136254q1;

    /* renamed from: r */
    public View f136255r;

    /* renamed from: r1 */
    public int f136256r1;

    /* renamed from: s */
    public c0 f136257s;

    /* renamed from: s1 */
    public View f136258s1;

    /* renamed from: t */
    public c0 f136259t;

    /* renamed from: t1 */
    public View f136260t1;

    /* renamed from: u */
    public View f136261u;

    /* renamed from: u1 */
    public EditText f136262u1;

    /* renamed from: v */
    public LocationCrossHairView f136263v;

    /* renamed from: v1 */
    public ImageView f136264v1;

    /* renamed from: w */
    public CustomIndoorPicker f136265w;

    /* renamed from: w1 */
    public View f136266w1;

    /* renamed from: x */
    public x03.b0 f136267x;

    /* renamed from: x0 */
    public final FinishSelectPOIStruct f136268x0;

    /* renamed from: x1 */
    public View.OnTouchListener f136269x1;

    /* renamed from: y */
    public View f136270y;

    /* renamed from: y0 */
    public boolean f136271y0;

    /* renamed from: y1 */
    public b13.n f136272y1;

    /* renamed from: z */
    public View f136273z;

    /* renamed from: z1 */
    public PoiPoint f136274z1;

    public w1(Activity activity) {
        super(activity);
        this.f136267x = null;
        this.E = -85.0d;
        this.F = -1000.0d;
        this.G = -85.0d;
        this.H = -1000.0d;
        this.I = "";
        this.f136244J = false;
        this.K = "";
        this.Q = true;
        this.R = false;
        this.S = false;
        this.U = 0;
        this.V = -1L;
        this.W = -1L;
        this.X = -1L;
        this.Y = -1;
        this.Z = false;
        this.f136251p0 = 1;
        this.f136268x0 = new FinishSelectPOIStruct();
        this.f136246l1 = new int[]{24, 24};
        this.A1 = new HashMap();
        this.C1 = new d0();
        this.D1 = null;
        this.E1 = null;
        this.F1 = new b1(this);
        this.G1 = false;
        this.H1 = new j1(this);
        this.I1 = false;
        this.J1 = false;
        this.K1 = false;
        this.L1 = false;
    }

    public static void n(w1 w1Var) {
        byte[] bArr;
        w1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPoiMapUI", "loadingMore", null);
        if (w1Var.f136267x != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPoiMapUI", "scene is doing", null);
            return;
        }
        boolean z16 = w1Var.f136244J;
        if (z16) {
            bArr = w1Var.f136259t.f136092g;
            if (bArr == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPoiMapUI", "buffer is null", null);
                return;
            }
        } else {
            bArr = w1Var.f136257s.f136092g;
            if (bArr == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPoiMapUI", "buffer is null", null);
                return;
            }
        }
        if (!z16) {
            w1Var.I = w1Var.f136257s.f136094i;
        }
        ab3 ab3Var = new ab3();
        nh5 nh5Var = new nh5();
        nh5Var.d(bArr);
        ab3Var.f394597g = nh5Var;
        ab3Var.f394599i = w1Var.E;
        ab3Var.f394598h = w1Var.F;
        ab3Var.f394594d = 0;
        ab3Var.f394595e = !w1Var.f136244J ? 1 : 0;
        ab3Var.f394600m = w1Var.H;
        ab3Var.f394601n = w1Var.G;
        ab3Var.f394596f = w1Var.K;
        ab3Var.f394602o = 0;
        ab3Var.f394603p = w1Var.f136239e.getZoomLevel();
        CustomIndoorPicker customIndoorPicker = w1Var.f136265w;
        ab3Var.f394605r = customIndoorPicker.f136026f2;
        ab3Var.f394606s = customIndoorPicker.f136027g2;
        ab3Var.f394607t = customIndoorPicker.f136028h2;
        w1Var.f136267x = new x03.b0(ab3Var, w1Var.I);
        rg0.j1.d().g(w1Var.f136267x);
        w1Var.U++;
    }

    public static void o(w1 w1Var, int i16) {
        int firstVisiblePosition = 0;
        View childAt = w1Var.f136250p.getChildAt(0);
        if (childAt != null) {
            int height = childAt.getHeight();
            int i17 = 0;
            int top = 0;
            while (true) {
                if (i17 < w1Var.f136250p.getChildCount()) {
                    top = w1Var.f136250p.getChildAt(i17).getTop();
                    if (top <= 0 && top > (-height)) {
                        firstVisiblePosition = w1Var.f136250p.getFirstVisiblePosition() + i17;
                        break;
                    }
                    i17++;
                } else {
                    break;
                }
            }
            int i18 = i16 - firstVisiblePosition;
            int i19 = (height * i18) + top;
            if (i19 == 0) {
                return;
            }
            w1Var.f136250p.smoothScrollBy(i19, Math.abs(i18) > 10 ? Math.abs(i18) * 100 : 300);
        }
    }

    public static void p(w1 w1Var) {
        View currentFocus;
        IBinder windowToken;
        if (w1Var.J1) {
            w1Var.J1 = false;
            w1Var.f136262u1.requestFocus();
            Activity activity = w1Var.f136238d;
            InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
            if (inputMethodManager == null || (currentFocus = activity.getCurrentFocus()) == null || (windowToken = currentFocus.getWindowToken()) == null) {
                return;
            }
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
    }

    public final void A(d0 d0Var, e0 e0Var, boolean z16) {
        Intent intent = new Intent();
        LocationIntent locationIntent = new LocationIntent();
        locationIntent.f178522d = d0Var.f136107d;
        locationIntent.f178523e = d0Var.f136106c;
        locationIntent.f178530o = d0Var.f136113j;
        locationIntent.f178526h = d0Var.f136104a;
        locationIntent.f178525g = d0Var.f136105b;
        String str = d0Var.f136108e;
        locationIntent.f178528m = str;
        locationIntent.f178529n = d0Var.f136116m;
        locationIntent.f178524f = this.f136239e.getZoomLevel();
        locationIntent.f178531p = str;
        if (!z16 && d0Var.f136117n != null) {
            locationIntent.f178537v = "nearby_" + d0Var.f136117n;
        }
        if (e0Var != null) {
            locationIntent.f178532q = z16;
            locationIntent.f178533r = e0Var.f136123a;
            locationIntent.f178534s = e0Var.f136124b;
            locationIntent.f178535t = e0Var.f136125c;
            locationIntent.f178536u = e0Var.f136126d;
        }
        CustomIndoorPicker customIndoorPicker = this.f136265w;
        locationIntent.f178538w = customIndoorPicker.f136027g2;
        locationIntent.f178539x = customIndoorPicker.f136028h2;
        if (this.f136240f == 0) {
            int i16 = this.f136257s.f136091f;
            boolean z17 = this.Z;
            r(z17 ? 13 : 11, i16, z17);
        }
        intent.putExtra("KLocationIntent", locationIntent);
        Activity activity = this.f136238d;
        activity.setResult(-1, intent);
        activity.finish();
        FinishSelectPOIStruct finishSelectPOIStruct = this.f136268x0;
        finishSelectPOIStruct.f55270d = 1;
        finishSelectPOIStruct.f55274h = this.f136265w.getShowTimes();
        finishSelectPOIStruct.f55275i = this.f136265w.getClickTimes();
        finishSelectPOIStruct.f55276j = this.f136265w.f136026f2 == 1 ? 1L : 2L;
        int iDistanceBetween = (int) TencentLocationUtils.distanceBetween(locationIntent.f178522d, locationIntent.f178523e, this.G, this.H);
        finishSelectPOIStruct.f55277k = iDistanceBetween > 30 ? iDistanceBetween <= 100 ? 2 : iDistanceBetween <= 1000 ? 3 : iDistanceBetween > 1000 ? 4 : 0 : 1;
        long j16 = finishSelectPOIStruct.f55272f;
        if (j16 == 0) {
            j16 = 5;
        }
        finishSelectPOIStruct.f55272f = j16;
        finishSelectPOIStruct.k();
    }

    public final void B(v1 v1Var) {
        v1 v1Var2 = v1.COLLAPSED;
        Activity activity = this.f136238d;
        if (v1Var2 == v1Var) {
            ((FrameLayout.LayoutParams) this.L.getLayoutParams()).topMargin = this.M;
            ((RelativeLayout.LayoutParams) this.T.getLayoutParams()).topMargin = 0;
            ((RelativeLayout.LayoutParams) ((View) this.f136263v.getParent()).getLayoutParams()).bottomMargin = is4.a.b(activity, 36);
            CustomIndoorPicker customIndoorPicker = this.f136265w;
            if (customIndoorPicker.f136026f2 == 1) {
                customIndoorPicker.setVisibility(0);
            }
            this.f136239e.setLogoMargin(this.f136246l1);
        } else if (v1.OPENED == v1Var) {
            ((FrameLayout.LayoutParams) this.L.getLayoutParams()).topMargin = this.N;
            ((RelativeLayout.LayoutParams) this.T.getLayoutParams()).topMargin = -this.P;
            ((RelativeLayout.LayoutParams) ((View) this.f136263v.getParent()).getLayoutParams()).bottomMargin = ((this.M - this.N) - this.P) + is4.a.b(activity, 36);
            this.f136265w.setVisibility(8);
            this.f136239e.setLogoMargin(this.f136252p1);
        }
        this.L.requestLayout();
        this.f136263v.requestLayout();
        this.T.requestLayout();
    }

    public final void C() {
        if (this.J1) {
            return;
        }
        this.f136262u1.requestFocus();
        this.f136262u1.post(new k1(this));
    }

    public final void D() {
        if (this.f136244J) {
            View view = this.f136258s1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "updateSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "updateSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f136260t1;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "updateSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "updateSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f136266w1;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "updateSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "updateSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view4 = this.f136258s1;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "updateSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "updateSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.f136260t1;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "updateSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "updateSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view6 = this.f136266w1;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "updateSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "updateSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // c13.e
    public boolean a(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0) {
            return false;
        }
        FinishSelectPOIStruct finishSelectPOIStruct = this.f136268x0;
        finishSelectPOIStruct.f55270d = 2;
        finishSelectPOIStruct.f55274h = this.f136265w.getShowTimes();
        finishSelectPOIStruct.f55275i = this.f136265w.getClickTimes();
        finishSelectPOIStruct.k();
        if (this.f136244J) {
            t();
            r(14, this.f136259t.f136091f, true);
            return false;
        }
        r(12, this.f136257s.f136091f, false);
        this.f136238d.finish();
        return true;
    }

    @Override // c13.e
    public void e(Bundle bundle) {
        CustomLocationProvider.getInstance().setMyLocationSource(null, this.F1);
        Activity activity = this.f136238d;
        activity.setContentView(R.layout.c_0);
        int intExtra = k().getIntExtra("map_view_type", 0);
        this.f136240f = intExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMBaseMapUI", "init oncreate type %d", Integer.valueOf(intExtra));
        this.f136239e = x.aa(activity);
        if (((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).sa(yt4.h0.LOCAION, null)) {
            ((FrameLayout) j(R.id.jbp)).addView((SoSoMapView) this.f136239e);
        }
        this.f136239e.setMapViewOnTouchListener(new t(this));
        this.f136239e.setMapAnchor(0.5f, 0.5f);
        ((SoSoMapView) this.f136239e).getMap().setOnMapClickListener(new u(this));
        ((SoSoMapView) this.f136239e).getMap().setOnMapPoiClickListener(new v(this));
        Window window = activity.getWindow();
        window.getDecorView().setSystemUiVisibility(1280);
        window.setStatusBarColor(0);
        rg0.j1.d().a(457, this);
        rg0.j1.d().a(11363, this);
        this.Y = (int) (System.currentTimeMillis() / 1000);
        this.f136239e.setCanRotate(false);
        this.f136265w = (CustomIndoorPicker) j(R.id.cov);
        TencentMap tencentMap = this.f136239e.getViewManager().getTencentMap();
        if (tencentMap != null) {
            this.f136239e.enableIndoorLevelPick(false);
            tencentMap.setIndoorEnabled(false);
            if (k().getIntExtra("map_indoor_support", 0) == 1) {
                tencentMap.setIndoorEnabled(true);
                this.f136265w.f1(tencentMap, new m1(this));
            }
        }
        if (oj.C()) {
            ((SoSoMapView) this.f136239e).enableDarkMode();
        } else {
            ((SoSoMapView) this.f136239e).disableDarkMode();
        }
        this.C = (LinearLayout) j(R.id.gy8);
        ((TextView) j(R.id.azz)).setText(R.string.sg);
        View viewJ = j(R.id.obt);
        this.f136270y = viewJ;
        viewJ.setOnClickListener(new n1(this));
        View view = this.f136270y;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f136273z = j(R.id.obu);
        this.A = j(R.id.b1_);
        int i16 = this.f136240f;
        if (i16 == 0) {
            ((TextView) j(R.id.b1_)).setText(R.string.ggw);
        } else if (i16 == 3) {
            ((TextView) j(R.id.b1_)).setText(R.string.ww);
        } else if (i16 == 8) {
            if (k().getIntExtra("type_pick_location_btn", 1) == 2) {
                ((TextView) j(R.id.b1_)).setText(R.string.i6);
            } else {
                ((TextView) j(R.id.b1_)).setText(R.string.v5);
            }
        }
        this.f136273z.setOnClickListener(new o1(this));
        View view2 = this.f136273z;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        s(false);
        this.L = (RelativeLayout) j(R.id.ind);
        this.f136249o = (MMLoadMoreListView) activity.findViewById(R.id.kyq);
        this.f136250p = (MMLoadMoreListView) activity.findViewById(R.id.mer);
        this.f136261u = j(R.id.ilp);
        this.B = (TextView) j(R.id.me1);
        this.f136245i = (PoiHeaderView) j(R.id.kyj);
        this.f136253q = View.inflate(activity, R.layout.cjt, null);
        this.f136255r = View.inflate(activity, R.layout.cjt, null);
        ((f5) bv4.n0.c(f5.class)).getClass();
        p3 p3Var = p3.f118731a;
        p3Var.c(this.f136253q, false, true, "add_poi_using_qqmap_in_poi_page", null);
        ((f5) bv4.n0.c(f5.class)).getClass();
        p3Var.c(this.f136255r, false, true, "add_poi_using_qqmap_in_poi_page", null);
        int iC = nk.c(activity);
        ViewGroup.LayoutParams layoutParams = this.f136250p.getLayoutParams();
        if (layoutParams != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = iC;
            this.f136250p.setLayoutParams(layoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = this.f136249o.getLayoutParams();
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = iC;
            this.f136249o.setLayoutParams(layoutParams2);
        }
        this.T = (FrameLayout) j(R.id.jbq);
        LocationCrossHairView locationCrossHairView = (LocationCrossHairView) j(R.id.in2);
        this.f136263v = locationCrossHairView;
        locationCrossHairView.setSelected(true);
        this.f136263v.setContentDescription(activity.getString(R.string.gge));
        this.f136263v.setOnClickListener(new p1(this));
        this.f136239e.setBuiltInZoomControls(false);
        this.f136247m = (FrameLayout) j(R.id.cic);
        this.D = new MyPoiPoint(activity, this.f136239e);
        PickPoi pickPoi = new PickPoi(activity);
        this.f136248n = pickPoi;
        pickPoi.setOnCurPoiGet(new q1(this));
        this.f136247m.addView(this.f136248n);
        String str = (String) rg0.j1.u().d().m(y2.USERINFO_LAST_LOCATION_STRING, "");
        if (!x8.K0(str) && (this.G == -85.0d || this.H == -1000.0d)) {
            String[] strArrSplit = str.split(",");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPoiMapUI", "last locationInfo ".concat(str), null);
            if (strArrSplit.length == 2) {
                this.f136239e.getIController().animateTo((float) ((x8.D1(strArrSplit[0], 0) * 1.0d) / 1000000.0d), (float) ((x8.D1(strArrSplit[1], 0) * 1.0d) / 1000000.0d));
            }
        }
        r1 r1Var = new r1(this);
        this.f136269x1 = r1Var;
        this.f136249o.setOnTouchListener(r1Var);
        this.f136249o.setOnLoadMoreListener(new s1(this));
        this.f136249o.setOnItemClickListener(new q0(this));
        c0 c0Var = new c0(activity);
        this.f136257s = c0Var;
        this.f136249o.setAdapter((ListAdapter) c0Var);
        this.f136248n.setAdapter(this.f136257s);
        this.f136272y1 = new r0(this);
        c0 c0Var2 = new c0(activity);
        this.f136259t = c0Var2;
        c0Var2.f136096n = true;
        c0Var2.f136091f = -1;
        this.f136250p.setAdapter((ListAdapter) c0Var2);
        this.f136250p.setOnLoadMoreListener(new s0(this));
        this.f136250p.setOnItemClickListener(new u0(this));
        this.f136250p.setOnTouchListener(this.f136269x1);
        this.f136258s1 = j(R.id.mlk);
        this.f136260t1 = j(R.id.mlm);
        this.f136262u1 = (EditText) j(R.id.mlj);
        this.f136264v1 = (ImageView) j(R.id.mlo);
        this.f136266w1 = j(R.id.mli);
        this.f136258s1.setOnClickListener(new a1(this));
        this.f136266w1.setOnClickListener(new c1(this));
        this.f136262u1.setOnTouchListener(new d1(this));
        this.L.setClickable(true);
        this.f136262u1.setOnEditorActionListener(new e1(this));
        this.f136262u1.addTextChangedListener(new f1(this));
        this.f136264v1.setOnClickListener(new g1(this));
        D();
        View viewJ2 = j(R.id.mlh);
        this.f136254q1 = viewJ2;
        viewJ2.post(new v0(this));
        j(R.id.mlg).setOnClickListener(new w0(this));
        ((InputPanelFrameLayout) j(R.id.kyr)).setExternalListener(new x0(this));
        Point pointH = oj.h(activity);
        int iMax = Math.max(pointH.x, pointH.y);
        int iD = iMax - com.tencent.mm.sdk.platformtools.j.d(activity, 320.0f);
        this.M = iD;
        this.N = (int) ((iMax * 0.25f) + 0.5d);
        this.P = (int) (((iD - r4) / 3.0d) + 0.5d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPoiMapUI", "collapsedTopMargin: %d, openedTopMargin: %d, mapViewTopMargin: %d.", Integer.valueOf(iD), Integer.valueOf(this.N), Integer.valueOf(this.P));
        this.f136252p1 = new int[]{((this.M - this.N) - this.P) + 24, 24};
        int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", Platform.ANDROID);
        int dimensionPixelSize = identifier > 0 ? activity.getResources().getDimensionPixelSize(identifier) : 0;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.C.getLayoutParams();
        layoutParams3.height += dimensionPixelSize * 2;
        this.C.setLayoutParams(layoutParams3);
        this.C.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize);
        int i17 = iMax - this.N;
        ViewGroup.LayoutParams layoutParams4 = this.L.getLayoutParams();
        layoutParams4.height = i17;
        this.L.setLayoutParams(layoutParams4);
        RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) this.T.getLayoutParams();
        layoutParams5.height = this.M;
        this.T.setLayoutParams(layoutParams5);
        B(v1.COLLAPSED);
        int i18 = this.f136240f;
        FinishSelectPOIStruct finishSelectPOIStruct = this.f136268x0;
        if (i18 == 0 || i18 == 8) {
            finishSelectPOIStruct.f55271e = s.a(k().getIntExtra("type_tag", 0));
        } else {
            finishSelectPOIStruct.f55271e = s.a(i18);
        }
        this.f136248n.getViewTreeObserver().addOnGlobalLayoutListener(new l1(this));
    }

    @Override // c13.e
    public void f() {
        this.f136239e.destroy();
        rg0.j1.d().s(457, this);
        rg0.j1.d().s(11363, this);
    }

    @Override // c13.e
    public void h() {
        this.I1 = false;
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        ru0.p.d().k(this.H1);
        MyPoiPoint myPoiPoint = this.D;
        ((ru0.p) myPoiPoint.f135944e).k(myPoiPoint.f135947h);
    }

    @Override // c13.e
    public void i() {
        this.I1 = true;
        if (!((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ma(yt4.h0.LOCAION, new h1(this))) {
            ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
            ru0.p.d().h(this.H1, true);
        }
        MyPoiPoint myPoiPoint = this.D;
        ((ru0.p) myPoiPoint.f135944e).h(myPoiPoint.f135947h, true);
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.w
    public void l(LatLng latLng) {
        PickPoi pickPoi = this.f136248n;
        pickPoi.f136034f.clearAnimation();
        pickPoi.f136034f.startAnimation(pickPoi.f136033e);
        this.E = latLng.getLatitude();
        double longitude = latLng.getLongitude();
        this.F = longitude;
        PickPoi pickPoi2 = this.f136248n;
        double d16 = this.E;
        boolean booleanExtra = k().getBooleanExtra("key_geo_coder_four_level", false);
        CustomIndoorPicker customIndoorPicker = this.f136265w;
        pickPoi2.b(d16, longitude, booleanExtra, customIndoorPicker.f136026f2, customIndoorPicker.f136027g2, customIndoorPicker.f136028h2);
        this.f136263v.setSelected(false);
        if (this.S) {
            y(v1.COLLAPSED);
        }
        if (this.f136244J) {
            this.G1 = false;
            t();
        } else {
            ((SoSoMapView) this.f136239e).getIController().animateTo(this.E, this.F);
        }
        w(false);
        this.Z = false;
        FinishSelectPOIStruct finishSelectPOIStruct = this.f136268x0;
        finishSelectPOIStruct.f55273g = 0L;
        finishSelectPOIStruct.f55272f = 3;
        ((SoSoMapView) this.f136239e).announceForAccessibility(this.f136238d.getString(R.string.ggv));
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.w
    public void m() {
        if (this.f136263v.isSelected()) {
            this.f136263v.setSelected(false);
        }
        if (this.f136244J) {
            return;
        }
        PickPoi pickPoi = this.f136248n;
        pickPoi.f136034f.clearAnimation();
        pickPoi.f136034f.startAnimation(pickPoi.f136033e);
        this.E = this.f136239e.getMapCenterX() / 1000000.0d;
        double mapCenterY = this.f136239e.getMapCenterY() / 1000000.0d;
        this.F = mapCenterY;
        PickPoi pickPoi2 = this.f136248n;
        double d16 = this.E;
        boolean booleanExtra = k().getBooleanExtra("key_geo_coder_four_level", false);
        CustomIndoorPicker customIndoorPicker = this.f136265w;
        pickPoi2.b(d16, mapCenterY, booleanExtra, customIndoorPicker.f136026f2, customIndoorPicker.f136027g2, customIndoorPicker.f136028h2);
        this.f136263v.setSelected(false);
        if (this.S) {
            y(v1.COLLAPSED);
        }
        w(false);
        this.Z = false;
        FinishSelectPOIStruct finishSelectPOIStruct = this.f136268x0;
        finishSelectPOIStruct.f55273g = 0L;
        finishSelectPOIStruct.f55272f = 3;
    }

    @Override // yt4.k0
    public void onBusinessPermissionDenied(String str) {
        this.f136238d.finish();
    }

    @Override // yt4.k0
    public void onBusinessPermissionGranted(String str) {
        this.f136238d.recreate();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Throwable {
        int i18;
        int i19;
        if (n1Var.getType() != 457) {
            if (n1Var.getType() == 11363) {
                r3 r3Var = this.E1;
                if (r3Var != null) {
                    r3Var.dismiss();
                    this.E1 = null;
                }
                x03.a0 a0Var = (x03.a0) n1Var;
                d0 d0Var = a0Var.f419186e;
                if (i16 == 0 && i17 == 0) {
                    A(d0Var, a0Var.f419187f, true);
                    return;
                } else {
                    A(d0Var, null, false);
                    return;
                }
            }
            return;
        }
        if (i16 == 0 && i17 == 0) {
            this.f136267x = null;
            x03.b0 b0Var = (x03.b0) n1Var;
            boolean zEquals = b0Var.f419197n.equals(this.I);
            String str2 = b0Var.f419197n;
            if (!zEquals) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPoiMapUI", "pass this resp!" + this.I + " " + str2, null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPoiMapUI", "isEnd: " + b0Var.f419196m + " searchId: " + b0Var.f419193g + " isInSearch: " + this.f136244J, null);
            if (this.V == -1) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.W = jCurrentTimeMillis;
                this.V = jCurrentTimeMillis;
            } else {
                this.W = System.currentTimeMillis();
            }
            this.f136251p0 = b0Var.f419198o;
            View view = this.f136261u;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            boolean z16 = this.f136244J;
            List list = b0Var.f419194h;
            if (z16) {
                if (x8.K0(this.K)) {
                    return;
                }
                if (list != null && ((ArrayList) list).size() == 0) {
                    this.B.setVisibility(0);
                    this.f136250p.b();
                }
                if (b0Var.f419192f) {
                    c0 c0Var = this.f136259t;
                    c0Var.f136097o = true;
                    ((ArrayList) c0Var.f136089d).clear();
                }
                this.f136259t.a(list, b0Var.f419195i, b0Var.f419196m, str2);
                if (this.f136259t.f136093h) {
                    this.f136250p.b();
                    MMLoadMoreListView mMLoadMoreListView = this.f136250p;
                    mMLoadMoreListView.removeFooterView(mMLoadMoreListView.f185895d);
                    if (!this.f136259t.isEmpty()) {
                        this.f136250p.addFooterView(this.f136253q, null, false);
                    }
                } else {
                    this.f136250p.g();
                    this.f136250p.c();
                }
                if (this.B1) {
                    this.B1 = false;
                    z();
                    return;
                }
                return;
            }
            PoiHeaderView poiHeaderView = this.f136245i;
            if (poiHeaderView != null) {
                bb3 bb3Var = (bb3) b0Var.f419191e.f66621b.f66604a;
                String str3 = bb3Var.f395432n;
                String str4 = bb3Var.f395431m;
                String str5 = bb3Var.f395430i;
                String strA = py2.a.a();
                poiHeaderView.f135956f = str5;
                poiHeaderView.f135957g = "";
                if (x8.K0(str3) || x8.K0(str4)) {
                    poiHeaderView.setVisibility(8);
                    poiHeaderView.f135955e.setVisibility(8);
                    poiHeaderView.f135958h.setVisibility(8);
                } else {
                    poiHeaderView.setVisibility(0);
                    poiHeaderView.f135955e.setVisibility(0);
                    poiHeaderView.f135958h.setVisibility(0);
                    poiHeaderView.f135955e.setText(str3);
                    SimpleImageView simpleImageView = poiHeaderView.f135958h;
                    simpleImageView.f135993d = strA;
                    simpleImageView.f135994e = str4;
                    simpleImageView.f135995f = 0;
                    simpleImageView.f135996g = 0;
                    if (str4 == null || str4.length() == 0) {
                        simpleImageView.setVisibility(8);
                    } else if (str4.startsWith("http")) {
                        Bitmap bitmapC = com.tencent.mm.graphics.e.c(simpleImageView.f135993d + rj.k.g(str4.getBytes()));
                        if (bitmapC != null) {
                            int i26 = simpleImageView.f135995f;
                            if (i26 > 0 && (i19 = simpleImageView.f135996g) > 0) {
                                bitmapC = com.tencent.mm.sdk.platformtools.x.N(bitmapC, i26, i19, true, false);
                            }
                            simpleImageView.setImageBitmap(bitmapC);
                        } else {
                            ot4.d.b(new b13.c0(str4, simpleImageView.f135997h), "SimpleImageView_download");
                        }
                    } else if (w6.k(str4)) {
                        int i27 = simpleImageView.f135995f;
                        Bitmap bitmapD0 = (i27 <= 0 || (i18 = simpleImageView.f135996g) <= 0) ? com.tencent.mm.sdk.platformtools.x.d0(str4) : com.tencent.mm.sdk.platformtools.x.O(str4, i27, i18, true);
                        if (bitmapD0 == null) {
                            simpleImageView.setVisibility(8);
                        } else {
                            simpleImageView.setImageBitmap(bitmapD0);
                        }
                    } else {
                        simpleImageView.setVisibility(8);
                    }
                }
            }
            s(true);
            this.f136257s.a(list, b0Var.f419195i, b0Var.f419196m, str2);
            c0 c0Var2 = this.f136257s;
            c0Var2.f136091f = 0;
            c0Var2.notifyDataSetChanged();
            if (!this.f136257s.f136093h) {
                this.f136249o.g();
                this.f136249o.c();
            } else {
                this.f136249o.b();
                MMLoadMoreListView mMLoadMoreListView2 = this.f136249o;
                mMLoadMoreListView2.removeFooterView(mMLoadMoreListView2.f185895d);
                this.f136249o.addFooterView(this.f136255r, null, false);
            }
        }
    }

    public final void q() {
        Map map = this.A1;
        for (PoiPoint poiPoint : ((HashMap) map).values()) {
            if (poiPoint.f135972t) {
                poiPoint.f135960e.removeView(poiPoint);
            }
            poiPoint.f135972t = false;
        }
        ((HashMap) map).clear();
        this.f136274z1 = null;
    }

    public final void r(int i16, int i17, boolean z16) {
        String str;
        String str2;
        String str3;
        int i18;
        int i19 = i17;
        double d16 = this.G;
        String str4 = (d16 == -85.0d || this.H == -1000.0d) ? "null/null" : String.format("%f/%f", Double.valueOf(d16), Double.valueOf(this.H));
        String str5 = "";
        if (z16) {
            if (i19 >= 0 && i19 < this.f136259t.getCount()) {
                str = this.f136259t.getItem(i19).f136114k;
                str2 = this.f136259t.getItem(i19).f136108e;
                str3 = str2;
            }
            str = "";
            str3 = str;
        } else {
            if (i19 >= 0 && i19 < this.f136257s.getCount()) {
                str = this.f136257s.getItem(i19).f136114k;
                str2 = this.f136257s.getItem(i19).f136108e;
                str3 = str2;
            }
            str = "";
            str3 = str;
        }
        if (i19 == 0 && x8.K0(str) && this.f136257s.getCount() > 1) {
            str = this.f136257s.getItem(1).f136114k;
        }
        String str6 = str;
        if (this.f136257s.getCount() > 0 && !z16) {
            str5 = this.f136257s.getItem(0).f136115l;
        }
        if (i19 == 0 && !z16 && this.f136257s.getCount() > 0 && (i18 = this.f136257s.getItem(0).f136120q) >= 0) {
            i19 = i18;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11135, Integer.valueOf(i16), Integer.valueOf(i19 + 1), Long.valueOf(this.X), Long.valueOf(this.W), Long.valueOf(System.currentTimeMillis()), Long.valueOf(this.V), Integer.valueOf(this.U), str4, str3, Integer.valueOf(this.Y), str6, vn.w0.g(true), 0, 0, 0, "", 0, str5);
    }

    public final void s(boolean z16) {
        this.f136273z.setEnabled(z16);
        this.A.setEnabled(z16);
    }

    public final void t() {
        this.f136244J = false;
        this.f136247m.setVisibility(0);
        y(v1.COLLAPSED);
        D();
        this.K = "";
        this.f136250p.setVisibility(8);
        this.f136257s.notifyDataSetChanged();
        this.f136249o.setVisibility(0);
        View view = this.f136261u;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "exitSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "exitSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.B.setVisibility(8);
        q();
        s(true);
        this.f136263v.setSelected(this.G1);
        this.f136239e.getIController().animateTo(this.E, this.F);
    }

    public final int u() {
        return ((ViewGroup.MarginLayoutParams) this.L.getLayoutParams()).topMargin;
    }

    public final void v(d0 d0Var) {
        Activity activity = this.f136238d;
        this.E1 = r3.g(activity, activity.getString(R.string.ggd), false, 0, null);
        rg0.j1.d().g(new x03.a0(d0Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w(boolean r13) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.location.ui.impl.w1.w(boolean):void");
    }

    public final boolean x() {
        return (k().getDoubleExtra("KPickPoiLat", -85.0d) == -85.0d || k().getDoubleExtra("KPickPoiLong", -85.0d) == -1000.0d) ? false : true;
    }

    public final void y(v1 v1Var) {
        t1 t1Var;
        t1 t1Var2;
        ValueAnimator valueAnimatorOfInt;
        v1 v1Var2 = v1.OPENED;
        if (v1Var2 == v1Var && this.S) {
            return;
        }
        if (v1.COLLAPSED == v1Var && !this.S) {
            return;
        }
        int i16 = 0;
        if (this.f136254q1.getVisibility() != 0) {
            View view = this.f136254q1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "playDrawerAnimation", "(Lcom/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$TopMarginState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI", "playDrawerAnimation", "(Lcom/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$TopMarginState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.Q = false;
        if (v1Var2 == v1Var) {
            u();
            t1Var = new t1(this, 0.0f, 0.0f, 0.0f, -(u() - this.N));
            t1Var2 = new t1(this, 0.0f, 0.0f, 0.0f, -this.P);
            valueAnimatorOfInt = ValueAnimator.ofInt(0, this.f136256r1);
        } else {
            u();
            t1Var = new t1(this, 0.0f, 0.0f, 0.0f, this.M - u());
            t1Var2 = new t1(this, 0.0f, 0.0f, 0.0f, this.P);
            valueAnimatorOfInt = ValueAnimator.ofInt(this.f136256r1, 0);
        }
        y0 y0Var = new y0(this, v1Var);
        valueAnimatorOfInt.addUpdateListener(new z0(this));
        t1Var.setDuration(200L);
        t1Var.setFillEnabled(true);
        t1Var.setFillAfter(true);
        t1Var.setAnimationListener(y0Var);
        RelativeLayout relativeLayout = this.L;
        List list = t1Var.f136227d;
        ((ArrayList) list).add(relativeLayout);
        int i17 = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i17 >= arrayList2.size()) {
                break;
            }
            ((View) arrayList2.get(i17)).startAnimation(t1Var);
            i17++;
        }
        t1Var2.setDuration(200L);
        t1Var2.setFillEnabled(true);
        t1Var2.setFillAfter(true);
        FrameLayout frameLayout = this.T;
        List list2 = t1Var2.f136227d;
        ((ArrayList) list2).add(frameLayout);
        while (true) {
            ArrayList arrayList3 = (ArrayList) list2;
            if (i16 >= arrayList3.size()) {
                valueAnimatorOfInt.setDuration(200L).start();
                return;
            } else {
                ((View) arrayList3.get(i16)).startAnimation(t1Var2);
                i16++;
            }
        }
    }

    public final void z() {
        ArrayList arrayList = new ArrayList(5);
        for (int i16 = 0; i16 < 5 && i16 < this.f136259t.getCount(); i16++) {
            arrayList.add(this.f136259t.getItem(i16));
        }
        ArrayList arrayList2 = new ArrayList(5);
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            if (i17 == 0) {
                arrayList2.add((d0) arrayList.get(0));
            } else {
                d0 d0Var = (d0) arrayList.get(i17);
                d0 d0Var2 = (d0) arrayList2.get(arrayList2.size() - 1);
                if (TencentLocationUtils.distanceBetween(d0Var.f136107d, d0Var.f136106c, d0Var2.f136107d, d0Var2.f136106c) > 5000.0d) {
                    break;
                } else {
                    arrayList2.add(d0Var);
                }
            }
        }
        q();
        for (int i18 = 0; i18 < arrayList2.size(); i18++) {
            d0 item = this.f136259t.getItem(i18);
            PoiPoint poiPoint = new PoiPoint(this.f136238d, this.f136239e);
            poiPoint.setPosition(i18);
            poiPoint.setOnPointClick(this.f136272y1);
            ((HashMap) this.A1).put(item.f136107d + "" + item.f136106c, poiPoint);
            poiPoint.b(item.f136107d, item.f136106c, false);
        }
        if (arrayList2.size() <= 0) {
            return;
        }
        if (1 == arrayList2.size()) {
            this.f136265w.g1(((d0) arrayList2.get(0)).f136118o, ((d0) arrayList2.get(0)).f136119p);
            this.f136239e.getIController().animateTo(((d0) arrayList2.get(0)).f136107d, ((d0) arrayList2.get(0)).f136106c, x8.K0(((d0) arrayList2.get(0)).f136118o) ? 15 : 18);
            return;
        }
        ArrayList arrayList3 = new ArrayList(5);
        for (int i19 = 0; i19 < arrayList2.size(); i19++) {
            d0 d0Var3 = (d0) arrayList2.get(i19);
            arrayList3.add(new LatLng(d0Var3.f136107d, d0Var3.f136106c));
        }
        LatLngBounds latLngBoundsBuild = LatLngBounds.builder().include(arrayList3).build();
        if (Double.isInfinite(latLngBoundsBuild.getNortheast().getLatitude()) || Double.isNaN(latLngBoundsBuild.getNortheast().getLongitude()) || Double.isInfinite(latLngBoundsBuild.getSouthwest().getLatitude()) || Double.isNaN(latLngBoundsBuild.getSouthwest().getLongitude())) {
            return;
        }
        this.f136239e.animateCamera(CameraUpdateFactory.newLatLngBounds(latLngBoundsBuild, 250));
    }
}
