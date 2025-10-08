package rc2;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import org.json.JSONObject;
import pp2.f5;
import wq4.jo1;
import yc2.q3;
import zk2.r6;

/* loaded from: classes3.dex */
public final class e1 extends r6 implements e72.o, e72.k {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f344176d;

    /* renamed from: e, reason: collision with root package name */
    public final aj0.c f344177e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f344178f;

    /* renamed from: g, reason: collision with root package name */
    public final String f344179g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f344180h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f344181i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f344182m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f344183n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f344184o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f344185p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f344186q;

    /* renamed from: r, reason: collision with root package name */
    public int f344187r;

    /* renamed from: s, reason: collision with root package name */
    public final String f344188s;

    /* renamed from: t, reason: collision with root package name */
    public final long f344189t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f344190u;

    /* renamed from: v, reason: collision with root package name */
    public jo1 f344191v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f344192w;

    public e1(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f344176d = root;
        this.f344177e = statusMonitor;
        this.f344178f = basePlugin;
        this.f344179g = "Micro.FinderLiveOuterGiftWidget";
        this.f344180h = oh5.h.a(new r0(this));
        this.f344181i = oh5.h.a(new p0(this));
        this.f344182m = oh5.h.a(new j0(this));
        this.f344183n = oh5.h.a(new d1(this));
        this.f344184o = oh5.h.a(new q0(this));
        this.f344188s = "finder_live_outer_gift_wave_anim.pag";
        this.f344189t = 100L;
    }

