package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.DiffMutableLiveData;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.view.MMPAGView;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import wq4.sg1;

/* loaded from: classes3.dex */
public final class ld0 extends d {
    public final com.tencent.mm.plugin.finder.live.widget.co A;
    public final com.tencent.mm.plugin.finder.live.widget.b30 B;
    public final com.tencent.mm.plugin.finder.live.widget.oz C;
    public final com.tencent.mm.plugin.finder.live.widget.h40 D;
    public final rc2.y1 E;
    public final rc2.e1 F;
    public final rc2.j2 G;
    public final rc2.m2 H;
    public final com.tencent.mm.plugin.finder.live.widget.c5 I;

    /* renamed from: J */
    public final zo2.b f107307J;
    public final List K;
    public boolean L;
    public final HashMap M;

    /* renamed from: u */
    public final aj0.c f107308u;

    /* renamed from: v */
    public final String f107309v;

    /* renamed from: w */
    public String f107310w;

    /* renamed from: x */
    public zk2.s6 f107311x;

    /* renamed from: y */
    public final com.tencent.mm.plugin.finder.live.widget.g40 f107312y;

    /* renamed from: z */
    public final com.tencent.mm.plugin.finder.live.widget.v30 f107313z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld0(ViewGroup root, aj0.c statusMonitor, ViewGroup rootParent) {
        super(root, statusMonitor);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(rootParent, "rootParent");
        this.f107308u = statusMonitor;
        this.f107309v = "Finder.FinderLiveVisitorBottomOptionPlugin";
        this.f107310w = ((zd2.v0) P0(zd2.v0.class)).f444223t3.f443949c;
        View viewFindViewById = root.findViewById(R.id.muu);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f107311x = new zk2.j6((ViewGroup) viewFindViewById, statusMonitor, this);
        View viewFindViewById2 = root.findViewById(R.id.i2v);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.g40 g40Var = new com.tencent.mm.plugin.finder.live.widget.g40((ViewGroup) viewFindViewById2, statusMonitor, this);
        this.f107312y = g40Var;
        View viewFindViewById3 = rootParent.findViewById(R.id.fpi);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.v30 v30Var = new com.tencent.mm.plugin.finder.live.widget.v30((ViewGroup) viewFindViewById3, statusMonitor, this);
        this.f107313z = v30Var;
        View viewFindViewById4 = root.findViewById(R.id.jv3);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.co coVar = new com.tencent.mm.plugin.finder.live.widget.co((ViewGroup) viewFindViewById4, statusMonitor, this);
        this.A = coVar;
        View viewFindViewById5 = root.findViewById(R.id.gri);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.b30 b30Var = new com.tencent.mm.plugin.finder.live.widget.b30((ViewGroup) viewFindViewById5, statusMonitor, this);
        this.B = b30Var;
        View viewFindViewById6 = root.findViewById(R.id.t2w);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.w30 w30Var = new com.tencent.mm.plugin.finder.live.widget.w30((ViewGroup) viewFindViewById6, statusMonitor, this);
        View viewFindViewById7 = root.findViewById(R.id.eyy);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.oz ozVar = new com.tencent.mm.plugin.finder.live.widget.oz((ViewGroup) viewFindViewById7, statusMonitor, this);
        this.C = ozVar;
        View viewFindViewById8 = root.findViewById(R.id.p_k);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.h40 h40Var = new com.tencent.mm.plugin.finder.live.widget.h40((ViewGroup) viewFindViewById8, statusMonitor, this);
        this.D = h40Var;
        View viewFindViewById9 = root.findViewById(R.id.lc8);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        rc2.y1 y1Var = new rc2.y1((ViewGroup) viewFindViewById9, statusMonitor, this);
        this.E = y1Var;
        View viewFindViewById10 = root.findViewById(R.id.q8x);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        rc2.e1 e1Var = new rc2.e1((ViewGroup) viewFindViewById10, statusMonitor, this);
        this.F = e1Var;
        View viewFindViewById11 = root.findViewById(R.id.s5m);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        rc2.j2 j2Var = new rc2.j2((ViewGroup) viewFindViewById11, statusMonitor, this);
        this.G = j2Var;
        View viewFindViewById12 = root.findViewById(R.id.rpt);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        rc2.m2 m2Var = new rc2.m2((ViewGroup) viewFindViewById12, statusMonitor, this);
        this.H = m2Var;
        View viewFindViewById13 = root.findViewById(R.id.j0u);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.c5 c5Var = new com.tencent.mm.plugin.finder.live.widget.c5((ViewGroup) viewFindViewById13, statusMonitor, this);
        this.I = c5Var;
        View viewFindViewById14 = root.findViewById(R.id.p96);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        zo2.b bVar = new zo2.b((ViewGroup) viewFindViewById14, statusMonitor, this);
        this.f107307J = bVar;
        View viewFindViewById15 = root.findViewById(R.id.l63);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.K = ph5.c0.i(this.f107311x, g40Var, v30Var, coVar, b30Var, w30Var, ozVar, h40Var, y1Var, e1Var, j2Var, c5Var, bVar, new rc2.i0((ViewGroup) viewFindViewById15, statusMonitor, this));
        vc0 vc0Var = vc0.f108668a;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.d1.u(root, vc0Var);
        v30Var.w1(this.f107310w, new wc0(this));
        K1(((zd2.l0) P0(zd2.l0.class)).f443902q);
        Context context = this.f106919f.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && activity.getIntent().getIntExtra("KEY_PARAMS_DO_ACTION", 0) == 13) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorBottomOptionPlugin", "checkLinkMicIntent: need show link mic after join live", null);
            this.L = true;
            activity.getIntent().removeExtra("KEY_PARAMS_DO_ACTION");
        }
        md2.k4.m3(md2.k4.f304092a, root, "Finder.FinderLiveVisitorBottomOptionPlugin", false, false, 12, null);
        Object obj = this.f107311x;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.shopping.view.IFinderLiveChangeableButtonEntranceWidget");
        this.M = ph5.c1.h(new oh5.l(16, (zk2.r6) obj), new oh5.l(10, g40Var), new oh5.l(12, coVar), new oh5.l(11, ozVar), new oh5.l(17, h40Var), new oh5.l(2, bVar), new oh5.l(15, b30Var), new oh5.l(19, y1Var), new oh5.l(20, j2Var), new oh5.l(23, m2Var));
    }

    public final void A1(boolean z16) {
        String str = ((zd2.v0) P0(zd2.v0.class)).f444223t3.f443949c;
        com.tencent.mm.sdk.platformtools.m2.j(this.f107309v, "checkCheerIcon, new:" + str + " old:" + this.f107310w, null);
        int i16 = ((zd2.v0) P0(zd2.v0.class)).f444223t3.f443950d;
        com.tencent.mm.plugin.finder.live.widget.v30 v30Var = this.f107313z;
        if (i16 == 0) {
            v30Var.w1("", null);
            this.f107310w = null;
        } else if (!com.tencent.mm.sdk.platformtools.x8.D0(this.f107310w, str) || z16) {
            this.f107310w = str;
            v30Var.w1(str, new cd0(this));
        }
    }

    public final void B1() {
        ah0.v.V(new dd0(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C1(boolean r9) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.ld0.C1(boolean):void");
    }

    @Override // aj0.a
    public void D0(LinkedHashMap micUserMap) {
        kotlin.jvm.internal.o.g(micUserMap, "micUserMap");
        B1();
    }

    public final void D1(int i16, int i17, s92.a aVar) throws Resources.NotFoundException {
        this.f107312y.l(i16, i17, aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.ViewGroup E1() {
        /*
            r3 = this;
            java.lang.Class<e72.d0> r0 = e72.d0.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r0 = r3.T0(r0)
            e72.d0 r0 = (e72.d0) r0
            com.tencent.mm.plugin.finder.live.widget.oz r1 = r3.C
            if (r0 == 0) goto L1b
            java.lang.String r2 = "view"
            kotlin.jvm.internal.o.g(r1, r2)
            java.util.LinkedList r0 = r0.f219525q
            boolean r0 = r0.contains(r1)
            r2 = 1
            if (r0 != r2) goto L1b
            goto L1c
        L1b:
            r2 = 0
        L1c:
            if (r2 == 0) goto L23
            rc2.m2 r0 = r3.H
            android.view.ViewGroup r0 = r0.f344257d
            goto L25
        L23:
            android.view.ViewGroup r0 = r1.f112767d
        L25:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.ld0.E1():android.view.ViewGroup");
    }

    @Override // aj0.a
    public void F0(int i16, int i17, String[] permissions, int[] grantResults) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        if (i17 != hashCode()) {
            return;
        }
        com.tencent.mm.plugin.finder.live.widget.g40 g40Var = this.f107312y;
        g40Var.getClass();
        String str = g40Var.f111866g;
        if (i16 == 16) {
            if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "onRequestPermissionsResult camera granted", null);
                com.tencent.mm.plugin.finder.live.widget.g40.m(g40Var, g40Var.f111874r, 0, g40Var.f111875s, 2, null);
                return;
            }
            return;
        }
        if (i16 != 80) {
            return;
        }
        if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "onRequestPermissionsResult microphone granted", null);
            com.tencent.mm.plugin.finder.live.widget.g40.m(g40Var, g40Var.f111874r, 0, g40Var.f111875s, 2, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "FinderLive request permission " + i16 + " failed", null);
        ViewGroup viewGroup = g40Var.f111863d;
        tw4.e1.B(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.hhn), viewGroup.getContext().getResources().getString(R.string.hht), viewGroup.getContext().getResources().getString(R.string.g6z), viewGroup.getContext().getResources().getString(R.string.sg), false, new com.tencent.mm.plugin.finder.live.widget.e40(g40Var), com.tencent.mm.plugin.finder.live.widget.f40.f111773d);
    }

    public final int[] F1() {
        e72.d0 d0Var = (e72.d0) T0(e72.d0.class);
        return ah0.v.s(d0Var != null ? d0Var.R3(16) : false ? this.H.f344257d : this.f107311x.h());
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    public final int G1(View withoutView) {
        kotlin.jvm.internal.o.g(withoutView, "withoutView");
        ViewGroup viewGroup = this.f3734d;
        int childCount = viewGroup.getChildCount();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = viewGroup.getChildAt(i17);
            if (!kotlin.jvm.internal.o.b(withoutView, childAt) && childAt.getVisibility() == 0) {
                i16++;
            }
        }
        return i16 + (this.f107313z.u0() == 0 ? 1 : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.ViewGroup H1() {
        /*
            r3 = this;
            java.lang.Class<e72.d0> r0 = e72.d0.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r0 = r3.T0(r0)
            e72.d0 r0 = (e72.d0) r0
            com.tencent.mm.plugin.finder.live.widget.b30 r1 = r3.B
            if (r0 == 0) goto L1b
            java.lang.String r2 = "view"
            kotlin.jvm.internal.o.g(r1, r2)
            java.util.LinkedList r0 = r0.f219525q
            boolean r0 = r0.contains(r1)
            r2 = 1
            if (r0 != r2) goto L1b
            goto L1c
        L1b:
            r2 = 0
        L1c:
            if (r2 == 0) goto L23
            rc2.m2 r0 = r3.H
            android.view.ViewGroup r0 = r0.f344257d
            goto L25
        L23:
            android.view.ViewGroup r0 = r1.f111307n
        L25:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.ld0.H1():android.view.ViewGroup");
    }

    @Override // aj0.a
    public void I0() {
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.ViewGroup I1() {
        /*
            r3 = this;
            java.lang.Class<e72.d0> r0 = e72.d0.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r0 = r3.T0(r0)
            e72.d0 r0 = (e72.d0) r0
            com.tencent.mm.plugin.finder.live.widget.co r1 = r3.A
            if (r0 == 0) goto L1b
            java.lang.String r2 = "view"
            kotlin.jvm.internal.o.g(r1, r2)
            java.util.LinkedList r0 = r0.f219525q
            boolean r0 = r0.contains(r1)
            r2 = 1
            if (r0 != r2) goto L1b
            goto L1c
        L1b:
            r2 = 0
        L1c:
            if (r2 == 0) goto L23
            rc2.m2 r0 = r3.H
            android.view.ViewGroup r0 = r0.f344257d
            goto L25
        L23:
            android.view.ViewGroup r0 = r1.f111464d
        L25:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.ld0.I1():android.view.ViewGroup");
    }

    public final void J1() {
        StringBuilder sb6 = new StringBuilder("animate close def ");
        sg1 sg1Var = ((zd2.v0) P0(zd2.v0.class)).f444130c4;
        sb6.append(sg1Var != null ? Integer.valueOf(sg1Var.getInteger(3)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("LiveButtonChangeController", sb6.toString(), null);
        sg1 sg1Var2 = ((zd2.v0) P0(zd2.v0.class)).f444130c4;
        if ((sg1Var2 != null ? sg1Var2.getInteger(3) : 0) > 0) {
            return;
        }
        ld2.u.n(this, null, null, new kd0(this, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
        zk2.s6 s6Var = this.f107311x;
        zk2.t6 t6Var = s6Var instanceof zk2.t6 ? (zk2.t6) s6Var : null;
        if (t6Var != null) {
            int visibility = this.f3734d.getVisibility();
            MMPAGView mMPAGView = ((zk2.j6) t6Var).f445594p;
            if (mMPAGView == null) {
                return;
            }
            mMPAGView.setVisibility(visibility);
        }
    }

    public final void K1(zd2.i0 i0Var) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f107309v, "updateCheerInfos " + i0Var, null);
        if (i0Var != null) {
            ((zd2.v0) P0(zd2.v0.class)).P6(i0Var.f443833a, i0Var.f443834b, i0Var.f443835c);
            av avVar = (av) W0(av.class);
            if (avVar != null) {
                avVar.C1(((zd2.v0) P0(zd2.v0.class)).f444223t3.f443948b);
            }
            A1(false);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 7) {
            m1();
            return;
        }
        ViewGroup viewGroup = null;
        if (iOrdinal == 123) {
            boolean z16 = !((zd2.v0) P0(zd2.v0.class)).c5();
            com.tencent.mm.plugin.finder.live.widget.g40 g40Var = this.f107312y;
            g40Var.f111876t = z16;
            this.B.a(!((zd2.v0) P0(zd2.v0.class)).c5());
            this.A.f111469i = ((zd2.g0) P0(zd2.g0.class)).I3();
            rc2.e1 e1Var = this.F;
            if (e1Var.f344176d.getVisibility() == 0) {
                ah0.v.v(new rc2.y0(e1Var));
            }
            if ((g40Var.f111863d.getVisibility() == 0) && this.L) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f107309v, "statusChange: FINDER_LIVE_UPDATE_LIVE_MSG, request link mic", null);
                com.tencent.mm.plugin.finder.live.widget.g40.m(this.f107312y, 0, 0, null, 7, null);
                this.L = false;
                return;
            }
            return;
        }
        if (iOrdinal != 130) {
            if (iOrdinal == 237) {
                C1(true);
                return;
            }
            com.tencent.mm.plugin.finder.live.widget.v30 v30Var = this.f107313z;
            if (iOrdinal == 150) {
                ViewGroup viewGroup2 = v30Var.f3734d;
                viewGroup2.startAnimation(AnimationUtils.loadAnimation(viewGroup2.getContext(), R.anim.v));
                return;
            } else {
                if (iOrdinal != 151) {
                    return;
                }
                v30Var.getClass();
                ah0.v.V(new com.tencent.mm.plugin.finder.live.widget.f30(v30Var, true));
                return;
            }
        }
        boolean z17 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR") : false;
        y62.fc fcVar = (y62.fc) T0(y62.fc.class);
        if (fcVar != null) {
            boolean z18 = !z17;
            a62.d dVar = fcVar.f430630m;
            if (dVar != null) {
                com.tencent.mm.sdk.platformtools.m2.j("BottomTipManager", "updateTipContainerVisible visible=" + z18, null);
                ViewGroup viewGroup3 = dVar.f1400a;
                if (viewGroup3 != null) {
                    Boolean boolValueOf = Boolean.valueOf(z18);
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewGroup3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/bottomtip/BottomTipManager", "updateTipContainerVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewGroup3.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewGroup3, "com/tencent/mm/plugin/finder/live/bottomtip/BottomTipManager", "updateTipContainerVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    if (boolValueOf != null && boolValueOf.booleanValue()) {
                        viewGroup = viewGroup3;
                    }
                    if (viewGroup == null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(viewGroup3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/bottomtip/BottomTipManager", "updateTipContainerVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewGroup3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(viewGroup3, "com/tencent/mm/plugin/finder/live/bottomtip/BottomTipManager", "updateTipContainerVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
                a62.f fVar = dVar.f1402c;
                if (fVar != null) {
                    fVar.a();
                }
            }
        }
    }

    @Override // aj0.a
    public void N0() {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.f107310w = null;
        zk2.s6 s6Var = this.f107311x;
        if (s6Var instanceof zk2.j6) {
            kotlin.jvm.internal.o.e(s6Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.shopping.view.FinderLiveVisitorShoppingEntranceWidget");
            zk2.j6 j6Var = (zk2.j6) s6Var;
            zk2.d6 d6Var = zk2.j6.f445591t;
            d6Var.f445473d = null;
            d6Var.f445474e = null;
            d6Var.f445475f = null;
            j6Var.s().animate().cancel();
            MMPAGView mMPAGView = j6Var.f445594p;
            if (mMPAGView != null) {
                j6Var.t(mMPAGView);
            }
            j6Var.m().n();
            j6Var.x(8);
        } else if (s6Var instanceof zk2.d) {
            kotlin.jvm.internal.o.e(s6Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.shopping.view.FinderLiveAnchorShoppingEntranceWidget");
            ((zk2.d) s6Var).m().n();
        }
        this.A.f111466f = true;
        this.f107313z.O0();
        this.E.getClass();
        this.F.o(false);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.g0) P0(zd2.g0.class)).I3();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void l1(Bundle bundle, Object obj) {
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        String str = string != null ? string : "";
        com.tencent.mm.sdk.platformtools.m2.j(this.f107309v, "onPortraitAction action: ".concat(str), null);
        if (kotlin.jvm.internal.o.b(str, "PORTRAIT_ACTION_PROMOTE_CLICK")) {
            aj0.c.e(this.f107308u, aj0.b.B2, null, 2, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void m1() {
        e72.d0 d0Var;
        if (((zd2.v0) P0(zd2.v0.class)).Q) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f107309v, "init anchor shop entrance", null);
            e72.d0 d0Var2 = (e72.d0) T0(e72.d0.class);
            if (d0Var2 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("LiveVisitorBottomEntranceController", "unRegisterEntrance = 16", null);
                ah0.v.c0(d0Var2.f219523o, new e72.c0(16));
            }
            View viewFindViewById = this.f3734d.findViewById(R.id.muu);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            zk2.d dVar = new zk2.d((ViewGroup) viewFindViewById, this.f107308u, this);
            this.f107311x = dVar;
            zk2.d dVar2 = dVar instanceof e72.o ? dVar : null;
            if (dVar2 != null && (d0Var = (e72.d0) T0(e72.d0.class)) != null) {
                d0Var.S3(dVar2);
            }
        }
        ((zd2.l0) P0(zd2.l0.class)).f443900o.observe(this, new hd0(this));
        ((zd2.w) P0(zd2.w.class)).f444284o.observe(this, new jd0(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.d
    public HashMap u1() {
        return this.M;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.d, com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        LiveMutableData liveMutableData;
        DiffMutableLiveData diffMutableLiveData;
        DiffMutableLiveData diffMutableLiveData2;
        super.y0();
        zk2.s6 s6Var = this.f107311x;
        zk2.j6 j6Var = s6Var instanceof zk2.j6 ? (zk2.j6) s6Var : null;
        if (j6Var != null) {
            j6Var.s().setVisibility(0);
            zk2.d6 d6Var = zk2.j6.f445591t;
            d6Var.f445473d = new SoftReference(j6Var);
            d6Var.f445474e = new SoftReference(j6Var.f445631f);
            ViewGroup viewGroup = j6Var.f445592n;
            d6Var.f445475f = new SoftReference(viewGroup);
            viewGroup.getViewTreeObserver().removeOnGlobalLayoutListener(d6Var);
            viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(d6Var);
        }
        com.tencent.mm.plugin.finder.live.widget.oz ozVar = this.C;
        i iVar = ozVar.f112769f;
        ((zd2.v0) iVar.P0(zd2.v0.class)).R5.observe(iVar, new com.tencent.mm.plugin.finder.live.widget.nz(ozVar));
        ((zd2.k2) P0(zd2.k2.class)).f443872o.observe(this, new fd0(this));
        rc2.y1 y1Var = this.E;
        i iVar2 = y1Var.f344335e;
        rc2.j1 j1Var = (rc2.j1) iVar2.T0(rc2.j1.class);
        if (j1Var != null && (diffMutableLiveData2 = j1Var.f344227q) != null) {
            diffMutableLiveData2.observe(iVar2, new rc2.o1(y1Var));
        }
        rc2.j1 j1Var2 = (rc2.j1) iVar2.T0(rc2.j1.class);
        if (j1Var2 != null && (diffMutableLiveData = j1Var2.f344227q) != null) {
            diffMutableLiveData.postValue(null);
        }
        rc2.j1 j1Var3 = (rc2.j1) iVar2.T0(rc2.j1.class);
        if (j1Var3 != null) {
            v40 v40Var = (v40) j1Var3.E3(v40.class);
            if (!(v40Var != null && v40Var.u0() == 0)) {
                j1Var3.f344227q.postValue(j1Var3.f344226p);
            }
        }
        StringBuilder sb6 = new StringBuilder("[mount] liveName = ");
        rc2.e1 e1Var = this.F;
        i iVar3 = e1Var.f344178f;
        sb6.append(((zd2.x0) iVar3.P0(zd2.x0.class)).f444317q.getLong(0));
        sb6.append(", isActive = ");
        sb6.append(kotlinx.coroutines.y0.h(iVar3.R0().getViewScope()));
        com.tencent.mm.sdk.platformtools.m2.j(e1Var.f344179g, sb6.toString(), null);
        ((h62.t) iVar3.P0(h62.t.class)).f259306n.observe(iVar3, new rc2.s0(e1Var));
        ((h62.t) iVar3.P0(h62.t.class)).f259310r.observe(iVar3, new rc2.t0(e1Var));
        LiveMutableData liveMutableData2 = ((h62.t) iVar3.P0(h62.t.class)).f259307o;
        liveMutableData2.f105769d = true;
        liveMutableData2.observe(iVar3, new rc2.u0(e1Var));
        LiveMutableData liveMutableData3 = ((zd2.v0) iVar3.P0(zd2.v0.class)).f444168j3;
        liveMutableData3.f105769d = true;
        liveMutableData3.observe(iVar3, new rc2.v0(e1Var));
        LiveMutableData liveMutableData4 = ((h62.t) iVar3.P0(h62.t.class)).f259309q;
        liveMutableData4.f105769d = true;
        liveMutableData4.observe(iVar3, new rc2.w0(e1Var));
        LiveMutableData liveMutableData5 = ((h62.t) iVar3.P0(h62.t.class)).f259308p;
        liveMutableData5.f105769d = true;
        liveMutableData5.observe(iVar3, new rc2.x0(e1Var));
        rc2.j2 j2Var = this.G;
        j2Var.getClass();
        j2Var.f344228d.setOnClickListener(new rc2.h2(j2Var));
        i iVar4 = j2Var.f344229e;
        ((zd2.v0) iVar4.P0(zd2.v0.class)).A1.observe(iVar4, new rc2.i2(j2Var));
        rc2.m2 m2Var = this.H;
        i iVar5 = m2Var.f344258e;
        e72.d0 d0Var = (e72.d0) iVar5.T0(e72.d0.class);
        if (d0Var == null || (liveMutableData = d0Var.f219528t) == null) {
            return;
        }
        liveMutableData.f105769d = true;
        liveMutableData.observe(iVar5, new rc2.l2(m2Var));
    }
}
