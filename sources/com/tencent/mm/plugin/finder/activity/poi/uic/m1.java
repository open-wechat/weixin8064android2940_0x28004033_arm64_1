package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.repairer.config.location.RepairerConfigPOIEnablePrefetchList;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.HardTouchableLayout;
import dz0.a8;
import fk2.p5;
import g32.f6;
import java.io.Serializable;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.i9;
import pp2.l8;
import wq4.al2;
import wq4.fx4;
import wq4.kw5;
import wq4.zg2;
import wq4.zw5;

/* loaded from: classes2.dex */
public final class m1 extends b22.l implements com.tencent.mm.modelbase.u0 {
    public boolean A;
    public boolean B;
    public kw5 C;
    public l8 D;
    public long E;
    public long F;
    public long G;
    public String H;
    public boolean I;

    /* renamed from: J */
    public long f96260J;
    public final String K;
    public final g1 L;
    public Fragment M;
    public final oh5.g N;
    public final u22.a P;
    public final oh5.g Q;

    /* renamed from: y */
    public boolean f96261y;

    /* renamed from: z */
    public boolean f96262z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.K = "FinderPoiDrawer";
        this.L = new g1(this);
        this.N = oh5.h.a(h1.f96242d);
        this.P = new u22.a(0, 1, null);
        this.Q = oh5.h.a(new i1(this));
    }

    public final void A4() throws Resources.NotFoundException {
        this.A = true;
        v4();
        if (this.F == 0) {
            this.F = System.currentTimeMillis();
        }
        if (this.E != 0) {
            if (this.G == 0) {
                this.G = System.currentTimeMillis();
            }
        } else {
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            this.H = ay1.c.g().e();
            this.E = System.currentTimeMillis();
            this.G = System.currentTimeMillis();
        }
    }

    public final void B4() {
        long j16;
        if (this.E != 0) {
            if (this.I) {
                rz.p pVar = (rz.p) bv4.n0.c(rz.p.class);
                String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
                String str = this.K;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j17 = this.E;
                long j18 = jCurrentTimeMillis - j17;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                String str2 = this.H;
                ux1.j[] jVarArr = ux1.j.f376747d;
                Activity context = getContext();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                String string = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3().getString(1);
                ((qz.k) pVar).aa(new vx1.g(strYa, str, j18, j17, jCurrentTimeMillis2, "", str2, 1, false, rz.m.f350841a, null, string == null ? "" : string, false, 0, false, 0, 0, null, 259328, null));
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                AppCompatActivity activity = getActivity();
                oh5.l[] lVarArr = new oh5.l[8];
                lVarArr[0] = new oh5.l("out_time", Long.valueOf(System.currentTimeMillis()));
                lVarArr[1] = new oh5.l("in_time", Long.valueOf(this.F));
                lVarArr[2] = new oh5.l("new_page_name", this.K);
                lVarArr[3] = new oh5.l("stay_time", Long.valueOf(System.currentTimeMillis() - this.F));
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                String strC = fx1.b.c();
                if (strC == null) {
                    strC = "";
                }
                lVarArr[4] = new oh5.l("finder_context_id", strC);
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                String strD = fx1.b.d();
                if (strD == null) {
                    strD = "";
                }
                lVarArr[5] = new oh5.l("finder_tab_context_id", strD);
                lVarArr[6] = new oh5.l("extra_info", rz.m.f350841a);
                lVarArr[7] = new oh5.l("special_enter_source", Integer.valueOf(((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ga()));
                ((kq1.a) vVar).hc("session_out", activity, ph5.c1.j(lVarArr), 24184);
                j16 = 0;
            } else {
                j16 = 0;
            }
            this.E = j16;
        }
    }

    public final void C4() {
        if (this.G != 0) {
            rz.p pVar = (rz.p) bv4.n0.c(rz.p.class);
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            String str = this.K;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = this.G;
            long j17 = jCurrentTimeMillis - j16;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            String str2 = this.H;
            ux1.j[] jVarArr = ux1.j.f376747d;
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            String string = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3().getString(1);
            ((qz.k) pVar).aa(new vx1.g(strYa, str, j17, j16, jCurrentTimeMillis2, "", str2, 0, false, rz.m.f350841a, null, string == null ? "" : string, false, 0, false, 0, 0, null, 259328, null));
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            AppCompatActivity activity = getActivity();
            oh5.l[] lVarArr = new oh5.l[8];
            lVarArr[0] = new oh5.l("out_time", Long.valueOf(System.currentTimeMillis()));
            lVarArr[1] = new oh5.l("new_page_name", this.K);
            lVarArr[2] = new oh5.l("in_time", Long.valueOf(this.G));
            lVarArr[3] = new oh5.l("stay_time", Long.valueOf(System.currentTimeMillis() - this.G));
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strC = fx1.b.c();
            if (strC == null) {
                strC = "";
            }
            lVarArr[4] = new oh5.l("finder_context_id", strC);
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strD = fx1.b.d();
            if (strD == null) {
                strD = "";
            }
            lVarArr[5] = new oh5.l("finder_tab_context_id", strD);
            lVarArr[6] = new oh5.l("extra_info", rz.m.f350841a);
            lVarArr[7] = new oh5.l("special_enter_source", Integer.valueOf(((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ga()));
            ((kq1.a) vVar).hc("page_out", activity, ph5.c1.j(lVarArr), 24184);
            this.G = 0L;
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void J3() {
        if (!((Boolean) ((oh5.n) this.N).getValue()).booleanValue()) {
            super.J3();
            return;
        }
        if (T3().size() <= 0) {
            HardTouchableLayout hardTouchableLayoutH = Q3().h();
            if (hardTouchableLayoutH == null) {
                return;
            }
            hardTouchableLayoutH.setVisibility(8);
            return;
        }
        HardTouchableLayout hardTouchableLayoutH2 = Q3().h();
        if (hardTouchableLayoutH2 == null) {
            return;
        }
        hardTouchableLayoutH2.setVisibility(0);
    }

    @Override // b22.l
    public int k4() {
        return R.layout.adu;
    }

    @Override // b22.l
    public void n4() {
        this.f96261y = getIntent().getBooleanExtra("key_drawer_mode", false);
        this.f96262z = getIntent().getBooleanExtra("key_drawer_allow_no_poiid", false);
        this.I = getIntent().getBooleanExtra("key_poi_drawer_report_stay", false);
        this.f96260J = getIntent().getLongExtra("key_from_object_id", 0L);
        Serializable serializableExtra = getIntent().getSerializableExtra("key_from_type");
        kw5 kw5Var = null;
        l8 l8Var = serializableExtra instanceof l8 ? (l8) serializableExtra : null;
        int intExtra = getIntent().getIntExtra("key_from_scene", 0);
        kw5 kw5Var2 = new kw5();
        Intent intent = getActivity().getIntent();
        byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("key_location") : null;
        if (byteArrayExtra != null) {
            try {
                kw5Var2.parseFrom(byteArrayExtra);
                kw5Var = kw5Var2;
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        kw5 kw5Var3 = kw5Var == null ? new kw5() : kw5Var;
        if (l8Var != l8.f329501e && new RepairerConfigPOIEnablePrefetchList().o()) {
            FinderPoiFeedLoader finderPoiFeedLoaderA = FinderPoiFeedLoader.A.a(kw5Var3, (144 & 2) != 0 ? 0L : this.f96260J, (144 & 4) != 0 ? null : l8Var, (144 & 8) != 0 ? null : Integer.valueOf(intExtra), (144 & 16) != 0 ? null : null, (144 & 32) == 0 ? ((a8) ((i9) bv4.n0.c(i9.class))).aa(getContext()) : null, (144 & 64) != 0 ? false : true, (144 & 128) != 0 ? "" : null);
            if (finderPoiFeedLoaderA != null) {
                finderPoiFeedLoaderA.requestRefresh();
            }
        }
        AppUIForegroundOwner.INSTANCE.addLifecycleCallback(this.L);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        super.onDestroy();
        AppUIForegroundOwner.INSTANCE.removeLifecycleCallback(this.L);
        B4();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        C4();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.E != 0) {
            this.G = System.currentTimeMillis();
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Resources.NotFoundException {
        if (n1Var instanceof f6) {
            rg0.j1.n().f345592b.s(5225, this);
            if (i16 == 0 && i17 == 0) {
                z4(((f6) n1Var).R());
            } else {
                q4(i17, str);
            }
        }
    }

    @Override // b22.l
    public void t4(String tabName, int i16, int i17) throws JSONException {
        zw5 zw5Var;
        fx4 fx4Var;
        kotlin.jvm.internal.o.g(tabName, "tabName");
        q22.e eVar = q22.e.f332550a;
        zg2 zg2Var = (zg2) this.f11280w;
        JSONObject jSONObjectB = eVar.b((zg2Var == null || (zw5Var = (zw5) zg2Var.getCustom(4)) == null || (fx4Var = zw5Var.f416444d) == null) ? null : fx4Var.f399475d, i16, "tabtype");
        p5 p5Var = p5.f230556a;
        AppCompatActivity context = getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        p5.e(p5Var, jzVar != null ? jzVar.J3() : null, "poitab", i17, jSONObjectB, false, 16, null);
    }

    @Override // b22.l
    public void v4() throws Resources.NotFoundException {
        IResponse iResponse;
        if (!this.f96261y || (this.A && !this.B)) {
            m2.j("MicroMsg.FinderPoiTabUIC", "startLoad", null);
            boolean z16 = true;
            this.B = true;
            kw5 kw5Var = new kw5();
            byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_location");
            if (byteArrayExtra == null) {
                kw5Var = null;
            } else {
                try {
                    kw5Var.parseFrom(byteArrayExtra);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            this.C = kw5Var;
            Serializable serializableExtra = getIntent().getSerializableExtra("key_from_type");
            this.D = serializableExtra instanceof l8 ? (l8) serializableExtra : null;
            if (this.f96261y && !this.f96262z) {
                String string = kw5Var != null ? kw5Var.getString(5) : null;
                if (string != null && string.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    ViewPager viewPager = this.f125650h;
                    if (viewPager != null) {
                        viewPager.post(new l1(this));
                        return;
                    }
                    return;
                }
            }
            Integer numValueOf = getIntent().hasExtra("key_from_scene") ? Integer.valueOf(getIntent().getIntExtra("key_from_scene", 0)) : null;
            FinderPoiFeedLoader finderPoiFeedLoaderA = FinderPoiFeedLoader.A.a(kw5Var, (144 & 2) != 0 ? 0L : 0L, (144 & 4) != 0 ? null : null, (144 & 8) != 0 ? null : null, (144 & 16) != 0 ? null : null, (144 & 32) == 0 ? null : null, (144 & 64) != 0 ? false : false, (144 & 128) != 0 ? "" : null);
            Object response = (finderPoiFeedLoaderA == null || (iResponse = finderPoiFeedLoaderA.f101688w) == null) ? null : iResponse.getResponse();
            zg2 zg2Var = response instanceof zg2 ? (zg2) response : null;
            if (zg2Var != null) {
                z4(zg2Var);
                return;
            }
            l8 l8Var = this.D;
            if (kw5Var == null || l8Var == null) {
                return;
            }
            f6 f6Var = new f6(kw5Var, l8Var, null, numValueOf, null, 0, 0, this.f96260J, null, 368, null);
            f6Var.f235461o = 0;
            rg0.j1.n().f345592b.g(f6Var);
            rg0.j1.n().f345592b.a(5225, this);
        }
    }

    public final void x4(List feedList, List incrementList) {
        kotlin.jvm.internal.o.g(feedList, "feedList");
        kotlin.jvm.internal.o.g(incrementList, "incrementList");
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        dl2.s sVar = dl2.t.f214868a;
        sVar.j(feedList, 33040, al2VarJ3);
        sVar.m(incrementList, 33040, "", true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0284  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z4(wq4.zg2 r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 840
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.activity.poi.uic.m1.z4(wq4.zg2):void");
    }
}
