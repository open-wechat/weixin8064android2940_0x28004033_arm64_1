package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class n6 extends i {
    public String A;
    public long B;
    public boolean C;
    public boolean D;

    /* renamed from: p, reason: collision with root package name */
    public final String f107518p;

    /* renamed from: q, reason: collision with root package name */
    public final ImageView f107519q;

    /* renamed from: r, reason: collision with root package name */
    public final TextView f107520r;

    /* renamed from: s, reason: collision with root package name */
    public final MMPAGView f107521s;

    /* renamed from: t, reason: collision with root package name */
    public final View f107522t;

    /* renamed from: u, reason: collision with root package name */
    public final View f107523u;

    /* renamed from: v, reason: collision with root package name */
    public final View f107524v;

    /* renamed from: w, reason: collision with root package name */
    public final View f107525w;

    /* renamed from: x, reason: collision with root package name */
    public final View f107526x;

    /* renamed from: y, reason: collision with root package name */
    public final View f107527y;

    /* renamed from: z, reason: collision with root package name */
    public final String f107528z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107518p = "FinderLiveAnchorLikePlugin";
        View viewFindViewById = root.findViewById(R.id.ejv);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f107519q = (ImageView) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.ejx);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f107520r = (TextView) viewFindViewById2;
        this.f107521s = (MMPAGView) root.findViewById(R.id.f6h);
        this.f107522t = root.findViewById(R.id.eja);
        this.f107523u = root.findViewById(R.id.ejc);
        this.f107524v = root.findViewById(R.id.ejb);
        this.f107525w = root.findViewById(R.id.en8);
        this.f107526x = root.findViewById(R.id.en7);
        this.f107527y = root.findViewById(R.id.f41116en5);
        this.f107528z = "finder_live_clap_anim.pag";
        this.A = ((zd2.v0) P0(zd2.v0.class)).f444223t3.f443949c;
        v1();
    }

    public static final void s1(n6 n6Var, zd2.i0 i0Var) {
        n6Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(n6Var.f107518p, "updateCheerInfos " + i0Var, null);
        if (i0Var != null) {
            ((zd2.v0) n6Var.P0(zd2.v0.class)).P6(i0Var.f443833a, i0Var.f443834b, i0Var.f443835c);
            av avVar = (av) n6Var.W0(av.class);
            if (avVar != null) {
                avVar.C1(((zd2.v0) n6Var.P0(zd2.v0.class)).f444223t3.f443948b);
            }
            n6Var.t1(((zd2.v0) n6Var.P0(zd2.v0.class)).f444223t3.f443949c);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        if (md2.k4.f304092a.A1() || ((zd2.v0) P0(zd2.v0.class)).Q) {
            super.K0(i16);
        } else {
            super.K0(8);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws JSONException {
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 7) {
            ((zd2.l0) P0(zd2.l0.class)).f443901p.observe(this, new i6(this));
            return;
        }
        if (iOrdinal == 123) {
            if (((zd2.v0) P0(zd2.v0.class)).C && !ah0.v.y(((zd2.v0) P0(zd2.v0.class)).f444195p, 512)) {
            }
            if (((zd2.v0) P0(zd2.v0.class)).C && !ah0.v.y(((zd2.v0) P0(zd2.v0.class)).f444195p, 512) && ((zd2.v0) P0(zd2.v0.class)).W4()) {
                K0(0);
                return;
            } else {
                K0(8);
                return;
            }
        }
        if (iOrdinal != 152) {
            if (iOrdinal != 198) {
                return;
            }
            if ((bundle == null || bundle.getBoolean("PARAM_FINDER_LIVE_LIKE_ENABLE", true)) ? false : true) {
                K0(8);
                return;
            } else {
                K0(0);
                return;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.B;
        String str = this.f107518p;
        if (jCurrentTimeMillis <= 10000) {
            if (md2.j4.f304079a.E()) {
                tw4.u7.makeText(this.f3734d.getContext(), "applaud time interval limit, return", 0).show();
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "applaud time interval limit, return", null);
            return;
        }
        if (this.C || this.D) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "in applaud mode ,return", null);
            return;
        }
        if (((Boolean) ((q32.a) ((oh5.n) x52.nl.F3).getValue()).p()).booleanValue() || !rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_HAS_SHOWN_APPLAUD_TIPS_BOOLEAN_SYNC, false)) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_HAS_SHOWN_APPLAUD_TIPS_BOOLEAN_SYNC, Boolean.TRUE);
            View view = this.f107525w;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLikePlugin", "showApplaudTip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLikePlugin", "showApplaudTip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            f6 f6Var = new f6(this);
            View view2 = this.f107527y;
            view2.setOnClickListener(f6Var);
            view2.post(new g6(this));
            this.f107526x.setOnClickListener(new h6(this));
        }
        yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
        h0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sub_action", 1);
        pp2.qa.L6(h0Var, yc2.i4.S, jSONObject.toString(), null, 4, null);
        this.D = true;
        View view3 = this.f107522t;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLikePlugin", "likeIconChangeToApplaud", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLikePlugin", "likeIconChangeToApplaud", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f107519q.setVisibility(4);
        View view4 = this.f107523u;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLikePlugin", "likeIconChangeToApplaud", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLikePlugin", "likeIconChangeToApplaud", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f107520r.setVisibility(8);
        View view5 = this.f107522t;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view5, "scaleX", 1.0f, 1.5f, 1.0f);
        kotlin.jvm.internal.o.f(objectAnimatorOfFloat, "ofFloat(...)");
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view5, "scaleY", 1.0f, 1.5f, 1.0f);
        kotlin.jvm.internal.o.f(objectAnimatorOfFloat2, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat2.setDuration(300L);
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat2.start();
        this.f107523u.setOnClickListener(new e6(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.A = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void t1(String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f107518p, "checkCheerIcon, new:" + str + " old:" + this.A, null);
        if (((zd2.v0) P0(zd2.v0.class)).f444223t3.f443950d == 0) {
            this.A = null;
            v1();
        } else {
            if (com.tencent.mm.sdk.platformtools.x8.D0(this.A, str)) {
                return;
            }
            this.A = str;
            v1();
        }
    }

    public final void u1() {
        if (md2.k4.f304092a.A1() || ((zd2.v0) P0(zd2.v0.class)).Q) {
            K0(0);
        } else {
            K0(8);
        }
    }

    public final void v1() {
        String str = "updateCheerIcon:" + this.A;
        String str2 = this.f107518p;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        if (this.C || this.D) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "applaud mode ,return", null);
            return;
        }
        String str3 = this.A;
        if (str3 == null || str3.length() == 0) {
            ah0.v.V(new l6(this));
            return;
        }
        gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(this.A, com.tencent.mm.plugin.finder.storage.f40.f119622f));
        k6 k6Var = new k6(this);
        cVarA.getClass();
        cVarA.f247285d = k6Var;
        cVarA.f();
    }
}
