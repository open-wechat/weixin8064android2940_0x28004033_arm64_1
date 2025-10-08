package com.tencent.mm.pluginsdk.ui.chat;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.PanelDynamicEnterActionStruct;
import com.tencent.mm.ui.base.MMDotView;
import com.tencent.mm.ui.base.MMFlipper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class AppPanel extends LinearLayout {
    public static int W = 215;

    /* renamed from: p0 */
    public static boolean f179639p0;
    public a0 A;
    public int B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public int f179640J;
    public boolean K;
    public int L;
    public boolean M;
    public boolean N;
    public Map P;
    public boolean Q;
    public List R;
    public int S;
    public final f T;
    public boolean U;
    public int V;

    /* renamed from: d */
    public SharedPreferences f179641d;

    /* renamed from: e */
    public final int f179642e;

    /* renamed from: f */
    public final long f179643f;

    /* renamed from: g */
    public final boolean[] f179644g;

    /* renamed from: h */
    public u f179645h;

    /* renamed from: i */
    public v f179646i;

    /* renamed from: m */
    public j4 f179647m;

    /* renamed from: n */
    public Context f179648n;

    /* renamed from: o */
    public List f179649o;

    /* renamed from: p */
    public MMFlipper f179650p;

    /* renamed from: q */
    public MMDotView f179651q;

    /* renamed from: r */
    public int f179652r;

    /* renamed from: s */
    public int f179653s;

    /* renamed from: t */
    public boolean f179654t;

    /* renamed from: u */
    public int f179655u;

    /* renamed from: v */
    public int f179656v;

    /* renamed from: w */
    public int f179657w;

    /* renamed from: x */
    public int f179658x;

    /* renamed from: y */
    public int f179659y;

    /* renamed from: z */
    public int f179660z;

    public AppPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f179642e = 4;
        this.f179643f = System.currentTimeMillis();
        this.f179644g = new boolean[24];
        this.f179654t = false;
        this.f179655u = 24;
        this.f179656v = 24;
        this.f179659y = 0;
        this.f179660z = -1;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = false;
        this.f179640J = 0;
        this.K = false;
        this.L = 0;
        this.M = false;
        this.N = false;
        this.P = null;
        this.Q = true;
        this.R = new LinkedList();
        this.S = -1;
        this.T = new m(this);
        this.U = true;
        this.V = -1;
        this.f179648n = context;
    }

    public static boolean a(AppPanel appPanel) {
        return com.tencent.mm.storage.d3.O3(appPanel.f179647m.c()) && ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Jc().O0(appPanel.f179647m.c()).field_actionPermission == 0;
    }

    public static void b(AppPanel appPanel) {
        appPanel.t(appPanel.f179648n.getString(R.string.exz));
    }

    public static void c(AppPanel appPanel, boolean z16) {
        if (!f179639p0) {
            appPanel.getClass();
            f179639p0 = true;
            ((rd5.t0) rd5.t0.f344539d).g(new t(appPanel));
        }
        if (z16) {
            appPanel.f179645h.d(0);
        } else {
            appPanel.f179645h.d(1);
        }
    }

    public static void e(AppPanel appPanel, String str) {
        appPanel.getClass();
        HashMap map = new HashMap();
        map.put("chat_name", appPanel.f179647m.c());
        map.put("enter_type", Integer.valueOf(bw.f0.a(appPanel.f179647m.d())));
        map.put("enter_sessionid", appPanel.f179647m.b());
        map.put("view_id", str);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map, 34004);
    }

    public static void f(AppPanel appPanel) {
        boolean z16;
        int i16;
        appPanel.getClass();
        com.tencent.mm.sdk.platformtools.m2.m("MicroMsg.AppPanel", "initAppGrid()", new Object[0]);
        int i17 = appPanel.f179652r;
        if (i17 == 0 || appPanel.f179653s == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppPanel", "init app grid: %s, %s", Integer.valueOf(i17), Integer.valueOf(appPanel.f179653s));
            return;
        }
        if (appPanel.f179660z == -1) {
            appPanel.f179650p.setToScreen(appPanel.f179659y);
        }
        int iD = com.tencent.mm.sdk.platformtools.j.d(appPanel.f179648n, 82.0f);
        int iD2 = com.tencent.mm.sdk.platformtools.j.d(appPanel.f179648n, 90.0f);
        appPanel.g();
        int i18 = !appPanel.Q ? appPanel.f179652r / iD : 4;
        int i19 = appPanel.f179653s;
        int i26 = i19 / iD2;
        if (i26 > 2) {
            i26 = 2;
        }
        int i27 = (i19 - (iD2 * i26)) / (i26 + 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "in initAppGrid, gridWidth = %d, gridHeight = %d, spacing:%d", Integer.valueOf(appPanel.f179652r), Integer.valueOf(appPanel.f179653s), Integer.valueOf(i27));
        int i28 = 1;
        if (i18 == 0) {
            i18 = 1;
        }
        if (i26 == 0) {
            i26 = 1;
        }
        appPanel.f179657w = i26;
        appPanel.f179658x = i26 * i18;
        if (appPanel.A.f179840j.f180351a) {
            appPanel.f179656v = appPanel.f179655u + appPanel.R.size();
        } else {
            appPanel.f179656v = appPanel.f179655u;
        }
        int i29 = appPanel.f179656v;
        ArrayList arrayList = appPanel.A.G;
        int size = i29 + (arrayList != null ? arrayList.size() : 0);
        appPanel.f179656v = size;
        int iCeil = (int) Math.ceil(size / appPanel.f179658x);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "in initAppGrid, totalItemCount = %d, itemsPerPage = %d, pageCount = %d visibleLocalAppCount = %d infoList = %d", Integer.valueOf(appPanel.f179656v), Integer.valueOf(appPanel.f179658x), Integer.valueOf(iCeil), Integer.valueOf(appPanel.f179655u), Integer.valueOf(appPanel.R.size()));
        int i36 = appPanel.S;
        if (i36 == iCeil) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "mLastPageCount == pageCount! [%s:%s]", Integer.valueOf(i36), Integer.valueOf(iCeil));
            z16 = false;
        } else {
            z16 = true;
        }
        if (z16) {
            appPanel.f179649o = new ArrayList();
            appPanel.f179650p.removeAllViews();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i37 = 16776;
        if (iCeil > 10) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(16776, 0, 1);
            g0Var.B(999L, 1L, 1L);
        }
        l lVar = new l(appPanel);
        ((rd5.t0) rd5.t0.f344539d).j(lVar, 5000L);
        long j16 = 0;
        int i38 = 0;
        while (true) {
            if (i38 >= iCeil) {
                break;
            }
            if (i38 >= iCeil) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppPanel", "my god! you see a ghost! %s", Integer.valueOf(iCeil));
                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var2.B(999L, 0L, 1L);
                g0Var2.c(i37, Integer.valueOf(i28), 0);
                break;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            AppGrid appGrid = (z16 || ((ArrayList) appPanel.f179649o).size() <= i38 || ((ArrayList) appPanel.f179649o).get(i38) == null) ? (AppGrid) View.inflate(appPanel.f179648n, R.layout.hv, null) : (AppGrid) ((ArrayList) appPanel.f179649o).get(i38);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "[initAppGrid] i:%s cost:%sms", Integer.valueOf(i38), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            long jCurrentTimeMillis3 = j16 + (System.currentTimeMillis() - jCurrentTimeMillis2);
            List list = appPanel.R;
            Map map = appPanel.P;
            ArrayList arrayList2 = appPanel.A.G;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            appGrid.getClass();
            appGrid.f179634n = new e(appGrid, appGrid.f179628e, list, map, arrayList2);
            appGrid.setBackgroundResource(0);
            appGrid.setAdapter((ListAdapter) appGrid.f179634n);
            appGrid.setOnItemClickListener(appGrid.f179637q);
            appGrid.setOnItemLongClickListener(appGrid.f179638r);
            Context context = appGrid.f179628e;
            appGrid.setPadding(com.tencent.mm.sdk.platformtools.j.d(context, 16.0f), com.tencent.mm.sdk.platformtools.j.d(context, 6.0f), com.tencent.mm.sdk.platformtools.j.d(context, 16.0f), 0);
            int i39 = appPanel.f179656v;
            int i46 = appPanel.f179658x;
            int i47 = appPanel.f179655u;
            appGrid.f179632i = i38;
            appGrid.f179629f = i39;
            appGrid.f179630g = i46;
            appGrid.f179631h = iCeil;
            appGrid.f179633m = i47;
            appGrid.setNumColumns(i18);
            if (i27 > 0) {
                Context context2 = appGrid.f179628e;
                appGrid.setPadding(com.tencent.mm.sdk.platformtools.j.d(context2, 16.0f), i27, com.tencent.mm.sdk.platformtools.j.d(context2, 16.0f), 0);
                appGrid.setVerticalSpacing(i27 / 2);
            }
            appGrid.setChattingContextRef(appPanel.f179647m.a());
            if (z16) {
                appPanel.f179650p.addView(appGrid, new LinearLayout.LayoutParams(-1, -2));
                ((ArrayList) appPanel.f179649o).add(appGrid);
            }
            i38++;
            j16 = jCurrentTimeMillis3;
            i28 = 1;
            i37 = 16776;
        }
        lVar.b();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "[initAppGrid] cost:%sms inflateCost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Long.valueOf(j16));
        Iterator it = ((ArrayList) appPanel.f179649o).iterator();
        while (it.hasNext()) {
            ((AppGrid) it.next()).setOnAppSelectedListener(appPanel.T);
        }
        if (((ArrayList) appPanel.f179649o).size() <= 1) {
            appPanel.f179651q.setVisibility(4);
            i16 = 0;
        } else {
            i16 = 0;
            appPanel.f179651q.setVisibility(0);
            appPanel.f179651q.setDotCount(((ArrayList) appPanel.f179649o).size());
            int curScreen = appPanel.f179650p.getCurScreen();
            appPanel.f179650p.setToScreen(curScreen);
            appPanel.f179651q.setSelectedDot(curScreen);
        }
        appPanel.S = iCeil;
        appPanel.requestLayout();
        if (appPanel.f179660z == -1) {
            return;
        }
        int size2 = appPanel.A.f179840j.f180351a ? appPanel.f179655u + appPanel.R.size() : appPanel.f179655u;
        int i48 = appPanel.f179660z + size2 + 1;
        int i49 = appPanel.f179658x;
        int i56 = i48 / i49;
        if (i48 % i49 <= 0) {
            i56--;
        }
        if (i56 < 0) {
            i56 = i16;
        }
        appPanel.f179659y = i56;
        appPanel.f179650p.setToScreen(i56);
        appPanel.f179660z = -1;
        PanelDynamicEnterActionStruct panelDynamicEnterActionStruct = new PanelDynamicEnterActionStruct();
        panelDynamicEnterActionStruct.f56913d = 1L;
        panelDynamicEnterActionStruct.f56914e = 1L;
        StringBuilder sb6 = new StringBuilder();
        for (int i57 = i16; i57 < appPanel.getAppPanelUnCertainEnterArrayList().size(); i57++) {
            int i58 = appPanel.f179659y;
            int i59 = appPanel.f179660z + size2 + 1;
            int i66 = appPanel.f179658x;
            int i67 = i59 / i66;
            if (i59 % i66 <= 0) {
                i67--;
            }
            if (i67 < 0) {
                i67 = i16;
            }
            if (i58 == i67) {
                sb6.append(appPanel.getAppPanelUnCertainEnterArrayList().get(i57).Z1);
                sb6.append("|");
            }
        }
        panelDynamicEnterActionStruct.f56915f = panelDynamicEnterActionStruct.b("AppList", sb6.toString(), true);
        panelDynamicEnterActionStruct.k();
    }

    private int getPortHeightPX() {
        int i16 = this.V;
        return i16 > 0 ? i16 : com.tencent.mm.sdk.platformtools.j.d(this.f179648n, W);
    }

    public int getScreenOrientation() {
        Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
        return defaultDisplay.getWidth() < defaultDisplay.getHeight() ? 1 : 2;
    }

    public final void g() {
        int i16;
        if (this.B != 0) {
            this.B = 2;
            return;
        }
        boolean[] zArr = this.f179644g;
        int length = zArr.length;
        for (int i17 = 0; i17 < length; i17++) {
            zArr[i17] = true;
        }
        a0 a0Var = this.A;
        if (a0Var.f179833c.f180351a) {
            i16 = 0;
        } else {
            zArr[0] = false;
            i16 = 1;
        }
        if (!a0Var.f179832b.f180351a) {
            zArr[1] = false;
            i16++;
        }
        if (!a0Var.f179854x.f180351a) {
            zArr[20] = false;
            i16++;
        }
        if (!a0Var.f179855y.f180351a) {
            zArr[13] = false;
            i16++;
        }
        if (!a0Var.f179856z.f180351a) {
            zArr[14] = false;
            i16++;
        }
        boolean z16 = a0Var.A.f180351a;
        boolean zDa = ((v52.u0) ((zb5.c0) bv4.n0.c(zb5.c0.class))).da();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "roomEnable:%s, hideRoomLive:%s", Boolean.valueOf(z16), Boolean.valueOf(zDa));
        if (!z16 || zDa) {
            zArr[15] = false;
            i16++;
        }
        a0 a0Var2 = this.A;
        if (!a0Var2.f179846p.f180351a || !a0Var2.f179847q.f180351a) {
            zArr[6] = false;
            i16++;
        }
        if (!a0Var2.f179838h.f180351a) {
            zArr[18] = false;
            i16++;
        }
        if (!a0Var2.f179839i.f180351a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "disable remittance", null);
            zArr[9] = false;
            i16++;
        }
        a0 a0Var3 = this.A;
        if (!a0Var3.f179834d.f180351a) {
            zArr[16] = false;
            i16++;
        }
        if (!a0Var3.f179848r.f180351a) {
            zArr[17] = false;
            i16++;
        }
        if (!a0Var3.f179851u.f180351a) {
            zArr[3] = false;
            i16++;
        }
        if (!a0Var3.f179835e.f180351a) {
            zArr[12] = false;
            i16++;
        }
        if (!a0Var3.f179841k.f180351a) {
            zArr[5] = false;
            i16++;
        }
        if (!a0Var3.f179843m.f180351a || !a0Var3.f179842l.f180351a) {
            zArr[4] = false;
            i16++;
        }
        if (!a0Var3.f179837g.f180351a || !a0Var3.f179836f.f180351a) {
            zArr[2] = false;
            i16++;
        }
        if (!a0Var3.f179845o.f180351a || !a0Var3.f179844n.f180351a) {
            zArr[11] = false;
            i16++;
        }
        if (!a0Var3.f179850t.f180351a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "disable lucky money", null);
            zArr[7] = false;
            i16++;
        }
        if (!this.A.F.f180351a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "disable gift", null);
            zArr[8] = false;
            i16++;
        }
        a0 a0Var4 = this.A;
        if (!a0Var4.f179852v.f180351a) {
            zArr[19] = false;
            i16++;
        }
        if (!a0Var4.B.f180351a) {
            zArr[21] = false;
            i16++;
        }
        a0Var4.getClass();
        zArr[10] = false;
        int i18 = i16 + 1;
        a0 a0Var5 = this.A;
        if (!a0Var5.D.f180351a || !a0Var5.C.f180351a) {
            zArr[22] = false;
            i18++;
        }
        if (!a0Var5.E.f180351a) {
            zArr[23] = false;
            i18++;
        }
        this.f179655u = 24 - i18;
    }

    public ArrayList<x> getAppPanelUnCertainEnterArrayList() {
        ArrayList<x> arrayList = this.A.G;
        return arrayList == null ? new ArrayList<>() : arrayList;
    }

    public int getCurScreen() {
        MMFlipper mMFlipper = this.f179650p;
        if (mMFlipper != null) {
            return mMFlipper.getCurScreen();
        }
        return -1;
    }

    public int getPageMaxRowCount() {
        int i16 = this.f179657w;
        if (i16 != 0) {
            return i16;
        }
        int i17 = (this.f179656v + 3) / 4;
        if (i17 > 2) {
            return 2;
        }
        return i17;
    }

    public final boolean h(boolean z16) {
        if (z16) {
            return false;
        }
        int i16 = this.C;
        if (i16 == 1 || i16 == 2) {
            rg0.j1.i();
            int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
            if (iIntValue == 0 || iIntValue == 1 || iIntValue == 8) {
                return true;
            }
        }
        return false;
    }

    public void i(boolean z16) {
        this.A.f179836f.f180351a = !z16;
        g();
        boolean z17 = this.A.f179837g.f180351a;
    }

    public void j(boolean z16) {
        this.A.f179842l.f180351a = !z16;
        g();
        boolean z17 = this.A.f179843m.f180351a;
    }

    public int k(int i16) {
        boolean[] zArr = this.f179644g;
        int length = zArr.length;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            if (i17 >= length) {
                i18 = -1;
                break;
            }
            if (zArr[i17]) {
                if (i17 == i16) {
                    break;
                }
                i18++;
            }
            i17++;
        }
        if (i18 == -1) {
            return -1;
        }
        int i19 = i18 + 1;
        int i26 = this.f179658x;
        int i27 = i19 / i26;
        if (i19 % i26 <= 0) {
            i27--;
        }
        if (i27 < 0) {
            return 0;
        }
        return i27;
    }

    public void l(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "init: %s", Integer.valueOf(i16));
        this.A = new a0();
        this.C = i16;
        View.inflate(this.f179648n, R.layout.hy, this);
        this.f179651q = (MMDotView) findViewById(R.id.a1s);
        this.f179650p = (MMFlipper) findViewById(R.id.a1t);
        m();
        s();
        o(1000);
    }

    public final void m() {
        this.S = -1;
        this.f179650p.removeAllViews();
        this.f179650p.setOnMeasureListener(new g(this));
        this.f179650p.setOnFlipperViewShowedListener(new h(this));
        this.f179650p.setOnScreenChangedListener(new i(this));
        q();
    }

    public final void n(String str, String str2, int i16, String str3) {
        com.tencent.mm.pluginsdk.model.app.m mVar = new com.tencent.mm.pluginsdk.model.app.m();
        mVar.field_appId = str;
        mVar.field_openId = str2;
        mVar.field_appInfoFlag = 4;
        mVar.field_serviceAppInfoFlag = i16;
        mVar.field_serviceAppType = 1;
        mVar.field_serviceShowFlag = 3;
        mVar.field_status = 3;
        mVar.f250673q1 = 1;
        mVar.f250671p1 = str3;
        mVar.A = true;
        ((HashMap) this.P).put(str, mVar);
    }

    public final void o(int i16) {
        com.tencent.mm.sdk.platformtools.m2.m("MicroMsg.AppPanel", "loadData(%s)", Integer.valueOf(i16));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "loadData() delay: %s", Integer.valueOf(i16));
        ((rd5.t0) rd5.t0.f344539d).A("AppPanel-loadinfo");
        ((rd5.t0) rd5.t0.f344539d).k(new k(this), i16, "AppPanel-loadinfo");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        int i16 = configuration.orientation;
        if (i16 == 1 || i16 == 2) {
            if (i16 == 1) {
                this.Q = true;
            } else {
                this.Q = false;
            }
            setNeedRefreshHeight(true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "[dealOrientationChange]", null);
            this.f179654t = false;
            this.f179650p.setToScreen(0);
            m();
            requestLayout();
        }
    }

    public void p() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "app panel refleshed: %s", Integer.valueOf(this.C));
        o(0);
    }

    public void q() {
        if (this.U) {
            if (getScreenOrientation() == 2) {
                View viewFindViewById = findViewById(R.id.a1r);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
                layoutParams.height = com.tencent.mm.sdk.platformtools.j.d(this.f179648n, 158);
                viewFindViewById.setLayoutParams(layoutParams);
            } else {
                View viewFindViewById2 = findViewById(R.id.a1r);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
                layoutParams2.height = getPortHeightPX();
                viewFindViewById2.setLayoutParams(layoutParams2);
            }
            this.U = false;
        }
    }

    public void r() {
        boolean zNa;
        boolean z16 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).a().i() == 2;
        a0 a0Var = this.A;
        a0Var.f179837g.f180351a = true;
        a0Var.f179843m.f180351a = z16;
        oq4.l.g(oa.b.LOCATION);
        a0 a0Var2 = this.A;
        a0Var2.f179847q.f180351a = true;
        a0Var2.f179845o.f180351a = true;
        ((a60.h) ((y50.i0) bv4.n0.c(y50.i0.class))).getClass();
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_teenmode_show_chat_music, false);
        } else {
            zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_send_music_to_chat_enable, v55.y.RepairerConfig_Mv_SendMusicInChat_Int, 1) == 1;
        }
        this.A.D.f180351a = zNa;
    }

    public void s() {
        a0 a0Var = this.A;
        a0Var.f179831a.f180351a = true;
        a0Var.f179832b.f180351a = true;
        a0Var.f179833c.f180351a = true;
        a0Var.f179834d.f180351a = true;
        a0Var.f179835e.f180351a = true;
        a0Var.f179836f.f180351a = true;
        a0Var.f179837g.f180351a = true;
        a0Var.f179846p.f180351a = true;
        a0Var.f179844n.f180351a = true;
        a0Var.f179838h.f180351a = true;
        a0Var.f179839i.f180351a = true;
        a0Var.f179840j.f180351a = true;
        a0Var.f179841k.f180351a = true;
        a0Var.f179842l.f180351a = true;
        a0Var.f179843m.f180351a = true;
        a0Var.f179845o.f180351a = true;
        a0Var.f179847q.f180351a = true;
        a0Var.f179848r.f180351a = false;
        a0Var.f179849s.f180351a = true;
        a0Var.f179850t.f180351a = true;
        z zVar = a0Var.f179852v;
        zVar.f180351a = true;
        a0Var.f179853w.f180351a = true;
        zVar.f180351a = false;
        a0Var.B.f180351a = false;
        a0Var.f179854x.f180351a = true;
        a0Var.f179855y.f180351a = true;
        a0Var.f179856z.f180351a = true;
        a0Var.C.f180351a = true;
        a0Var.D.f180351a = true;
        a0Var.E.f180351a = false;
        a0Var.F.f180351a = true;
        this.I = false;
        this.f179640J = 0;
        this.K = false;
        this.L = 0;
        this.M = false;
        this.N = false;
        r();
        a0 a0Var2 = this.A;
        a0Var2.f179838h.f180351a = this.E;
        a0Var2.f179839i.f180351a = this.F;
        a0Var2.f179850t.f180351a = this.G;
        a0Var2.f179853w.f180351a = this.H;
        g();
    }

    public void setAppPanelListener(u uVar) {
        this.f179645h = uVar;
    }

    public void setAppPanelUnCertainEnterArrayList(ArrayList<x> arrayList) {
        this.A.G = arrayList;
    }

    public void setChattingContext(nx4.c cVar) {
    }

    public void setNeedRefreshHeight(boolean z16) {
        this.U = z16;
    }

    public void setOnSwitchPanelListener(v vVar) {
        this.f179646i = vVar;
    }

    public void setPortHeighDP(int i16) {
        if (W != i16) {
            W = i16;
            this.U = true;
        }
    }

    public void setPortHeighPx(int i16) {
        if (this.V != i16) {
            this.V = i16;
            this.U = true;
        }
    }

    public void setServiceShowFlag(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "setServiceShowFlag: %s", Integer.valueOf(i16));
        this.C = i16;
    }

    public void setUncertainEnterLocation(int i16) {
        this.f179660z = i16;
    }

    public final void t(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "showForbiddenDialog: %s", str);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this.f179648n);
        r1Var.g(str);
        r1Var.a(true);
        r1Var.m(R.string.l_e);
        r1Var.l(new s(this));
        r1Var.e(new r(this));
        r1Var.o();
    }

    public void setChattingContext(j4 j4Var) {
        this.f179647m = j4Var;
    }
}
