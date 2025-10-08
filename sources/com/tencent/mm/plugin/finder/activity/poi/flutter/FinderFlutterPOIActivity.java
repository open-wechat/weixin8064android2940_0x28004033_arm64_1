package com.tencent.mm.plugin.finder.activity.poi.flutter;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import bo2.b;
import bo2.q;
import bv4.n0;
import co2.c;
import co2.g;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.m5;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.plugin.fav.ui.z9;
import com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader;
import com.tencent.mm.plugin.finder.storage.c40;
import com.tencent.mm.plugin.finder.storage.d40;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.repairer.config.location.RepairerConfigPOIDetailShowETA;
import com.tencent.mm.repairer.config.location.RepairerConfigPOIEnablePrefetchList;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.vas.VASCommonFragment;
import com.tencent.pigeon.finder.POIFlutterAPI;
import com.tencent.pigeon.finder.POIFlutterDataReport;
import d05.z;
import di5.a;
import di5.l;
import di5.p;
import dz0.w6;
import fk2.f3;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import n22.f;
import n22.h;
import n22.i;
import n22.l0;
import n22.m0;
import n22.o0;
import n22.t;
import n22.u;
import oh5.n;
import org.json.JSONException;
import p22.m;
import p55.d;
import pp2.k9;
import pp2.l8;
import pp2.n8;
import q40.e1;
import q40.s0;
import r40.f0;
import r40.g0;
import r40.h0;
import r40.j0;
import s65.x;
import vz1.b4;
import wk5.i0;
import wq4.al2;
import wq4.kr4;
import wq4.kw5;
import wq4.ng2;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0003\u0007\b\tB\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/finder/activity/poi/flutter/FinderFlutterPOIActivity;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Ln22/m0;", "Lpp2/n8;", "Lbo2/b;", "<init>", "()V", "n22/b", "n22/e", "n22/f", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes2.dex */
public final class FinderFlutterPOIActivity extends MMFinderUI implements m0, n8, b {

    /* renamed from: v1 */
    public static final /* synthetic */ int f96068v1 = 0;
    public boolean A;
    public boolean B;
    public int C;
    public long D;
    public int E;
    public q F;
    public View G;
    public boolean H;
    public l I;

    /* renamed from: J */
    public p f96069J;
    public p K;
    public di5.q L;
    public a M;
    public a N;
    public a P;
    public a Q;
    public boolean R;
    public m S;
    public boolean T;
    public boolean V;
    public c40 X;
    public boolean Y;
    public ViewTreeObserver.OnGlobalLayoutListener Z;

    /* renamed from: l1 */
    public q2 f96070l1;

    /* renamed from: p0 */
    public boolean f96071p0;

    /* renamed from: p1 */
    public double f96072p1;

    /* renamed from: q */
    public WeakReference f96073q;

    /* renamed from: q1 */
    public double f96074q1;

    /* renamed from: r */
    public WeakReference f96075r;

    /* renamed from: r1 */
    public String f96076r1;

    /* renamed from: s */
    public l0 f96077s;

    /* renamed from: s1 */
    public String f96078s1;

    /* renamed from: t */
    public boolean f96079t;

    /* renamed from: t1 */
    public String f96080t1;

    /* renamed from: u */
    public kw5 f96081u;

    /* renamed from: u1 */
    public Integer f96082u1;

    /* renamed from: v */
    public kr4 f96083v;

    /* renamed from: w */
    public boolean f96084w;

    /* renamed from: x */
    public int f96085x;

    /* renamed from: y */
    public boolean f96087y;

    /* renamed from: y0 */
    public q2 f96088y0;

    /* renamed from: z */
    public boolean f96089z;
    public final p22.b U = new p22.b();
    public l8 W = l8.f329503g;

    /* renamed from: x0 */
    public final x0 f96086x0 = y0.b();