    public static final void k(e1 e1Var, jo1 jo1Var, boolean z16) {
        Object objG;
        ViewGroup viewGroupH1;
        e1Var.f344191v = jo1Var;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = e1Var.f344178f;
        ld0 ld0Var = (ld0) iVar.W0(ld0.class);
        ViewGroup viewGroup = e1Var.f344176d;
        e1Var.f344187r = ld0Var != null ? ld0Var.G1(viewGroup) : 0;
        boolean z17 = ((zd2.v0) iVar.P0(zd2.v0.class)).Q;
        ld0 ld0Var2 = (ld0) iVar.W0(ld0.class);
        boolean zIsShown = (ld0Var2 == null || (viewGroupH1 = ld0Var2.H1()) == null) ? false : viewGroupH1.isShown();
        StringBuilder sb6 = new StringBuilder("gift:");
        if (jo1Var == null || (objG = ah0.b0.g(jo1Var)) == null) {
            objG = "null";
        }
        sb6.append(objG);
        sb6.append(", visibleSize:");
        sb6.append(e1Var.f344187r);
        sb6.append(", isAssistant:");
        sb6.append(z17);
        sb6.append(", isGiftEntranceVisible:");
        sb6.append(zIsShown);
        String string = sb6.toString();
        String str = e1Var.f344179g;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        if (!zIsShown || jo1Var == null || z17) {
            e1Var.f344190u = false;
            e1Var.o(false);
            return;
        }
        if (viewGroup.getVisibility() == 0) {
            Object tag = viewGroup.getTag();
            if (kotlin.jvm.internal.o.b(tag instanceof String ? (String) tag : null, jo1Var.getString(0))) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "outerGift: " + jo1Var.getString(0) + " already show, return", null);
                return;
            }
        }
        gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(jo1Var.getString(2), f40.f119622f));
        ImageView imageView = (ImageView) ((oh5.n) e1Var.f344180h).getValue();
        kotlin.jvm.internal.o.f(imageView, "<get-imgView>(...)");
        ((gj0.b) cVarA).c(imageView);
        viewGroup.setOnTouchListener(new b1(e1Var, jo1Var, z16));
        e1Var.f344190u = true;
        viewGroup.setTag(jo1Var.getString(0));
        View view = (View) ((oh5.n) e1Var.f344184o).getValue();
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveOuterGiftWidget", "onUpdateOuterGift", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGift;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveOuterGiftWidget", "onUpdateOuterGift", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGift;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public static final void l(e1 e1Var, jo1 jo1Var, int i16, boolean z16) {
        boolean z17;
        String str = "[openSendAgainView] notify2OpenSendAgainViewAlready:" + e1Var.f344186q;
        String str2 = e1Var.f344179g;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        y2 y2Var = y2.USERINFO_FINDER_LIVE_GIFT_OUTER_GUIDE_SHOWN_BOOLEAN_SYNC;
        boolean zO = r2VarD.o(y2Var, false);
        com.tencent.mm.sdk.platformtools.m2.j(str2, "[checkAndShowGuide] hasShownGuide:" + zO, null);
        if (zO || z16) {
            z17 = false;
        } else {
            ViewGroup viewGroup = e1Var.f344176d;
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(viewGroup.getContext(), 1, false);
            View viewInflate = View.inflate(viewGroup.getContext(), R.layout.f45029df2, null);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
            RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewInflate;
            roundedCornerFrameLayout.b(lk.a(viewGroup.getContext(), 12), lk.a(viewGroup.getContext(), 12), 0.0f, 0.0f);
            TextView textView = (TextView) roundedCornerFrameLayout.findViewById(R.id.f41018eb4);
            TextView textView2 = (TextView) roundedCornerFrameLayout.findViewById(R.id.f2w);
            TextView textView3 = (TextView) roundedCornerFrameLayout.findViewById(R.id.q56);
            TextView textView4 = (TextView) roundedCornerFrameLayout.findViewById(R.id.b5i);
            View viewFindViewById = roundedCornerFrameLayout.findViewById(R.id.khs);
            kotlin.jvm.internal.o.d(textView);
            sj.a(textView);
            kotlin.jvm.internal.o.d(textView4);
            sj.a(textView4);
            kotlin.jvm.internal.o.d(textView2);
            sj.a(textView2);
            kotlin.jvm.internal.o.d(textView3);
            sj.a(textView3);
            textView2.setText(String.valueOf((int) jo1Var.getFloat(9)));
            textView4.setOnClickListener(new k0(i1Var, e1Var, jo1Var));
            viewFindViewById.setOnClickListener(new l0(e1Var, jo1Var, z16, i1Var));
            i1Var.f198461i = new m0(i1Var, roundedCornerFrameLayout);
            i1Var.e(true);
            String string = jo1Var.getString(0);
            if (string == null) {
                string = "";
            }
            e1Var.p(23, string, -1);
            i1Var.u();
            rg0.j1.u().d().x(y2Var, Boolean.TRUE);
            z17 = true;
        }
        if (z17 || e1Var.f344186q) {
            return;
        }
        e1Var.f344186q = true;
        aj0.b bVar = aj0.b.U1;
        aj0.c cVar = e1Var.f344177e;
        aj0.c.e(cVar, bVar, null, 2, null);
        Bundle bundle = new Bundle();
        bundle.putString("PARAM_FINDER_LIVE_GIFT_ID", jo1Var.getString(0));
        bundle.putBoolean("PARAM_FINDER_LIVE_SHOW_SEND_BTN", false);
        bundle.putBoolean("PARAM_FINDER_LIVE_GIFT_SEND_BY_OUTER", true);
        bundle.putInt("PARAM_FINDER_LIVE_GIFT_BATCH_SUM", i16);
        bundle.putBoolean("PARAM_FINDER_LIVE_IS_FREE_GIFT", z16);
        cVar.statusChange(aj0.b.T1, bundle);
    }

    public static final void m(e1 e1Var) {
        e1Var.n().animate().alpha(1.0f).setDuration(500L).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(new c1(e1Var)).start();
    }

    @Override // e72.o
    public void c() {
        String string;
        ViewGroup viewGroup = this.f344176d;
        if (viewGroup.getVisibility() != 0 && ((zd2.v0) this.f344178f.P0(zd2.v0.class)).f444163i3 <= 0) {
            ld2.u.j(this.f344178f, null, null, new o0(this, null), 3, null);
        }
        viewGroup.setVisibility(0);
        jo1 jo1Var = this.f344191v;
        if (jo1Var == null || (string = jo1Var.getString(0)) == null) {
            string = "";
        }
        p(21, string, -1);
    }

    @Override // e72.o
    public void e() {
        this.f344176d.setVisibility(8);
        o(false);
    }

    @Override // e72.o
    public boolean g() {
        return this.f344190u;
    }

    @Override // zk2.r6
    public View i() {
        return (View) ((oh5.n) this.f344182m).getValue();
    }

    @Override // zk2.r6
    public ImageView j() {
        ImageView imageView = (ImageView) ((oh5.n) this.f344180h).getValue();
        kotlin.jvm.internal.o.f(imageView, "<get-imgView>(...)");
        return imageView;
    }

    public final MMPAGView n() {
        return (MMPAGView) ((oh5.n) this.f344183n).getValue();
    }

    public final void o(boolean z16) {
        if (!z16) {
            n().setVisibility(8);
            n().n();
        } else {
            if (this.f344192w) {
                return;
            }
            n().animate().alpha(0.0f).setDuration(1000L).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(new z0(this)).start();
            this.f344192w = true;
        }
    }

    public final void p(int i16, String str, int i17) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("giftid", str);
        if (i17 > 0) {
            jSONObject.put("num", i17);
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        com.tencent.mm.sdk.platformtools.m2.j(this.f344179g, "[report] json: " + jSONObject, null);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, q3.f434402z, strR, 0L, null, null, null, null, null, 252, null);
    }

    @Override // e72.o
    public int type() {
        return 22;
    }
}
