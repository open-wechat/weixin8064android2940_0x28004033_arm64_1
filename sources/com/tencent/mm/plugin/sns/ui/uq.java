package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.MMOverScrollView;

/* loaded from: classes4.dex */
public class uq implements xt {

    /* renamed from: a, reason: collision with root package name */
    public int f160708a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f160709b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f160710c;

    public uq(SnsTimeLineUI snsTimeLineUI) {
        this.f160710c = snsTimeLineUI;
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onListScolling", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        com.tencent.mm.plugin.sns.model.l4.Nc().j();
        SnsTimeLineUI snsTimeLineUI = this.f160710c;
        int firstVisiblePosition = SnsTimeLineUI.e7(snsTimeLineUI).f157757d.getFirstVisiblePosition();
        View childAt = SnsTimeLineUI.e7(snsTimeLineUI).f157757d.getChildAt(0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "will do up fetch isDoingFetch:%s, SnsCore.getSnsUnreadTipManager().isAutoScrolling:%s", Boolean.valueOf(com.tencent.mm.plugin.sns.model.l4.Nc().f154312t), Boolean.valueOf(com.tencent.mm.plugin.sns.model.l4.Nc().f154311s));
        if (!com.tencent.mm.plugin.sns.model.l4.Nc().f154311s && childAt != null && firstVisiblePosition == 0 && childAt.getTop() == 0 && SnsTimeLineUI.e7(snsTimeLineUI).p()) {
            if (com.tencent.mm.plugin.sns.model.l4.Nc().f154312t) {
                SnsMethodCalculate.markEndTimeMs("onListScolling", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
                return;
            }
            gy3.f fVarU6 = SnsTimeLineUI.U6(snsTimeLineUI);
            ((uq) SnsTimeLineUI.Q6(snsTimeLineUI)).getType();
            String strR6 = SnsTimeLineUI.R6(snsTimeLineUI);
            boolean zT6 = SnsTimeLineUI.T6(snsTimeLineUI);
            int iY6 = SnsTimeLineUI.Y6(snsTimeLineUI);
            fVarU6.getClass();
            SnsMethodCalculate.markStartTimeMs("doOtherList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
            if (fVarU6.f257057d && fVarU6.f257056c == 0) {
                long j16 = com.tencent.mm.plugin.sns.model.l4.Nc().f154308p;
                SnsMethodCalculate.markStartTimeMs("doTimeLineOtherList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
                gy3.e eVar = fVarU6.f257054a;
                eVar.getClass();
                SnsMethodCalculate.markStartTimeMs("doOtherList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineNetworkManager");
                c14.g gVar = eVar.f257052a;
                if (gVar == null) {
                    SnsMethodCalculate.markEndTimeMs("doOtherList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineNetworkManager");
                } else {
                    c14.f fVar = gVar.f19054d;
                    fVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoOtherListFunctionalApi");
                    ((e65.q) e65.u.i(strR6, 1, Boolean.valueOf(zT6), Integer.valueOf(iY6), Long.valueOf(j16))).u(fVar);
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoOtherListFunctionalApi");
                    SnsMethodCalculate.markEndTimeMs("doOtherList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineNetworkManager");
                }
                SnsMethodCalculate.markEndTimeMs("doTimeLineOtherList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
            }
            SnsMethodCalculate.markEndTimeMs("doOtherList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
            if (SnsTimeLineUI.O6(snsTimeLineUI) != null) {
                SnsTimeLineUI.Z6(snsTimeLineUI).removeCallbacks(SnsTimeLineUI.a7(snsTimeLineUI));
                SnsTimeLineUI.Z6(snsTimeLineUI).postDelayed(SnsTimeLineUI.a7(snsTimeLineUI), 3000L);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onListScolling", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public void b(pw3.p0 p0Var) {
        SnsMethodCalculate.markStartTimeMs("onSnsUserDateUpdate", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        SnsMethodCalculate.markEndTimeMs("onSnsUserDateUpdate", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public void c(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onActionBarChange", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        SnsMethodCalculate.markEndTimeMs("onActionBarChange", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01a7  */
    /* JADX WARN: Type inference failed for: r13v9, types: [android.view.ViewGroup, android.widget.ListView] */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // com.tencent.mm.plugin.sns.ui.xt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(android.widget.AbsListView r26, int r27) {
        /*
            Method dump skipped, instructions count: 1331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.uq.d(android.widget.AbsListView, int):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public void e(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        SnsTimeLineUI snsTimeLineUI = this.f160710c;
        snsTimeLineUI.getClass();
        SnsMethodCalculate.markStartTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        snsTimeLineUI.Y1 = z16;
        com.tencent.mm.sdk.platformtools.q3 q3VarSd = com.tencent.mm.plugin.sns.model.l4.sd();
        com.tencent.mm.plugin.sns.model.i1 i1VarNa = com.tencent.mm.plugin.sns.model.l4.Na();
        com.tencent.mm.plugin.sns.model.m0 m0VarZb = com.tencent.mm.plugin.sns.model.l4.Zb();
        Runnable runnable = snsTimeLineUI.f157685b2;
        Runnable runnable2 = snsTimeLineUI.f157684a2;
        if (z16) {
            if (i1VarNa.E() || m0VarZb.s()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "%s flingStart", "[image-flow]");
                q3VarSd.removeCallbacks(runnable2);
                q3VarSd.removeCallbacks(runnable);
                q3VarSd.postDelayed(runnable2, 0L);
            }
        } else if (i1VarNa.E() && m0VarZb.s()) {
            SnsMethodCalculate.markEndTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            SnsMethodCalculate.markEndTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "%s flingPause", "[image-flow]");
            q3VarSd.removeCallbacks(runnable2);
            q3VarSd.removeCallbacks(runnable);
            q3VarSd.postDelayed(runnable, 0L);
        }
        SnsMethodCalculate.markEndTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsMethodCalculate.markEndTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    @Override // com.tencent.mm.plugin.sns.ui.xt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(boolean r12, int r13, java.util.List r14, java.util.List r15) {
        /*
            r11 = this;
            java.lang.String r12 = "notifyList"
            java.lang.String r14 = "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r12, r14)
            r15 = 0
            com.tencent.mm.plugin.sns.ui.SnsTimeLineUI r0 = r11.f160710c
            r1 = 1
            if (r13 <= 0) goto L30
            com.tencent.mm.plugin.sns.storage.a2 r2 = com.tencent.mm.plugin.sns.model.l4.ic()
            com.tencent.mm.plugin.sns.storage.SnsInfo r13 = r2.G1(r13)
            if (r13 == 0) goto L30
            int r2 = r13.getPravited()
            if (r2 <= 0) goto L28
            r2 = 2131776960(0x7f1055c0, float:1.9185407E38)
            android.widget.Toast r2 = co.a.makeText(r0, r2, r1)
            r2.show()
        L28:
            int r13 = r13.getPravited()
            if (r13 != r1) goto L30
            r13 = r15
            goto L31
        L30:
            r13 = r1
        L31:
            if (r13 == 0) goto L79
            com.tencent.mm.plugin.sns.ui.SnsUIAction r13 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.e7(r0)
            android.widget.ListView r13 = r13.f157757d
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r2.add(r13)
            java.lang.Object r13 = new java.lang.Object
            r13.<init>()
            java.util.Collections.reverse(r2)
            java.lang.Object[] r4 = r2.toArray()
            java.lang.String r5 = "com/tencent/mm/plugin/sns/ui/SnsTimeLineUI$35"
            java.lang.String r6 = "notifyList"
            java.lang.String r7 = "(ZILjava/util/List;Ljava/util/List;)V"
            java.lang.String r8 = "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_"
            java.lang.String r9 = "scrollToTop"
            java.lang.String r10 = "(Landroid/widget/ListView;)V"
            r3 = r13
            ie0.a.d(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r15 = r2.get(r15)
            android.widget.ListView r15 = (android.widget.ListView) r15
            com.tencent.mm.sdk.platformtools.m.a(r15)
            java.lang.String r4 = "com/tencent/mm/plugin/sns/ui/SnsTimeLineUI$35"
            java.lang.String r5 = "notifyList"
            java.lang.String r6 = "(ZILjava/util/List;Ljava/util/List;)V"
            java.lang.String r7 = "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_"
            java.lang.String r8 = "scrollToTop"
            java.lang.String r9 = "(Landroid/widget/ListView;)V"
            ie0.a.f(r3, r4, r5, r6, r7, r8, r9)
        L79:
            fy3.z r13 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.M6(r0)
            if (r13 == 0) goto L88
            fy3.z r13 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.M6(r0)
            java.lang.String r15 = ""
            r13.a2(r15)
        L88:
            com.tencent.mm.plugin.sns.ui.SnsUIAction r13 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.e7(r0)
            android.widget.ListView r13 = r13.f157757d
            if (r13 == 0) goto L9d
            java.lang.String r13 = "access$300"
            java.lang.String r15 = "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r13, r15)
            r0.z7(r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r13, r15)
        L9d:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r12, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.uq.f(boolean, int, java.util.List, java.util.List):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public void g() {
        SnsMethodCalculate.markStartTimeMs("onLoadingMore", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        if (com.tencent.mm.plugin.sns.model.l4.Nc().f154311s) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "isAutoScrolling, skip onLoadingMore", null);
            SnsMethodCalculate.markEndTimeMs("onLoadingMore", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
            return;
        }
        SnsTimeLineUI snsTimeLineUI = this.f160710c;
        SnsTimeLineUI.U6(snsTimeLineUI).b(((uq) SnsTimeLineUI.Q6(snsTimeLineUI)).getType(), SnsTimeLineUI.R6(snsTimeLineUI), SnsTimeLineUI.S6(snsTimeLineUI), false, SnsTimeLineUI.Y6(snsTimeLineUI));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_UPDATE_SNS_TIMELINE_SCENE_INT, 3);
        if (SnsTimeLineUI.Z6(snsTimeLineUI) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsTimeLineUI", "mLogicHandler handler null", null);
            SnsMethodCalculate.markEndTimeMs("onLoadingMore", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        } else {
            if (SnsTimeLineUI.O6(snsTimeLineUI) != null) {
                SnsTimeLineUI.Z6(snsTimeLineUI).removeCallbacks(SnsTimeLineUI.a7(snsTimeLineUI));
                SnsTimeLineUI.Z6(snsTimeLineUI).postDelayed(SnsTimeLineUI.a7(snsTimeLineUI), 3000L);
            }
            SnsMethodCalculate.markEndTimeMs("onLoadingMore", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        }
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public View getActionBar() {
        SnsMethodCalculate.markStartTimeMs("getActionBar", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        View viewFindViewById = this.f160710c.findViewById(R.id.f39176ei);
        SnsMethodCalculate.markEndTimeMs("getActionBar", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        return viewFindViewById;
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public View getMaskView() {
        SnsMethodCalculate.markStartTimeMs("getMaskView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        View viewFindViewById = this.f160710c.findViewById(R.id.n7r);
        SnsMethodCalculate.markEndTimeMs("getMaskView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        return viewFindViewById;
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        if (this.f160710c.f157697m2 == 1) {
            SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
            return 2;
        }
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        return 1;
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public void h() {
        SnsMethodCalculate.markStartTimeMs("onLoadingTap", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        SnsTimeLineUI snsTimeLineUI = this.f160710c;
        snsTimeLineUI.d1();
        if (!SnsTimeLineUI.e7(snsTimeLineUI).p()) {
            SnsMethodCalculate.markStartTimeMs("access$3600", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            boolean z16 = snsTimeLineUI.f157708u1;
            SnsMethodCalculate.markEndTimeMs("access$3600", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            if (!z16) {
                if (SnsTimeLineUI.V6(snsTimeLineUI) != null) {
                    SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                    snsTimeLineUI.F7(0);
                    SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                }
                hz3.e eVar = hz3.e.f265863a;
                SnsMethodCalculate.markStartTimeMs("userRefresh", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
                hz3.e.f265873k = true;
                SnsMethodCalculate.markEndTimeMs("userRefresh", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
                long jCurrentTimeMillis = System.currentTimeMillis();
                SnsMethodCalculate.markStartTimeMs("access$3702", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                snsTimeLineUI.f157702p2 = jCurrentTimeMillis;
                SnsMethodCalculate.markEndTimeMs("access$3702", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                SnsTimeLineUI.U6(snsTimeLineUI).a(((uq) SnsTimeLineUI.Q6(snsTimeLineUI)).getType(), SnsTimeLineUI.R6(snsTimeLineUI), SnsTimeLineUI.S6(snsTimeLineUI), SnsTimeLineUI.T6(snsTimeLineUI), SnsTimeLineUI.Y6(snsTimeLineUI));
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_UPDATE_SNS_TIMELINE_SCENE_INT, 2);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onLoadingTap", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public ListView i() {
        SnsMethodCalculate.markStartTimeMs("getSnsListView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        SnsTimeLineUI snsTimeLineUI = this.f160710c;
        if (SnsTimeLineUI.O6(snsTimeLineUI).f159687b == null) {
            SnsTimeLineUI.O6(snsTimeLineUI).f159687b = (ListView) snsTimeLineUI.findViewById(R.id.f43253na4);
            SnsTimeLineUI.O6(snsTimeLineUI).f159687b.setRecyclerListener(new sq(this));
        }
        ListView listView = SnsTimeLineUI.O6(snsTimeLineUI).f159687b;
        SnsMethodCalculate.markEndTimeMs("getSnsListView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        return listView;
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public MMOverScrollView j() {
        SnsMethodCalculate.markStartTimeMs("getSnsPushDownView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        MMOverScrollView mMOverScrollView = (MMOverScrollView) this.f160710c.findViewById(R.id.nah);
        SnsMethodCalculate.markEndTimeMs("getSnsPushDownView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        return mMOverScrollView;
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public View k() {
        SnsMethodCalculate.markStartTimeMs("getRootBgView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        SnsTimeLineUI snsTimeLineUI = this.f160710c;
        if (SnsTimeLineUI.O6(snsTimeLineUI).f159698m == null) {
            SnsTimeLineUI.O6(snsTimeLineUI).f159698m = (FrameLayout) snsTimeLineUI.findViewById(R.id.o8a);
        }
        FrameLayout frameLayout = SnsTimeLineUI.O6(snsTimeLineUI).f159698m;
        SnsMethodCalculate.markEndTimeMs("getRootBgView", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        return frameLayout;
    }

    @Override // com.tencent.mm.plugin.sns.ui.xt
    public void onPostEnd(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onPostEnd", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
        SnsTimeLineUI snsTimeLineUI = this.f160710c;
        if (SnsTimeLineUI.M6(snsTimeLineUI) != null) {
            SnsTimeLineUI.M6(snsTimeLineUI).a2("");
        }
        if (!z16) {
            snsTimeLineUI.K6().f(c14.i.class);
        }
        SnsMethodCalculate.markEndTimeMs("onPostEnd", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$35");
    }
}