    public static final void T6(FinderFlutterPOIActivity finderFlutterPOIActivity) {
        kw5 kw5Var = finderFlutterPOIActivity.f96081u;
        if (kw5Var == null) {
            m2.j("MicroMsg.FinderFlutterPOIActivity", "skip requesting poi stream since location is empty", null);
            return;
        }
        WeakReference weakReference = new WeakReference(finderFlutterPOIActivity);
        int intExtra = finderFlutterPOIActivity.getIntent().getIntExtra("KEY_ENTER_MEDIA_TAB_TYPE", 0);
        String stringExtra = finderFlutterPOIActivity.getIntent().getStringExtra("key_bypass_buffer");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String str = stringExtra;
        l0 l0Var = finderFlutterPOIActivity.f96077s;
        if (l0Var != null) {
            l0Var.g(kw5Var, finderFlutterPOIActivity.W, finderFlutterPOIActivity.D, Integer.valueOf(finderFlutterPOIActivity.E), intExtra, str, new h(weakReference), new i(weakReference));
        }
    }

    public static final boolean U6(FinderFlutterPOIActivity finderFlutterPOIActivity) {
        a aVar = finderFlutterPOIActivity.Q;
        if (aVar != null) {
            return ((Boolean) aVar.invoke()).booleanValue();
        }
        return false;
    }

    public static final void V6(FinderFlutterPOIActivity finderFlutterPOIActivity, float f16, boolean z16, boolean z17) {
        l0 l0Var;
        POIFlutterAPI pOIFlutterAPI;
        if (finderFlutterPOIActivity.H && z16) {
            finderFlutterPOIActivity.H = false;
        }
        if (finderFlutterPOIActivity.f96089z || finderFlutterPOIActivity.H) {
            f16 = 1.0f;
        }
        if (z17 || (l0Var = finderFlutterPOIActivity.f96077s) == null || (pOIFlutterAPI = l0Var.f308304f) == null) {
            return;
        }
        pOIFlutterAPI.updateScrollState(f16, o0.a("updateScrollState"));
    }

