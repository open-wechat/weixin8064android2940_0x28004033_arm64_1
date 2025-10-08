package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.finder.live.view.FinderLiveLayoutManager;
import com.tencent.mm.plugin.finder.live.view.FinderLiveTextIndicator;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class q7 extends i {
    public boolean A;
    public com.tencent.mm.plugin.finder.live.view.i2 B;
    public final n7 C;
    public final oh5.g D;
    public final oh5.g E;
    public final n92.c F;
    public final oh5.g G;
    public final oh5.g H;
    public final oh5.g I;

    /* renamed from: J */
    public final oh5.g f107931J;
    public final oh5.g K;
    public final oh5.g L;
    public final od2.w1 M;
    public final ArrayList N;
    public com.tencent.mm.ui.widget.dialog.i1 P;
    public int Q;
    public boolean R;
    public com.tencent.mm.plugin.finder.live.view.d2 S;

    /* renamed from: p */
    public final aj0.c f107932p;

    /* renamed from: q */
    public final String f107933q;

    /* renamed from: r */
    public final RecyclerView f107934r;

    /* renamed from: s */
    public final FinderLiveTextIndicator f107935s;

    /* renamed from: t */
    public final LiveBottomSheetPanel f107936t;

    /* renamed from: u */
    public final View f107937u;

    /* renamed from: v */
    public final View f107938v;

    /* renamed from: w */
    public final WeImageView f107939w;

    /* renamed from: x */
    public final View f107940x;

    /* renamed from: y */
    public final View f107941y;

    /* renamed from: z */
    public final com.tencent.mm.plugin.finder.live.widget.kl f107942z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107932p = statusMonitor;
        this.f107933q = "Finder.FinderLiveAnchorLinkListPlugin";
        RecyclerView recyclerView = (RecyclerView) root.findViewById(R.id.ekv);
        this.f107934r = recyclerView;
        FinderLiveTextIndicator finderLiveTextIndicator = (FinderLiveTextIndicator) root.findViewById(R.id.el1);
        this.f107935s = finderLiveTextIndicator;
        LiveBottomSheetPanel liveBottomSheetPanel = (LiveBottomSheetPanel) root.findViewById(R.id.eke);
        this.f107936t = liveBottomSheetPanel;
        View viewFindViewById = root.findViewById(R.id.ekc);
        this.f107937u = viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.ekd);
        this.f107938v = viewFindViewById2;
        this.f107939w = (WeImageView) viewFindViewById2.findViewById(R.id.f6b);
        View viewFindViewById3 = root.findViewById(R.id.syu);
        this.f107940x = viewFindViewById3;
        this.f107941y = root.findViewById(R.id.ekm);
        View viewFindViewById4 = root.findViewById(R.id.f5b);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.kl klVar = new com.tencent.mm.plugin.finder.live.widget.kl((ViewGroup) viewFindViewById4, statusMonitor, this);
        this.f107942z = klVar;
        n7 n7Var = new n7(this);
        this.C = n7Var;
        this.D = oh5.h.a(new l7(root, this));
        this.E = oh5.h.a(new k7(root, this));
        e7 e7Var = new e7(this, root);
        this.F = e7Var;
        this.G = oh5.h.a(new p7(this, root));
        this.H = oh5.h.a(new g7(root, this));
        this.I = oh5.h.a(new o7(root, this));
        this.f107931J = oh5.h.a(new y6(root, this));
        this.K = oh5.h.a(new a7(root, this));
        this.L = oh5.h.a(new z6(root, this));
        od2.w1 w1Var = new od2.w1(S0());
        this.M = w1Var;
        ArrayList arrayList = new ArrayList();
        this.N = arrayList;
        androidx.recyclerview.widget.v1 v1Var = new androidx.recyclerview.widget.v1();
        recyclerView.getLayoutParams().height = ((com.tencent.mm.ui.nk.b(root.getContext()).y * 2) / 3) - com.tencent.mm.ui.nk.c(root.getContext());
        liveBottomSheetPanel.setTranslationY(com.tencent.mm.ui.nk.b(root.getContext()).y);
        liveBottomSheetPanel.setOnVisibilityListener(new o6(this));
        tb2.e eVarS0 = S0();
        ViewGroup viewGroup = this.f3734d;
        com.tencent.mm.plugin.finder.live.view.i2 i2Var = new com.tencent.mm.plugin.finder.live.view.i2(eVarS0, viewGroup, n7Var, e7Var);
        i2Var.f110041f = 0;
        arrayList.add(i2Var);
        this.B = i2Var;
        tb2.e eVarS02 = S0();
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.plugin.finder.live.view.d2 d2Var = new com.tencent.mm.plugin.finder.live.view.d2(eVarS02, context, this);
        d2Var.setOnAnchorApplyListListener(new i7(this, d2Var));
        klVar.f112339u.f113331h = d2Var.getOnAnchorApplyListListener();
        d2Var.f110041f = 1;
        arrayList.add(d2Var);
        this.S = d2Var;
        ArrayList arrayList2 = w1Var.f318653d;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        Context context2 = root.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        FinderLiveLayoutManager finderLiveLayoutManager = new FinderLiveLayoutManager(context2, 0, false);
        finderLiveLayoutManager.f109629z = new p6(this);
        recyclerView.setLayoutManager(finderLiveLayoutManager);
        recyclerView.f(new s6(this, root));
        recyclerView.setAdapter(w1Var);
        v1Var.b(recyclerView);
        viewFindViewById.setOnClickListener(new t6(this));
        viewFindViewById2.setOnClickListener(new u6(this));
        viewFindViewById3.setOnClickListener(new w6(this));
        finderLiveTextIndicator.setOnTabSelectedListener(new x6(this));
        Context context3 = finderLiveTextIndicator.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        Object systemService = context3.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        float f16 = (displayMetrics.density * 15.0f) / context3.getResources().getDisplayMetrics().density;
        finderLiveTextIndicator.f109742d.setTextSize(1, f16);
        finderLiveTextIndicator.f109743e.setTextSize(1, f16);
    }

    public static final void s1(q7 q7Var) {
        boolean zD3 = ((zd2.p2) q7Var.P0(zd2.p2.class)).D3(true);
        String str = q7Var.f107933q;
        if (!zD3) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "onRandomMatchClick click invalid", null);
            return;
        }
        if (q7Var.R || ((zd2.d4) q7Var.P0(zd2.d4.class)).C == 5) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "onRandomMatchClick: return, inRandomMatchProcess = " + q7Var.R + ", linkMicState = " + ((zd2.d4) q7Var.P0(zd2.d4.class)).C, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "launchRandomMatch: start", null);
        q7Var.R = true;
        qb2.dd ddVarV0 = q7Var.V0();
        if (ddVarV0 != null) {
            byte[] bArr = ((zd2.x0) q7Var.S0().a(zd2.x0.class)).f444314n;
            long j16 = ((zd2.x0) q7Var.S0().a(zd2.x0.class)).f444317q.getLong(0);
            long j17 = ((zd2.x0) q7Var.S0().a(zd2.x0.class)).f444313m;
            String str2 = ((zd2.x0) q7Var.S0().a(zd2.x0.class)).f444321u;
            Context context = q7Var.f106919f.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((qb2.e4) ddVarV0).f0(bArr, j16, j17, str2, np2.c.e(context), 1, ((zd2.d4) q7Var.S0().a(zd2.d4.class)).Q, new d7(q7Var));
        }
    }

    public static final void t1(q7 q7Var, qb2.m mVar, di5.l lVar) {
        if (!((zd2.p2) q7Var.P0(zd2.p2.class)).L3(true)) {
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        q7Var.C1();
        if (mVar.f334611a == 2 && mVar.f334615e != 3) {
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
            q7Var.x1().C(mVar);
        } else {
            i72.u1 u1Var = (i72.u1) q7Var.T0(i72.u1.class);
            if (u1Var != null) {
                u1Var.S3(mVar, lVar);
            }
        }
    }

    public final ba2.j1 A1() {
        return (ba2.j1) ((oh5.n) this.I).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0029  */
    @Override // aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean B0() throws org.json.JSONException {
        /*
            r3 = this;
            com.tencent.mm.plugin.finder.live.widget.kl r0 = r3.f107942z
            boolean r1 = r0.b()
            r2 = 1
            if (r1 == 0) goto Ld
            r0.a()
            goto L45
        Ld:
            com.tencent.mm.plugin.finder.live.view.i2 r0 = r3.B
            r1 = 0
            if (r0 == 0) goto L29
            ya2.p r0 = r0.f110007h
            pa2.j r0 = r0.i()
            android.view.View r0 = r0.f326145d
            if (r0 == 0) goto L24
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L24
            r0 = r2
            goto L25
        L24:
            r0 = r1
        L25:
            if (r0 != r2) goto L29
            r0 = r2
            goto L2a
        L29:
            r0 = r1
        L2a:
            if (r0 == 0) goto L3a
            com.tencent.mm.plugin.finder.live.view.i2 r0 = r3.B
            if (r0 == 0) goto L45
            ya2.p r0 = r0.f110007h
            pa2.j r0 = r0.i()
            r0.b()
            goto L45
        L3a:
            int r0 = r3.u0()
            if (r0 != 0) goto L44
            r3.C1()
            goto L45
        L44:
            r2 = r1
        L45:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.q7.B0():boolean");
    }

    public final ya2.y B1() {
        return (ya2.y) ((oh5.n) this.G).getValue();
    }

    public final void C1() {
        LiveBottomSheetPanel contentGroup = this.f107936t;
        kotlin.jvm.internal.o.f(contentGroup, "contentGroup");
        LiveBottomSheetPanel.b(contentGroup, null, 1, null);
    }

    @Override // aj0.a
    public void D0(LinkedHashMap micUserMap) {
        kotlin.jvm.internal.o.g(micUserMap, "micUserMap");
        Iterator it = this.N.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.finder.live.view.j2) it.next()).i(S0());
        }
        if (A1().o()) {
            A1().x();
        }
        if (v1().o()) {
            v1().x();
        }
    }

    public final void D1() {
        LiveBottomSheetPanel liveBottomSheetPanel = this.f107936t;
        liveBottomSheetPanel.animate().translationY(com.tencent.mm.ui.nk.b(this.f3734d.getContext()).y);
        Iterator it = this.M.f318653d.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.finder.live.view.j2) it.next()).f();
        }
        LiveBottomSheetPanel.b(liveBottomSheetPanel, null, 1, null);
    }

    public final void E1() {
        com.tencent.mm.plugin.finder.live.view.j2 j2Var;
        ya2.f fVar;
        ya2.v vVar;
        ya2.y yVarB1 = B1();
        if (yVarB1 != null && yVarB1.o()) {
            ya2.y yVarB12 = B1();
            if (yVarB12 == null || (vVar = yVarB12.f433445v) == null) {
                return;
            }
            ya2.y yVar = vVar.f433430a;
            if (yVar.o()) {
                yVar.w().q();
                yVar.x().r("onNotifyDataChanged");
                yVar.f433446w.c();
                return;
            }
            return;
        }
        ya2.h hVarW1 = w1();
        if (!(hVarW1 != null && hVarW1.C())) {
            if (u0() == 0 && (j2Var = (com.tencent.mm.plugin.finder.live.view.j2) ph5.n0.X(this.N)) != null) {
                j2Var.j();
            }
            if (A1().o()) {
                A1().x();
            }
            if (v1().o()) {
                v1().x();
                return;
            }
            return;
        }
        ya2.h hVarW12 = w1();
        if (hVarW12 == null || (fVar = hVarW12.S) == null) {
            return;
        }
        ya2.h hVar = fVar.f433400a;
        if (hVar.C()) {
            ya2.h.Q(hVar).q();
            ((xa2.f) ((oh5.n) hVar.N).getValue()).r("onNotifyDataChanged");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F1(boolean r4, xd2.p r5) {
        /*
            r3 = this;
            if (r5 == 0) goto L97
            boolean r0 = r5.f422726h
            if (r0 != 0) goto L97
            java.lang.Class<zd2.x0> r0 = zd2.x0.class
            androidx.lifecycle.c1 r0 = r3.P0(r0)
            zd2.x0 r0 = (zd2.x0) r0
            boolean r0 = r0.S3()
            if (r0 == 0) goto L3a
            ya2.y r0 = r3.B1()
            if (r0 == 0) goto L39
            ya2.v r0 = r0.f433445v
            if (r0 == 0) goto L39
            ya2.y r0 = r0.f433430a
            boolean r1 = r0.o()
            if (r1 == 0) goto L39
            ya2.r r1 = r0.w()
            r1.r(r4, r5)
            xa2.m r1 = r0.x()
            r1.o(r4, r5)
            va2.p r4 = r0.f433446w
            r4.c()
        L39:
            return
        L3a:
            ya2.h r0 = r3.w1()
            r1 = 0
            if (r0 == 0) goto L49
            boolean r0 = r0.C()
            r2 = 1
            if (r0 != r2) goto L49
            goto L4a
        L49:
            r2 = r1
        L4a:
            if (r2 == 0) goto L72
            ya2.h r0 = r3.w1()
            if (r0 == 0) goto L72
            ya2.f r0 = r0.S
            if (r0 == 0) goto L72
            ya2.h r0 = r0.f433400a
            boolean r2 = r0.C()
            if (r2 == 0) goto L72
            ya2.j r2 = ya2.h.Q(r0)
            r2.r(r4, r5)
            oh5.g r0 = r0.N
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            xa2.f r0 = (xa2.f) r0
            r0.o(r4, r5)
        L72:
            ba2.j1 r0 = r3.A1()
            boolean r0 = r0.o()
            if (r0 == 0) goto L8a
            ba2.j1 r0 = r3.A1()
            ya2.p r2 = r0.f13783y
            r2.r(r4, r5)
            xa2.k r0 = r0.f13784z
            r0.o(r4, r5)
        L8a:
            java.util.ArrayList r0 = r3.N
            java.lang.Object r0 = ph5.n0.Y(r0, r1)
            com.tencent.mm.plugin.finder.live.view.j2 r0 = (com.tencent.mm.plugin.finder.live.view.j2) r0
            if (r0 == 0) goto L97
            r0.k(r4, r5)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.q7.F1(boolean, xd2.p):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    public final void G1(int i16) {
        com.tencent.mm.plugin.finder.live.view.j2 j2Var;
        if (u0() != 0 || (j2Var = (com.tencent.mm.plugin.finder.live.view.j2) ph5.n0.Y(this.N, 1)) == null) {
            return;
        }
        j2Var.c(i16);
    }

    public final void H1(int i16) {
        if (u0() == 0) {
            RecyclerView recyclerView = this.f107934r;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(1);
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin", "onBattleActionSucc", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin", "onBattleActionSucc", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            com.tencent.mm.plugin.finder.live.view.j2 j2Var = (com.tencent.mm.plugin.finder.live.view.j2) ph5.n0.Y(this.N, 1);
            if (j2Var != null) {
                j2Var.d(i16);
            }
            C1();
        }
    }

    public final void I1(int i16) throws JSONException, Resources.NotFoundException {
        boolean zS3 = ((zd2.x0) P0(zd2.x0.class)).S3();
        aj0.c cVar = this.f107932p;
        if (zS3) {
            ya2.y yVarB1 = B1();
            if (yVarB1 != null) {
                yVarB1.u();
            }
            K0(8);
            aj0.c.e(cVar, aj0.b.f3831w3, null, 2, null);
            return;
        }
        if (((Boolean) ((kotlinx.coroutines.flow.g3) ((zd2.d4) P0(zd2.d4.class)).G).getValue()).booleanValue()) {
            ya2.h hVarW1 = w1();
            if (hVarW1 != null) {
                com.tencent.mm.plugin.finder.live.widget.d0.J(hVarW1, null, false, 0, 7, null);
                hVarW1.R(true);
                i72.m3 m3Var = (i72.m3) hVarW1.I.getController(i72.m3.class);
                if (m3Var != null) {
                    ya2.e eVar = new ya2.e(hVarW1);
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLivePayMicControl", "requestPurchaseInfo", null);
                    ld2.u.d(m3Var, null, null, new i72.k3(false, m3Var, eVar, null), 3, null);
                }
            }
            K0(8);
            aj0.c.e(cVar, aj0.b.f3831w3, null, 2, null);
            return;
        }
        ViewGroup viewGroup = this.f3734d;
        viewGroup.setBackground(viewGroup.getContext().getResources().getDrawable(R.color.w5));
        K0(0);
        this.M.notifyDataSetChanged();
        K1();
        this.f107936t.post(new j7(this, i16));
        com.tencent.mm.sdk.platformtools.m2.j(this.f107933q, "showApplyLinkList :" + ((zd2.d4) P0(zd2.d4.class)).f443698o.size() + " enableNewAnchorPkMic: " + ((zd2.v0) P0(zd2.v0.class)).f444205q3, null);
    }

    public final void J1() {
        ah0.v.V(new m7(this));
    }

    public final void K1() throws Resources.NotFoundException {
        StringBuilder sb6 = new StringBuilder("  ");
        ViewGroup viewGroup = this.f3734d;
        sb6.append(viewGroup.getContext().getResources().getString(R.string.dmr));
        sb6.append("  ");
        String string = sb6.toString();
        FinderLiveTextIndicator finderLiveTextIndicator = this.f107935s;
        finderLiveTextIndicator.setTab1Text(string);
        finderLiveTextIndicator.setTab2Text("  " + viewGroup.getContext().getResources().getString(R.string.dmq) + "  ");
        tb2.e eVarS0 = S0();
        Iterator it = this.M.f318653d.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.finder.live.view.j2) it.next()).l(eVarS0);
        }
        tb2.e liveData = S0();
        com.tencent.mm.plugin.finder.live.widget.kl klVar = this.f107942z;
        klVar.getClass();
        kotlin.jvm.internal.o.g(liveData, "liveData");
        ah0.v.V(new com.tencent.mm.plugin.finder.live.widget.il(klVar));
        finderLiveTextIndicator.a(((zd2.d4) P0(zd2.d4.class)).f4() > 0);
        finderLiveTextIndicator.b(((zd2.d4) P0(zd2.d4.class)).g4() > 0);
        u1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws JSONException, Resources.NotFoundException {
        com.tencent.mm.plugin.finder.live.view.j2 j2Var;
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 183) {
            this.A = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", false) : false;
            if (bundle != null) {
                bundle.getBoolean("PARAM_FINDER_LIVE_IS_SHARE_MODE", false);
            }
            return;
        }
        if (iOrdinal == 195) {
            y1().a();
            z1().a();
            C1();
            return;
        }
        ArrayList arrayList = this.N;
        if (iOrdinal == 199) {
            if (u0() != 0 || (j2Var = (com.tencent.mm.plugin.finder.live.view.j2) ph5.n0.Y(arrayList, 1)) == null) {
                return;
            }
            j2Var.b();
            return;
        }
        switch (iOrdinal) {
            case 156:
                String string = bundle != null ? bundle.getString("PARAM_FINDER_LIVE_AI_ASSISTANT_ID") : null;
                byte[] byteArray = bundle != null ? bundle.getByteArray("PARAM_FINDER_LIVE_AI_ASSISTANT_JUMP_INFO_BUFFER") : null;
                com.tencent.mm.plugin.finder.live.view.j2 j2Var2 = (com.tencent.mm.plugin.finder.live.view.j2) ph5.n0.Y(arrayList, 1);
                if (j2Var2 != null) {
                    j2Var2.n(string, byteArray);
                }
                I1(bundle != null ? bundle.getInt("PARAM_FINDER_LIVE_SHOW_APPLY_LIST_INDEX", -1) : -1);
                if (bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_LINK_MIC_SHOW_BATTLE_PANEL", false) : false) {
                    RecyclerView recyclerView = this.f107934r;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(1);
                    Collections.reverse(arrayList2);
                    ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin", "showBattlePanel", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
                    recyclerView.b1(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin", "showBattlePanel", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
                    com.tencent.mm.plugin.finder.live.view.j2 j2Var3 = (com.tencent.mm.plugin.finder.live.view.j2) ph5.n0.Y(arrayList, 1);
                    if (j2Var3 != null) {
                        j2Var3.m();
                        break;
                    }
                }
                break;
            case 157:
                x1().u();
                break;
            case 158:
                qb2.h4 h4Var = ((zd2.d4) P0(zd2.d4.class)).Y;
                Integer numValueOf = h4Var != null ? Integer.valueOf(h4Var.f334438e) : null;
                if ((numValueOf == null || numValueOf.intValue() != 0) && (numValueOf == null || numValueOf.intValue() != 1)) {
                    v1().u();
                    break;
                } else {
                    ((ba2.k0) ((oh5.n) this.L).getValue()).u();
                    break;
                }
            case com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX /* 159 */:
                A1().u();
                break;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    @Override // aj0.a
    public void q0(int i16, int i17, Bundle bundle) throws JSONException, Resources.NotFoundException {
        if (!ah0.v.y(i17, 16384)) {
            K0(8);
        } else if (u0() != 0) {
            I1(-1);
        }
    }

    public final void u1() throws Resources.NotFoundException {
        ViewGroup viewGroup = this.f3734d;
        this.f107939w.setIconColor(viewGroup.getContext().getResources().getColor(R.color.FG_0));
        this.f107935s.setTab2Color(viewGroup.getContext().getResources().getColor(R.color.FG_0));
        this.f107936t.setBackgroundDrawable(viewGroup.getContext().getResources().getDrawable(R.drawable.aja));
    }

    public final ba2.n v1() {
        qb2.h4 h4Var = ((zd2.d4) P0(zd2.d4.class)).Y;
        return ((h4Var != null && h4Var.g()) || (((zd2.d4) P0(zd2.d4.class)).f443706s.size() == 1 && !((zd2.v0) P0(zd2.v0.class)).H)) ? (ba2.n) ((oh5.n) this.K).getValue() : (ba2.n) ((oh5.n) this.f107931J).getValue();
    }

    @Override // aj0.a
    public void w0(boolean z16, int i16) {
        ya2.f fVar;
        ya2.v vVar;
        if (((zd2.x0) P0(zd2.x0.class)).S3()) {
            ya2.y yVarB1 = B1();
            if (yVarB1 == null || (vVar = yVarB1.f433445v) == null) {
                return;
            }
            ya2.y yVar = vVar.f433430a;
            if (yVar.o()) {
                yVar.w().o(z16, i16);
                return;
            }
            return;
        }
        if (((Boolean) ((kotlinx.coroutines.flow.g3) ((zd2.d4) P0(zd2.d4.class)).G).getValue()).booleanValue()) {
            ya2.h hVarW1 = w1();
            if (hVarW1 == null || (fVar = hVarW1.S) == null) {
                return;
            }
            ya2.h hVar = fVar.f433400a;
            if (hVar.C()) {
                ya2.h.Q(hVar).o(z16, i16);
                return;
            }
            return;
        }
        com.tencent.mm.plugin.finder.live.widget.kl klVar = this.f107942z;
        if (!klVar.b()) {
            Iterator it = this.M.f318653d.iterator();
            while (it.hasNext()) {
                ((com.tencent.mm.plugin.finder.live.view.j2) it.next()).g(z16, i16);
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLinkInviteAnchorWidget", "keyboardChange show:" + z16 + " height:" + i16, null);
        if (z16) {
            klVar.d();
            klVar.f112325d.post(new com.tencent.mm.plugin.finder.live.widget.dl(klVar));
        }
    }

    public final ya2.h w1() {
        return (ya2.h) ((oh5.n) this.H).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ba2.c0 x1() {
        /*
            r6 = this;
            java.lang.Class<zd2.d4> r0 = zd2.d4.class
            androidx.lifecycle.c1 r1 = r6.P0(r0)
            zd2.d4 r1 = (zd2.d4) r1
            qb2.h4 r1 = r1.Y
            if (r1 == 0) goto L5b
            java.lang.String r2 = r1.f334434a
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L1b
            int r2 = r2.length()
            if (r2 != 0) goto L19
            goto L1b
        L19:
            r2 = r4
            goto L1c
        L1b:
            r2 = r3
        L1c:
            if (r2 != 0) goto L5b
            int r2 = r1.f334440g
            r5 = 2
            if (r2 != r5) goto L5b
            boolean r1 = r1.f()
            if (r1 == 0) goto L5b
            androidx.lifecycle.c1 r1 = r6.P0(r0)
            zd2.d4 r1 = (zd2.d4) r1
            qb2.h4 r1 = r1.Y
            if (r1 == 0) goto L3b
            boolean r1 = r1.i()
            if (r1 != r3) goto L3b
            r1 = r3
            goto L3c
        L3b:
            r1 = r4
        L3c:
            if (r1 != 0) goto L5b
            androidx.lifecycle.c1 r0 = r6.P0(r0)
            zd2.d4 r0 = (zd2.d4) r0
            qb2.h4 r0 = r0.Y
            if (r0 == 0) goto L53
            int r0 = r0.f334438e
            r1 = 7
            if (r0 != r1) goto L4f
            r0 = r3
            goto L50
        L4f:
            r0 = r4
        L50:
            if (r0 != r3) goto L53
            goto L54
        L53:
            r3 = r4
        L54:
            if (r3 != 0) goto L5b
            ba2.w r0 = r6.y1()
            return r0
        L5b:
            ba2.c0 r0 = r6.z1()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.q7.x1():ba2.c0");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        LiveMutableData liveMutableData = ((zd2.d4) P0(zd2.d4.class)).P;
        liveMutableData.f105769d = true;
        liveMutableData.observe(this, new f7(this));
    }

    public final ba2.w y1() {
        return (ba2.w) ((oh5.n) this.E).getValue();
    }

    public final ba2.c0 z1() {
        return (ba2.c0) ((oh5.n) this.D).getValue();
    }
}
