package xb2;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.model.guide.panel.LiveSquareGuidePanel$lifeObserver$1;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import com.tencent.mm.plugin.finder.live.view.GuideSquareLivingCardView;
import com.tencent.mm.plugin.finder.live.view.kc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dz0.w6;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import nz.r;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import v00.s;
import v72.o1;
import wq4.a62;
import wq4.p22;
import wq4.uj2;
import y00.i0;
import y62.kt;
import zd2.x0;

/* loaded from: classes3.dex */
public final class p extends com.tencent.mm.plugin.finder.live.widget.f implements View.OnClickListener {

    /* renamed from: t */
    public static final e f422195t = new e(null);

    /* renamed from: h */
    public final wb2.a f422196h;

    /* renamed from: i */
    public final a62 f422197i;

    /* renamed from: m */
    public q2 f422198m;

    /* renamed from: n */
    public final LiveSquareGuidePanel$lifeObserver$1 f422199n;

    /* renamed from: o */
    public o1 f422200o;

    /* renamed from: p */
    public uj2 f422201p;

    /* renamed from: q */
    public long f422202q;

    /* renamed from: r */
    public final oh5.g f422203r;

    /* renamed from: s */
    public p22 f422204s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r9v5, types: [com.tencent.mm.plugin.finder.live.model.guide.panel.LiveSquareGuidePanel$lifeObserver$1] */
    public p(wb2.a plugin, a62 guideData) {
        super(((kt) plugin).f431135a.B3(), false, null, false, 12, null);
        kotlin.jvm.internal.o.g(plugin, "plugin");
        kotlin.jvm.internal.o.g(guideData, "guideData");
        this.f422196h = plugin;
        this.f422197i = guideData;
        this.f422199n = new x() { // from class: com.tencent.mm.plugin.finder.live.model.guide.panel.LiveSquareGuidePanel$lifeObserver$1
            @l0(m.ON_PAUSE)
            public final void onPause() {
                i0 i0VarW = this.f105861d.w();
                if (i0VarW != null) {
                    i0.c(i0VarW, null, 1, null);
                }
            }

            @l0(m.ON_RESUME)
            public final void onResume() {
                this.f105861d.z();
            }
        };
        this.f422203r = oh5.h.a(new l(this));
        o1 o1Var = this.f422200o;
        if (o1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        FinderFixedTextView headerText = o1Var.f379914d;
        kotlin.jvm.internal.o.f(headerText, "headerText");
        sj.a(headerText);
        o1 o1Var2 = this.f422200o;
        if (o1Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        o1Var2.f379916f.setOnClickListener(this);
        o1 o1Var3 = this.f422200o;
        if (o1Var3 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        o1Var3.f379915e.setOnClickListener(this);
        o1 o1Var4 = this.f422200o;
        if (o1Var4 != null) {
            o1Var4.f379913c.setOnClickListener(this);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    public final void A() {
        i0 i0VarW = w();
        if (i0VarW != null) {
            i0.c(i0VarW, null, 1, null);
        }
        ((fg2.i0) w()).o();
    }

    public final void B(p22 p22Var) {
        o1 o1Var = this.f422200o;
        if (o1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        o1Var.f379920j.setVisibility(4);
        o1 o1Var2 = this.f422200o;
        if (o1Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        o1Var2.f379912b.setVisibility(0);
        o1 o1Var3 = this.f422200o;
        if (o1Var3 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        kt ktVar = (kt) this.f422196h;
        o1Var3.f379917g.setReportObj(ktVar.c());
        o1 o1Var4 = this.f422200o;
        if (o1Var4 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        o1Var4.f379919i.setReportObj(ktVar.c());
        o1 o1Var5 = this.f422200o;
        if (o1Var5 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        o1Var5.f379918h.setReportObj(ktVar.c());
        if (p22Var.f407000h.size() > 0) {
            o1 o1Var6 = this.f422200o;
            if (o1Var6 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            o1Var6.f379917g.post(new m(this, p22Var));
        } else {
            o1 o1Var7 = this.f422200o;
            if (o1Var7 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            o1Var7.f379917g.setVisibility(8);
        }
        LinkedList linkedList = p22Var.f407000h;
        if (linkedList.size() > 1) {
            o1 o1Var8 = this.f422200o;
            if (o1Var8 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            o1Var8.f379919i.setVisibility(0);
            o1 o1Var9 = this.f422200o;
            if (o1Var9 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            o1Var9.f379919i.post(new n(this, p22Var));
        } else {
            o1 o1Var10 = this.f422200o;
            if (o1Var10 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            o1Var10.f379919i.setVisibility(8);
        }
        if (linkedList.size() > 2) {
            o1 o1Var11 = this.f422200o;
            if (o1Var11 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            o1Var11.f379918h.setVisibility(0);
            o1 o1Var12 = this.f422200o;
            if (o1Var12 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            o1Var12.f379918h.post(new o(this, p22Var));
        } else {
            o1 o1Var13 = this.f422200o;
            if (o1Var13 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            o1Var13.f379918h.setVisibility(8);
        }
        this.f422204s = p22Var;
        ((fg2.i0) w()).e(null);
        z();
        StringBuilder sb6 = new StringBuilder("preloadSquare flag: ");
        a62 a62Var = this.f422197i;
        sb6.append(a62Var.getBoolean(4));
        m2.j("LiveSquareGuidePanel", sb6.toString(), null);
        if (a62Var.getBoolean(4)) {
            fc5.f fVar = (fc5.f) n0.c(fc5.f.class);
            fc5.e eVar = fc5.e.f227801h;
            uj2 uj2Var = this.f422201p;
            ((rh2.g) fVar).aa(eVar, 0.0f, new dc5.h("closeGuidePreload", 135, "", uj2Var != null ? uj2Var.getByteString(3) : null, null));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View b() {
        return g();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dow;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.a4f;
        WeImageView weImageView = (WeImageView) q5.b.a(rootView, R.id.a4f);
        if (weImageView != null) {
            i16 = R.id.cgi;
            RoundCornerRelativeLayout roundCornerRelativeLayout = (RoundCornerRelativeLayout) q5.b.a(rootView, R.id.cgi);
            if (roundCornerRelativeLayout != null) {
                i16 = R.id.che;
                LinearLayout linearLayout = (LinearLayout) q5.b.a(rootView, R.id.che);
                if (linearLayout != null) {
                    i16 = R.id.r_7;
                    TextView textView = (TextView) q5.b.a(rootView, R.id.r_7);
                    if (textView != null) {
                        i16 = R.id.gz9;
                        FinderFixedTextView finderFixedTextView = (FinderFixedTextView) q5.b.a(rootView, R.id.gz9);
                        if (finderFixedTextView != null) {
                            i16 = R.id.ra1;
                            RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(rootView, R.id.ra1);
                            if (relativeLayout != null) {
                                i16 = R.id.ra6;
                                WeButton weButton = (WeButton) q5.b.a(rootView, R.id.ra6);
                                if (weButton != null) {
                                    i16 = R.id.icl;
                                    GuideSquareLivingCardView guideSquareLivingCardView = (GuideSquareLivingCardView) q5.b.a(rootView, R.id.icl);
                                    if (guideSquareLivingCardView != null) {
                                        i16 = R.id.ifc;
                                        GuideSquareLivingCardView guideSquareLivingCardView2 = (GuideSquareLivingCardView) q5.b.a(rootView, R.id.ifc);
                                        if (guideSquareLivingCardView2 != null) {
                                            i16 = R.id.ig2;
                                            GuideSquareLivingCardView guideSquareLivingCardView3 = (GuideSquareLivingCardView) q5.b.a(rootView, R.id.ig2);
                                            if (guideSquareLivingCardView3 != null) {
                                                i16 = R.id.ihm;
                                                LinearLayout linearLayout2 = (LinearLayout) q5.b.a(rootView, R.id.ihm);
                                                if (linearLayout2 != null) {
                                                    i16 = R.id.imc;
                                                    ProgressBar progressBar = (ProgressBar) q5.b.a(rootView, R.id.imc);
                                                    if (progressBar != null) {
                                                        this.f422200o = new o1((NestedScrollView) rootView, weImageView, roundCornerRelativeLayout, linearLayout, textView, finderFixedTextView, relativeLayout, weButton, guideSquareLivingCardView, guideSquareLivingCardView2, guideSquareLivingCardView3, linearLayout2, progressBar);
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i16)));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        com.tencent.mm.protobuf.g byteString;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/model/guide/panel/LiveSquareGuidePanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        o1 o1Var = this.f422200o;
        if (o1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        int id6 = o1Var.f379915e.getId();
        e eVar = f422195t;
        wb2.a aVar = this.f422196h;
        if (numValueOf != null && numValueOf.intValue() == id6) {
            eVar.a(2);
            ((kt) aVar).a();
            String strLc = ((w6) ((f5) n0.c(f5.class))).lc(26, 2, 313);
            m2.j("LiveSquareGuidePanel", "#gotoMoreLiveImpl contextId:" + strLc, null);
            bc.n nVar = (bc.n) n0.c(bc.n.class);
            Intent intent = new Intent();
            uj2 uj2Var = this.f422201p;
            if (uj2Var != null && (byteString = uj2Var.getByteString(3)) != null) {
                intent.putExtra("nearby_live_target_last_buffer_params_key", byteString.f181696a);
            }
            ((mz.m) ((r) n0.c(r.class))).da(strLc);
            intent.putExtra("key_context_id", strLc);
            dc5.j[] jVarArr = dc5.j.f210113d;
            intent.putExtra("nearby_live_enter_source_params_key", 2);
            intent.putExtra("nearby_live_forbid_enter_preload_params_key", true);
            intent.putExtra("nearby_live_disable_clean_red_params_key", true);
            intent.putExtra("nearby_live_preload_cache_business_params_key", "closeGuidePreload");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ref_commenscene", 313);
            jSONObject.put("liveid", v.t(((x0) ((kt) aVar).b().a(x0.class)).f444317q.getLong(0)));
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            intent.putExtra("NEARBY_LIVE_REPORT_REF_JSON_KEY", wk5.i0.r(string, ",", ";", false));
            ((s) nVar).aa(this.f111732d, intent);
            A();
        } else {
            o1 o1Var2 = this.f422200o;
            if (o1Var2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            int id7 = o1Var2.f379916f.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                eVar.a(3);
                a();
                ((kt) aVar).a();
            } else {
                o1 o1Var3 = this.f422200o;
                if (o1Var3 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                int id8 = o1Var3.f379913c.getId();
                if (numValueOf != null && numValueOf.intValue() == id8) {
                    eVar.a(4);
                    a();
                    r4.G().putInt("live_close_square_guide_forbid_tips", 1);
                    v.T(200L, new j(this));
                    ((kt) aVar).a();
                    A();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/model/guide/panel/LiveSquareGuidePanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        androidx.lifecycle.o lifecycle;
        super.r();
        m2.j("LiveSquareGuidePanel", "onDismiss", null);
        A();
        Context context = this.f111732d;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity == null || (lifecycle = mMActivity.getLifecycle()) == null) {
            return;
        }
        lifecycle.c(this.f422199n);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() throws JSONException {
        androidx.lifecycle.o lifecycle;
        Context context = this.f111732d;
        f0 f0Var = null;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null && (lifecycle = mMActivity.getLifecycle()) != null) {
            lifecycle.a(this.f422199n);
        }
        super.u();
        p22 p22Var = this.f422204s;
        if (p22Var != null) {
            B(p22Var);
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            q2 q2Var = this.f422198m;
            if (!(q2Var != null && ((kotlinx.coroutines.a) q2Var).a())) {
                y(false);
            }
        }
        f422195t.a(1);
    }

    public final i0 w() {
        return (i0) ((oh5.n) this.f422203r).getValue();
    }

    public final boolean x() {
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.f422202q) / 1000;
        StringBuilder sb6 = new StringBuilder("isCacheValid cacheTime: ");
        sb6.append(jCurrentTimeMillis);
        sb6.append(" preload_interval_sec: ");
        uj2 uj2Var = this.f422201p;
        sb6.append(uj2Var != null ? Integer.valueOf(uj2Var.getInteger(2)) : null);
        m2.j("LiveSquareGuidePanel", sb6.toString(), null);
        uj2 uj2Var2 = this.f422201p;
        if (uj2Var2 != null) {
            return jCurrentTimeMillis <= ((long) (uj2Var2 != null ? uj2Var2.getInteger(2) : 0));
        }
        return false;
    }

    public void y(boolean z16) {
        StringBuilder sb6 = new StringBuilder("loadSquareData container: ");
        sb6.append(this.f422204s);
        sb6.append(" isShowing: ");
        sb6.append(o());
        sb6.append(" active: ");
        q2 q2Var = this.f422198m;
        sb6.append(q2Var != null ? Boolean.valueOf(q2Var.a()) : null);
        m2.j("LiveSquareGuidePanel", sb6.toString(), null);
        if (x()) {
            return;
        }
        q2 q2Var2 = this.f422198m;
        boolean z17 = false;
        if (q2Var2 != null && q2Var2.a()) {
            z17 = true;
        }
        if (z17) {
            return;
        }
        if (o()) {
            v.V(new f(this));
        }
        kc kcVar = ((kt) this.f422196h).f431135a.f208501e;
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = kcVar instanceof FinderLiveVisitorPluginLayout ? (FinderLiveVisitorPluginLayout) kcVar : null;
        n82.b viewScope = finderLiveVisitorPluginLayout != null ? finderLiveVisitorPluginLayout.getViewScope() : null;
        this.f422198m = viewScope != null ? kotlinx.coroutines.l.d(viewScope, p1.f293216c, null, new i(this, z16, null), 2, null) : null;
    }

    public final void z() {
        if (o()) {
            o1 o1Var = this.f422200o;
            if (o1Var == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            o1Var.f379912b.post(new k(this));
        }
    }
}