    public static void a7(FinderFlutterPOIActivity finderFlutterPOIActivity, FragmentActivity fragmentActivity, VASCommonFragment vASCommonFragment, q qVar, ViewGroup viewGroup, Integer num, Integer num2, int i16, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            qVar = null;
        }
        if ((i17 & 8) != 0) {
            viewGroup = null;
        }
        if ((i17 & 16) != 0) {
            num = null;
        }
        if ((i17 & 32) != 0) {
            num2 = 0;
        }
        if ((i17 & 64) != 0) {
            i16 = 0;
        }
        finderFlutterPOIActivity.getClass();
        finderFlutterPOIActivity.f96073q = new WeakReference(vASCommonFragment);
        finderFlutterPOIActivity.f96075r = new WeakReference(fragmentActivity);
        finderFlutterPOIActivity.f96080t1 = String.valueOf(System.currentTimeMillis());
        finderFlutterPOIActivity.f96082u1 = num2;
        finderFlutterPOIActivity.C = i16;
        if (fragmentActivity instanceof AppCompatActivity) {
            AppCompatActivity activity = (AppCompatActivity) fragmentActivity;
            o.g(activity, "activity");
            al2 al2VarJ3 = ((jz) ((k9) z.f207384a.a(activity).c(k9.class))).J3();
            finderFlutterPOIActivity.f96076r1 = al2VarJ3.getString(1);
            finderFlutterPOIActivity.f96078s1 = al2VarJ3.getString(2);
        }
        if (qVar != null) {
            finderFlutterPOIActivity.F = qVar;
        } else if (viewGroup != null && num != null) {
            float fX6 = finderFlutterPOIActivity.X6(fragmentActivity);
            m2.j("MicroMsg.FinderFlutterPOIActivity", "expand :" + fX6, null);
            bo2.a aVar = new bo2.a();
            aVar.f17177d = fX6;
            aVar.f17176c = true;
            aVar.f17179f = new c(viewGroup);
            View viewFindViewById = fragmentActivity.findViewById(num.intValue());
            o.f(viewFindViewById, "findViewById(...)");
            finderFlutterPOIActivity.F = aVar.c((ViewGroup) viewFindViewById);
        }
        q qVar2 = finderFlutterPOIActivity.F;
        if (qVar2 != null) {
            ((ArrayList) qVar2.V).add(finderFlutterPOIActivity);
        }
        q qVar3 = finderFlutterPOIActivity.F;
        if (qVar3 != null) {
            qVar3.setHeaderComponent(new g(fragmentActivity, R.color.f, R.color.BW_93, R.drawable.aar, false, true));
        }
        q qVar4 = finderFlutterPOIActivity.F;
        if (qVar4 != null) {
            qVar4.setBackgroundComponent(new n22.b(finderFlutterPOIActivity, fragmentActivity));
        }
        q qVar5 = finderFlutterPOIActivity.F;
        if (qVar5 != null) {
            f fVar = new f(finderFlutterPOIActivity);
            fVar.f25580a = qVar5;
            ((HashSet) qVar5.S).add(fVar);
        }
        q qVar6 = finderFlutterPOIActivity.F;
        if (qVar6 != null) {
            qVar6.setContentReachTop(new n22.p(finderFlutterPOIActivity));
        }
        q qVar7 = finderFlutterPOIActivity.F;
        if (qVar7 == null) {
            return;
        }
        qVar7.setOnInterceptScroll(new n22.q(finderFlutterPOIActivity));
    }

    @Override // pp2.n8
    public void A2(di5.q qVar) {
        this.L = qVar;
    }

    @Override // pp2.n8
    public void F4(l lVar) {
        this.I = lVar;
    }

    @Override // pp2.n8
    public void G5(a aVar) {
        this.Q = aVar;
    }

    @Override // pp2.n8
    public boolean K3() throws Resources.NotFoundException {
        POIFlutterAPI pOIFlutterAPI;
        if (this.H) {
            return false;
        }
        q qVar = this.F;
        float translation = qVar != null ? qVar.getTranslation() : 0.0f;
        q qVar2 = this.F;
        if (translation >= (qVar2 != null ? qVar2.getBorderPeek() : 0.0f)) {
            return false;
        }
        q qVar3 = this.F;
        if (qVar3 != null) {
            FinderDraggableLayout.b(qVar3, false, null, false, null, 14, null);
        }
        l0 l0Var = this.f96077s;
        if (l0Var != null && (pOIFlutterAPI = l0Var.f308304f) != null) {
            pOIFlutterAPI.scrollToTop(o0.a("scrollToTop"));
        }
        if (!this.f96089z) {
            d7(false);
        }
        return true;
    }

    @Override // pp2.n8
    public void L2(a aVar) {
        this.M = aVar;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        Intent intent = getIntent();
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("key_from_type") : null;
        l8 l8Var = serializableExtra instanceof l8 ? (l8) serializableExtra : null;
        Serializable serializableExtra2 = intent != null ? intent.getSerializableExtra("key_half_screen_mode") : null;
        q22.a aVar = serializableExtra2 instanceof q22.a ? (q22.a) serializableExtra2 : null;
        if (l8Var == l8.f329501e) {
            return 81;
        }
        return aVar == q22.a.f332540f ? 303 : 26;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0010  */
    @Override // bo2.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Rect O1(bo2.q r5) {
        /*
            r4 = this;
            java.lang.String r0 = "drawer"
            kotlin.jvm.internal.o.g(r5, r0)
            n22.l0 r0 = r4.f96077s
            r1 = 0
            if (r0 == 0) goto L10
            boolean r0 = r0.f308306h
            r2 = 1
            if (r0 != r2) goto L10
            goto L11
        L10:
            r2 = r1
        L11:
            if (r2 == 0) goto L2a
            androidx.appcompat.app.AppCompatActivity r0 = r4.getContext()
            com.tencent.mm.ui.pg r0 = com.tencent.mm.ui.qg.a(r0)
            android.graphics.Rect r2 = new android.graphics.Rect
            float r5 = r5.getTranslation()
            int r5 = (int) r5
            int r3 = r0.f196354a
            int r0 = r0.f196355b
            r2.<init>(r1, r5, r3, r0)
            return r2
        L2a:
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity.O1(bo2.q):android.graphics.Rect");
    }

    @Override // pp2.n8
    public void Q5(p pVar) {
        this.K = pVar;
    }

    @Override // pp2.n8
    public void S3(String eventId, Map paramMap) {
        o.g(eventId, "eventId");
        o.g(paramMap, "paramMap");
        lf0.g gVar = new lf0.g();
        for (Map.Entry entry : paramMap.entrySet()) {
            gVar.h((String) entry.getKey(), entry.getValue());
        }
        POIFlutterDataReport pOIFlutterDataReportB7 = b7();
        if (pOIFlutterDataReportB7 != null) {
            String string = gVar.toString();
            o.f(string, "toString(...)");
            pOIFlutterDataReportB7.reportPOIDetailPageCustomEvent(eventId, string, t.f308326d);
        }
    }

    @Override // pp2.n8
    public void V4() {
        String string;
        String string2;
        String string3;
        kw5 kw5Var = this.f96081u;
        String str = (kw5Var == null || (string3 = kw5Var.getString(5)) == null) ? "" : string3;
        kw5 kw5Var2 = this.f96081u;
        String str2 = (kw5Var2 == null || (string2 = kw5Var2.getString(3)) == null) ? "" : string2;
        kw5 kw5Var3 = this.f96081u;
        String str3 = (kw5Var3 == null || (string = kw5Var3.getString(4)) == null) ? "" : string;
        kw5 kw5Var4 = this.f96081u;
        float f16 = kw5Var4 != null ? kw5Var4.getFloat(0) : 0.0f;
        kw5 kw5Var5 = this.f96081u;
        r40.l0 l0Var = new r40.l0(str, str2, str3, f16, kw5Var5 != null ? kw5Var5.getFloat(1) : 0.0f);
        h0 h0Var = (h0) n0.c(h0.class);
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        ((s0) h0Var).aa(context, l0Var);
    }

    public final String W6(boolean z16) {
        String string;
        int i16;
        int a16 = getA();
        lf0.g gVar = new lf0.g();
        long j16 = this.D;
        String str = "";
        gVar.h("source_feedid", j16 != 0 ? v.t(j16) : "");
        if (!z16 || (i16 = this.E) == 0) {
            gVar.o("comment_scene", a16);
        } else {
            gVar.o("comment_scene", i16);
        }
        gVar.o("ref_commentscene", this.E);
        kw5 kw5Var = this.f96081u;
        if (kw5Var != null && (string = kw5Var.getString(5)) != null) {
            str = string;
        }
        gVar.h("poiid", str);
        gVar.o("is_pre_load", this.Y ? 1 : 0);
        String strMd = ((f3) n0.c(f3.class)).Md(this.D, this.E);
        if (this.f96076r1 == null || this.f96078s1 == null) {
            AppCompatActivity context = getContext();
            o.f(context, "getContext(...)");
            al2 al2VarJ3 = ((jz) ((k9) z.f207384a.a(context).c(k9.class))).J3();
            String string2 = this.f96076r1;
            if (string2 == null) {
                string2 = al2VarJ3.getString(1);
            }
            this.f96076r1 = string2;
            String string3 = this.f96078s1;
            if (string3 == null) {
                string3 = al2VarJ3.getString(2);
            }
            this.f96078s1 = string3;
        }
        gVar.h("finder_context_id", this.f96076r1);
        gVar.h("finder_tab_context_id", this.f96078s1);
        gVar.h("source_session_buffer", strMd);
        String string4 = gVar.toString();
        o.f(string4, "toString(...)");
        return string4;
    }

    public final float X6(Context context) {
        int i16;
        if (!this.f96087y) {
            double d16 = this.f96074q1;
            return d16 <= 0.0d ? x.a(context, 233.0f) : ((float) d16) + x.a(a3.f181960a, 28.0f);
        }
        int iH = nk.h(context);
        int iC = nk.c(context == null ? a3.f181960a : context);
        Point pointB = nk.b(a3.f181960a);
        int i17 = pointB.x;
        int i18 = pointB.y;
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (z16) {
            i16 = i18 - iC;
        } else {
            if (i18 >= i17) {
                i17 = i18;
            }
            i16 = i17 - iC;
        }
        float f16 = i16;
        float fA = (f16 - iH) - x.a(context, 44.0f);
        m2.j("MicroMsg.FinderFlutterPOIActivity", "expandContentHeightPx=" + fA + " realHeight " + f16 + " statusBarSize " + iH, null);
        return fA;
    }

    @Override // pp2.n8
    public void Y5(a aVar) {
        this.P = aVar;
    }

    public final String Y6() {
        String string;
        StringBuilder sb6 = new StringBuilder("favpoi_");
        kw5 kw5Var = this.f96081u;
        sb6.append(kw5Var != null ? kw5Var.getString(5) : null);
        String string2 = sb6.toString();
        kw5 kw5Var2 = this.f96081u;
        String string3 = kw5Var2 != null ? kw5Var2.getString(5) : null;
        if (!(string3 == null || string3.length() == 0)) {
            return string2;
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(string2);
        kw5 kw5Var3 = this.f96081u;
        if (kw5Var3 == null || (string = kw5Var3.getString(3)) == null) {
            string = "";
        }
        sb7.append(string);
        String string4 = sb7.toString();
        String stringExtra = getIntent().getStringExtra("kRemark");
        if (stringExtra == null) {
            return string4;
        }
        return string4 + stringExtra;
    }

    @Override // pp2.n8
    public void Z5(a aVar) {
    }

    public final void Z6() {
        if (this.f96077s == null) {
            return;
        }
        if (this.f96089z) {
            d7(true);
            return;
        }
        POIFlutterDataReport pOIFlutterDataReportB7 = b7();
        if (pOIFlutterDataReportB7 != null) {
            pOIFlutterDataReportB7.onScreenAppear(o0.a("onScreenAppear"));
        }
    }

    public final POIFlutterDataReport b7() {
        l0 l0Var = this.f96077s;
        POIFlutterDataReport pOIFlutterDataReport = l0Var != null ? l0Var.f308305g : null;
        if (pOIFlutterDataReport == null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (vs4.c.a()) {
                m2.s("MicroMsg.FinderFlutterPOIActivity", "requireDataReportAPI: null", null);
                throw new RuntimeException("requireDataReportAPI: null");
            }
        }
        return pOIFlutterDataReport;
    }

    public final byte[] c7() {
        String string;
        kr4 kr4Var = this.f96083v;
        if (kr4Var != null) {
            kw5 kw5Var = this.f96081u;
            if (kw5Var == null || (string = kw5Var.getString(5)) == null) {
                string = "";
            }
            kr4Var.set(0, string);
        }
        kr4 kr4Var2 = this.f96083v;
        if (kr4Var2 != null) {
            kw5 kw5Var2 = this.f96081u;
            kr4Var2.set(11, Float.valueOf(kw5Var2 != null ? kw5Var2.getFloat(1) : 0.0f));
        }
        kr4 kr4Var3 = this.f96083v;
        if (kr4Var3 != null) {
            kw5 kw5Var3 = this.f96081u;
            kr4Var3.set(12, Float.valueOf(kw5Var3 != null ? kw5Var3.getFloat(0) : 0.0f));
        }
        kr4 kr4Var4 = this.f96083v;
        if (kr4Var4 != null) {
            return kr4Var4.toByteArray();
        }
        return null;
    }

    public final void d7(boolean z16) {
        if (this.V == z16) {
            return;
        }
        m2.j("MicroMsg.FinderFlutterPOIActivity", "setIsExpand: " + z16, null);
        this.V = z16;
        POIFlutterDataReport pOIFlutterDataReportB7 = b7();
        if (pOIFlutterDataReportB7 != null) {
            pOIFlutterDataReportB7.setIsExpanded(z16, o0.a("setIsExpand"));
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dqk;
    }

    @Override // android.app.Activity
    /* renamed from: isDestroyed, reason: from getter */
    public boolean getF96079t() {
        return this.f96079t;
    }

    @Override // pp2.n8
    public void k0(a aVar) {
        this.N = aVar;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        kr4 kr4Var;
        Class cls;
        String string;
        l8 l8Var;
        kr4 kr4Var2;
        ng2 ng2Var;
        String string2;
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.a9e));
        View decorView = getWindow().getDecorView();
        o.f(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(1280);
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.w(new ColorDrawable(0));
            supportActionBar.o();
        }
        this.f96079t = false;
        this.V = getIntent().getBooleanExtra("key_drawer_expend", false);
        Serializable serializableExtra = getIntent().getSerializableExtra("key_from_type");
        l8 l8Var2 = serializableExtra instanceof l8 ? (l8) serializableExtra : null;
        if (l8Var2 == null) {
            l8Var2 = this.W;
        }
        this.W = l8Var2;
        boolean z16 = true;
        this.f96089z = getIntent().getSerializableExtra("key_half_screen_mode") == q22.a.f332540f;
        this.A = getIntent().getBooleanExtra("key_show_take_car_button", false);
        kw5 kw5Var = new kw5();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_location");
        String str = "";
        if (byteArrayExtra == null) {
            kw5Var = null;
        } else {
            try {
                kw5Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        this.f96081u = kw5Var;
        this.E = getIntent().getIntExtra("key_from_scene", 0);
        this.D = getIntent().getLongExtra("key_from_object_id", 0L);
        l8 l8Var3 = this.W;
        l8 l8Var4 = l8.f329501e;
        this.Y = l8Var3 != l8Var4 && new RepairerConfigPOIEnablePrefetchList().o();
        int a16 = getA();
        kw5 kw5Var2 = this.f96081u;
        if (kw5Var2 != null && (string2 = kw5Var2.getString(5)) != null) {
            str = string2;
        }
        Integer numValueOf = Integer.valueOf(a16);
        Integer numValueOf2 = Integer.valueOf(this.E);
        this.U.getClass();
        if (i0.w(str, "nearby_", false)) {
            i0.t(str, "nearby_", "qqmap_", false, 4, null);
        }
        c40 c40VarG0 = ((d40) ((n) ((w6) n0.c(w6.class)).f217492z).getValue()).G0(str);
        if (c40VarG0 == null || (ng2Var = c40VarG0.field_basicInfoResponse) == null) {
            kr4Var = null;
        } else {
            kr4Var = new kr4();
            kr4Var.set(0, str);
            kr4Var.set(6, ng2Var.getString(3));
            kr4Var.set(4, ng2Var.getString(1));
            kr4Var.set(5, ng2Var.getList(2));
            if (numValueOf != null) {
                kr4Var.set(2, Long.valueOf(numValueOf.intValue()));
            }
            if (numValueOf2 != null) {
                kr4Var.set(3, Long.valueOf(numValueOf2.intValue()));
            }
        }
        this.f96083v = kr4Var;
        if (kr4Var == null) {
            kw5 kw5Var3 = this.f96081u;
            if (kw5Var3 != null) {
                int i16 = this.E;
                kr4Var2 = new kr4();
                kr4Var2.set(0, kw5Var3.getString(5));
                kr4Var2.set(1, Long.valueOf(new Date().getTime()));
                cls = w6.class;
                kr4Var2.set(2, Long.valueOf(a16));
                kr4Var2.set(3, Long.valueOf(i16));
                String string3 = kw5Var3.getString(3);
                kr4Var2.set(4, string3 != null ? wk5.n0.q0(string3).toString() : null);
                String string4 = kr4Var2.getString(4);
                if (string4 == null || string4.length() == 0) {
                    kr4Var2.set(4, a3.f181960a.getString(R.string.vz));
                }
                kr4Var2.set(6, kw5Var3.getString(4));
            } else {
                cls = w6.class;
                kr4Var2 = null;
            }
            this.f96083v = kr4Var2;
        } else {
            cls = w6.class;
        }
        this.f96087y = getIntent().getIntExtra("map_view_type", 0) != 13;
        int iAa = ((z9) ((b4) n0.c(b4.class))).aa(Y6());
        if (iAa != -1) {
            this.f96085x = iAa;
            this.f96084w = true;
        }
        this.B = new RepairerConfigPOIDetailShowETA().o();
        if (!this.V || ((l8Var = this.W) != l8Var4 && l8Var != l8.f329502f)) {
            z16 = false;
        }
        this.H = z16;
        m2.j("MicroMsg.FinderFlutterPOIActivity", "FlutterPOI onCreate - isExpand=" + this.V + ", isFinderHalfScreen: " + this.f96089z + ", shouldShowTakeCarButton: " + this.A + ", shouldShowETA=" + this.B + ", location: " + this.f96081u + ", enterScene: " + this.E + ", fromObjectID: " + this.D + ",  isHoldHalfScreen=" + this.H + ", showPOIDetail=" + this.f96087y, null);
        if (this.f96087y) {
            kw5 kw5Var4 = this.f96081u;
            if (kw5Var4 == null) {
                m2.j("MicroMsg.FinderFlutterPOIActivity", "skip requesting poibasicinfo since location is empty", null);
            } else {
                WeakReference weakReference = new WeakReference(this);
                this.U.a(kw5Var4, getA(), this.E, Long.valueOf(this.D), false, np2.c.d(this), new u(weakReference), new n22.v(weakReference));
            }
        } else {
            m2.j("MicroMsg.FinderFlutterPOIActivity", "skip requesting poibasicinfo since showPoiDetail is false.", null);
        }
        if (!this.f96089z) {
            l8 l8Var5 = this.W;
            kw5 kw5Var5 = this.f96081u;
            c40 c40VarG02 = (kw5Var5 == null || (string = kw5Var5.getString(5)) == null || l8Var5 == l8.f329503g) ? null : ((d40) ((n) ((w6) n0.c(cls)).f217492z).getValue()).G0(string);
            this.X = c40VarG02;
            if (c40VarG02 != null) {
                StringBuilder sb6 = new StringBuilder("initData: poiCache lat:");
                c40 c40Var = this.X;
                sb6.append(c40Var != null ? Float.valueOf(c40Var.field_latitude) : null);
                sb6.append(", lng:");
                c40 c40Var2 = this.X;
                sb6.append(c40Var2 != null ? Float.valueOf(c40Var2.field_longitude) : null);
                m2.j("MicroMsg.FinderFlutterPOIActivity", sb6.toString(), null);
                p pVar = this.f96069J;
                if (pVar != null) {
                }
            }
        }
        if (this.A) {
            m2.j(((e1) ((j0) n0.c(j0.class))).f332952d, "preloadWeApp: ", null);
            ((h4) n0.c(h4.class)).ng(r5.N);
            ((m5) n0.c(m5.class)).l4("gh_ad64296dc8bd@app", "wx65cc950f42e8fff1", "modules/aggretakecar/pages/tripdetail/tripdetail.html?from=locationnew", 0);
        }
        if (this.B) {
            m2.j(((q40.o0) ((g0) n0.c(g0.class))).f332989d, "preloadWeApp: ", null);
            ((h4) n0.c(h4.class)).ng(r5.T);
            ((m5) n0.c(m5.class)).l4("gh_ff25a9b4394d@app", "wx7643d5f831302ab0", "modules/route/pages/index/index?from=wxpos_sendposition", 0);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        ViewTreeObserver viewTreeObserver;
        super.onDestroy();
        l0 l0Var = this.f96077s;
        if (l0Var != null) {
            Iterator it = ((LinkedHashMap) l0Var.f308311p).entrySet().iterator();
            while (it.hasNext()) {
                ((FinderPoiFeedLoader) ((Map.Entry) it.next()).getValue()).unregisterFetchDoneListener(l0Var.f308313r);
            }
        }
        this.F = null;
        ((q40.m0) ((f0) n0.c(f0.class))).aa(false);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.rl7);
        if (viewGroup != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.Z);
        }
        this.Z = null;
        this.f96079t = true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        if (this.f96077s == null) {
            return;
        }
        if (this.f96089z) {
            d7(false);
            return;
        }
        POIFlutterDataReport pOIFlutterDataReportB7 = b7();
        if (pOIFlutterDataReportB7 != null) {
            pOIFlutterDataReportB7.onScreenDisappear(o0.a("onScreenDisappear"));
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Z6();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        ViewTreeObserver viewTreeObserver;
        super.onStart();
        if (this.Z == null) {
            this.Z = new n22.o(this);
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id.rl7);
            if (viewGroup == null || (viewTreeObserver = viewGroup.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.addOnGlobalLayoutListener(this.Z);
        }
    }

    @Override // pp2.n8
    public void y6(p pVar) {
        this.f96069J = pVar;
    }
}
