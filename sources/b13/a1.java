package b13;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.location.model.LocationInfo;
import com.tencent.mm.plugin.location.ui.impl.TrackPoint;
import com.tencent.mm.plugin.location_soso.ViewManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import wq4.lj6;
import wq4.py4;
import wq4.xa6;
import yt4.e1;

/* loaded from: classes13.dex */
public class a1 {

    /* renamed from: x, reason: collision with root package name */
    public static final Object f10956x = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Context f10957a;

    /* renamed from: b, reason: collision with root package name */
    public final List f10958b;

    /* renamed from: c, reason: collision with root package name */
    public lj6 f10959c;

    /* renamed from: d, reason: collision with root package name */
    public TrackPoint f10960d;

    /* renamed from: k, reason: collision with root package name */
    public xa6 f10967k;

    /* renamed from: l, reason: collision with root package name */
    public final c13.h f10968l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f10969m;

    /* renamed from: s, reason: collision with root package name */
    public final View.OnTouchListener f10975s;

    /* renamed from: t, reason: collision with root package name */
    public final View.OnClickListener f10976t;

    /* renamed from: u, reason: collision with root package name */
    public final View.OnClickListener f10977u;

    /* renamed from: v, reason: collision with root package name */
    public final ru0.c f10978v;

    /* renamed from: w, reason: collision with root package name */
    public final x03.d0 f10979w;

    /* renamed from: e, reason: collision with root package name */
    public boolean f10961e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f10962f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f10963g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f10964h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f10965i = false;

    /* renamed from: j, reason: collision with root package name */
    public boolean f10966j = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f10970n = true;

    /* renamed from: o, reason: collision with root package name */
    public float f10971o = 0.0f;

    /* renamed from: p, reason: collision with root package name */
    public float f10972p = 0.0f;

    /* renamed from: q, reason: collision with root package name */
    public boolean f10973q = false;

    /* renamed from: r, reason: collision with root package name */
    public long f10974r = 0;

    public a1(Context context, c13.h hVar, boolean z16) {
        this.f10969m = false;
        u0 u0Var = new u0(this);
        this.f10975s = u0Var;
        this.f10976t = new v0(this);
        this.f10977u = new w0(this);
        this.f10978v = new x0(this);
        this.f10979w = new y0(this);
        this.f10957a = context;
        this.f10969m = z16;
        this.f10968l = hVar;
        this.f10958b = new ArrayList();
        hVar.setMapViewOnTouchListener(u0Var);
    }

    public void a(c13.h hVar) {
        if (this.f10959c == null) {
            return;
        }
        if (hVar.getZoomLevel() < 15) {
            c13.f iController = hVar.getIController();
            py4 py4Var = this.f10959c.f404112e;
            iController.animateTo(py4Var.f407788d, py4Var.f407789e, 15);
        } else {
            c13.f iController2 = hVar.getIController();
            py4 py4Var2 = this.f10959c.f404112e;
            iController2.animateTo(py4Var2.f407788d, py4Var2.f407789e);
        }
    }

    public void b() {
        m2.j("MicroMsg.TrackPointViewMgrImpl", "onPause() called", null);
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        ru0.p.d().k(this.f10978v);
        x03.j0.fa().c(this.f10979w);
    }

    public void c() {
        if (((e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ma(yt4.h0.LOCAION, new z0(this))) {
            return;
        }
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        ru0.p.d().h(this.f10978v, true);
        x03.j0.fa().a(this.f10979w);
    }

    public void d(boolean z16) {
        if (!z16) {
            this.f10965i = z16;
            return;
        }
        if (this.f10960d != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10997, "20", 0, 0, 0);
            this.f10965i = z16;
        }
    }

    public void e(boolean z16) {
        c13.h hVar;
        if (z16 && !this.f10964h && (hVar = this.f10968l) != null) {
            for (Object obj : hVar.getChilds()) {
                if (obj instanceof TrackPoint) {
                    TrackPoint trackPoint = (TrackPoint) obj;
                    trackPoint.f136043e.setVisibility(0);
                    ViewManager viewManager = trackPoint.f136051p;
                    if (viewManager != null) {
                        viewManager.toggleViewVisible(trackPoint.f136043e);
                    }
                }
            }
        }
        this.f10964h = z16;
    }

    public final void f() {
        lj6 lj6Var;
        double dAbs;
        double dAbs2;
        if (this.f10962f || (lj6Var = this.f10959c) == null) {
            return;
        }
        if (lj6Var != null) {
            LocationInfo locationInfo = x03.j0.sa().f419285p;
            if (this.f10959c == null || !x03.w.d(locationInfo.f135915e, locationInfo.f135916f)) {
                dAbs = 0.0d;
                dAbs2 = 0.0d;
            } else {
                dAbs = Math.abs(this.f10959c.f404112e.f407788d - locationInfo.f135915e) * 2.0d;
                dAbs2 = Math.abs(this.f10959c.f404112e.f407789e - locationInfo.f135916f) * 2.0d;
            }
            int i16 = 0;
            double d16 = dAbs;
            double d17 = dAbs2;
            while (true) {
                ArrayList arrayList = (ArrayList) this.f10958b;
                if (i16 >= arrayList.size()) {
                    break;
                }
                lj6 lj6Var2 = (lj6) arrayList.get(i16);
                if (lj6Var2 != null) {
                    py4 py4Var = lj6Var2.f404112e;
                    if (x03.w.d(py4Var.f407788d, py4Var.f407789e)) {
                        double dAbs3 = Math.abs(lj6Var2.f404112e.f407788d - this.f10959c.f404112e.f407788d) * 2.0d;
                        double dAbs4 = Math.abs(lj6Var2.f404112e.f407789e - this.f10959c.f404112e.f407789e) * 2.0d;
                        if (dAbs3 > d16) {
                            d16 = dAbs3;
                        }
                        if (dAbs4 > d17) {
                            d17 = dAbs4;
                        }
                        py4 py4Var2 = lj6Var2.f404112e;
                        double d18 = py4Var2.f407788d;
                        double d19 = py4Var2.f407789e;
                    }
                }
                i16++;
            }
            if (Math.abs(d16 - (-1000.0d)) >= 0.5d && Math.abs(d17 - (-1000.0d)) >= 0.5d) {
                double d26 = locationInfo.f135915e;
                double d27 = locationInfo.f135916f;
                lj6 lj6Var3 = this.f10959c;
                if (lj6Var3 != null) {
                    py4 py4Var3 = lj6Var3.f404112e;
                    this.f10968l.zoomToSpan(py4Var3.f407788d, py4Var3.f407789e, d16, d17);
                } else if (x03.w.d(d26, d27)) {
                    this.f10968l.zoomToSpan(locationInfo.f135915e, locationInfo.f135916f, d16, d17);
                }
            }
        }
        this.f10962f = true;
    }
}
