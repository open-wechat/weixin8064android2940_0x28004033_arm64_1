package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class lf0 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f107317p;

    /* renamed from: q, reason: collision with root package name */
    public final String f107318q;

    /* renamed from: r, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.widget.x20 f107319r;

    /* renamed from: s, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.widget.k20 f107320s;

    /* renamed from: t, reason: collision with root package name */
    public pk0.f0 f107321t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f107322u;

    /* renamed from: v, reason: collision with root package name */
    public View.OnTouchListener f107323v;

    /* renamed from: w, reason: collision with root package name */
    public int f107324w;

    /* renamed from: x, reason: collision with root package name */
    public int f107325x;

    /* renamed from: y, reason: collision with root package name */
    public final int f107326y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lf0(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107317p = statusMonitor;
        this.f107318q = "FinderLiveVisitorGamePlugin";
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f107319r = new com.tencent.mm.plugin.finder.live.widget.x20(context, root, statusMonitor, this);
        this.f107320s = new com.tencent.mm.plugin.finder.live.widget.k20(root, statusMonitor, this);
        this.f107326y = 4;
    }

    @Override // aj0.a
    public boolean B0() {
        if (this.f3734d.getVisibility() != 0) {
            return false;
        }
        s1();
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // aj0.a
    public void I0() {
        pk0.f0 f0Var = this.f107321t;
        if (f0Var != null) {
            f0Var.e();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    @Override // aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void J0() throws org.json.JSONException {
        /*
            r19 = this;
            r0 = r19
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "onResume "
            r1.<init>(r2)
            com.tencent.mm.plugin.finder.live.widget.k20 r2 = r0.f107320s
            java.lang.String r3 = r2.L
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "Finder.FinderLiveVisitorGameTeamWidget"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r4)
            java.lang.String r1 = r2.L
            r3 = 1
            r5 = 0
            if (r1 == 0) goto L2d
            int r1 = r1.length()
            if (r1 <= 0) goto L28
            r1 = r3
            goto L29
        L28:
            r1 = r5
        L29:
            if (r1 != r3) goto L2d
            r1 = r3
            goto L2e
        L2d:
            r1 = r5
        L2e:
            if (r1 == 0) goto L82
            i62.r r1 = new i62.r
            com.tencent.mm.plugin.finder.live.plugin.i r6 = r2.f112264c
            java.lang.Class<zd2.x0> r7 = zd2.x0.class
            androidx.lifecycle.c1 r8 = r6.P0(r7)
            zd2.x0 r8 = (zd2.x0) r8
            long r8 = r8.f444313m
            androidx.lifecycle.c1 r10 = r6.P0(r7)
            zd2.x0 r10 = (zd2.x0) r10
            wq4.jp1 r10 = r10.f444317q
            long r10 = r10.getLong(r5)
            androidx.lifecycle.c1 r12 = r6.P0(r7)
            zd2.x0 r12 = (zd2.x0) r12
            byte[] r12 = r12.f444314n
            com.tencent.mm.protobuf.g r12 = com.tencent.mm.protobuf.g.b(r12)
            androidx.lifecycle.c1 r6 = r6.P0(r7)
            zd2.x0 r6 = (zd2.x0) r6
            java.lang.String r13 = r6.f444321u
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 112(0x70, float:1.57E-43)
            r18 = 0
            r6 = r1
            r7 = r8
            r9 = r10
            r11 = r12
            r12 = r13
            r13 = r14
            r14 = r15
            r15 = r16
            r16 = r17
            r17 = r18
            r6.<init>(r7, r9, r11, r12, r13, r14, r15, r16, r17)
            ma5.g r1 = r1.j()
            com.tencent.mm.plugin.finder.live.widget.p10 r6 = new com.tencent.mm.plugin.finder.live.widget.p10
            r6.<init>(r2)
            r1.K(r6)
        L82:
            com.tencent.mm.plugin.finder.live.widget.x20 r1 = r0.f107319r
            android.view.View r2 = r1.f113598g
            if (r2 == 0) goto Lbc
            int r2 = r2.getVisibility()
            if (r2 != 0) goto L90
            r2 = r3
            goto L91
        L90:
            r2 = r5
        L91:
            if (r2 == 0) goto Lb4
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "onResume serverLost:"
            r2.<init>(r6)
            boolean r6 = r0.f107322u
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            java.lang.String r6 = r0.f107318q
            com.tencent.mm.sdk.platformtools.m2.j(r6, r2, r4)
            boolean r2 = r0.f107322u
            if (r2 == 0) goto Lb1
            r19.t1()
            r0.f107322u = r5
        Lb1:
            r1.g(r3)
        Lb4:
            pk0.f0 r1 = r0.f107321t
            if (r1 == 0) goto Lbb
            r1.i()
        Lbb:
            return
        Lbc:
            java.lang.String r1 = "rootView"
            kotlin.jvm.internal.o.o(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.lf0.J0():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04c9  */
    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M0(aj0.b r31, android.os.Bundle r32) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.lf0.M0(aj0.b, android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    @Override // aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void N0() {
        /*
            r19 = this;
            r0 = r19
            com.tencent.mm.plugin.finder.live.widget.k20 r1 = r0.f107320s
            r1.getClass()
            java.lang.String r2 = "Finder.FinderLiveVisitorGameTeamWidget"
            java.lang.String r3 = "stop"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r4)
            com.tencent.mm.plugin.finder.live.plugin.i r3 = r1.f112264c
            if (r3 == 0) goto L21
            java.lang.Class<zd2.v0> r5 = zd2.v0.class
            androidx.lifecycle.c1 r5 = r3.P0(r5)
            zd2.v0 r5 = (zd2.v0) r5
            boolean r5 = r5.B2
            r6 = 1
            if (r5 != r6) goto L21
            goto L22
        L21:
            r6 = 0
        L22:
            if (r6 == 0) goto L6e
            java.lang.String r5 = "floatMode"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r4)
            yc2.r4 r2 = yc2.r4.f434488a
            r2.b()
            ei0.v0 r2 = qb2.nc.f334685c
            if (r2 == 0) goto L59
            uh0.a r15 = new uh0.a
            android.view.ViewGroup r1 = r1.f112262a
            android.content.Context r5 = r1.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.o.f(r5, r1)
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r1 = 0
            r16 = 2046(0x7fe, float:2.867E-42)
            r17 = 0
            r4 = r15
            r18 = r15
            r15 = r1
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r1 = r18
            r2.E(r1)
        L59:
            if (r3 == 0) goto L6e
            com.tencent.mm.plugin.finder.live.view.k0 r1 = r3.R0()
            xd2.m r1 = r1.getData()
            if (r1 == 0) goto L6e
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore r1 = r1.f422692f
            if (r1 == 0) goto L6e
            d72.y r2 = d72.y.f208552a
            r2.b(r1)
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.lf0.N0():void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        View.OnTouchListener onTouchListener;
        LinkedList linkedList;
        super.O0();
        y60 y60Var = (y60) W0(y60.class);
        if (y60Var != null && (onTouchListener = this.f107323v) != null && (linkedList = y60Var.f109095t) != null) {
            linkedList.remove(onTouchListener);
        }
        this.f107323v = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 2;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void k1(Intent intent) {
        com.tencent.mm.ui.widget.dialog.v1 v1Var;
        com.tencent.mm.plugin.finder.live.widget.k20 k20Var = this.f107320s;
        k20Var.getClass();
        boolean z16 = false;
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("extra_start_by_half_screen_empty_area_click_scene", false) : false;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "clickEmptyAreaClose = " + booleanExtra, null);
        if (booleanExtra) {
            com.tencent.mm.ui.widget.dialog.v1 v1Var2 = k20Var.f112276o;
            if (v1Var2 != null && v1Var2.f()) {
                z16 = true;
            }
            if (!z16 || (v1Var = k20Var.f112276o) == null) {
                return;
            }
            v1Var.o();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1() {
        if (this.f3734d.getVisibility() == 0) {
            LiveBottomSheetPanel liveBottomSheetPanel = this.f107319r.f113599h;
            if (liveBottomSheetPanel != null) {
                LiveBottomSheetPanel.b(liveBottomSheetPanel, null, 1, null);
            } else {
                kotlin.jvm.internal.o.o("container");
                throw null;
            }
        }
    }

    public final void t1() {
        String str = this.f107318q;
        com.tencent.mm.sdk.platformtools.m2.j(str, "setupDynamicCardEnv", null);
        boolean z16 = true;
        boolean z17 = ((zd2.v0) P0(zd2.v0.class)).p4() == null;
        int iIntValue = ((Number) x52.nl.f420481j6.p()).intValue();
        com.tencent.mm.sdk.platformtools.m2.j(str, "enableDynamicCard playTogetherJumpInfo is null:" + z17 + ", localSwitchValue:" + iIntValue + " ,localSwitchValue:  native(\u6709mb): 2, liteapp: 0\u30011", null);
        if (!z17 && iIntValue != 2) {
            z16 = false;
        }
        if (z16) {
            ((z90.r) ((aa0.x) bv4.n0.c(aa0.x.class))).da("wxe208ce76dfa39515");
            ((z90.r) ((aa0.x) bv4.n0.c(aa0.x.class))).ga(new kf0(this));
            String str2 = ((zd2.v0) P0(zd2.v0.class)).f444185n;
            long j16 = ((zd2.x0) P0(zd2.x0.class)).f444313m;
            md2.k4 k4Var = md2.k4.f304092a;
            ViewGroup viewGroup = this.f3734d;
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String strK0 = k4Var.k0(context);
            ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
            String str3 = ex1.a.f224471n;
            String strG = qb2.d4.f334257a.g(((yc2.p0) bv4.n0.c(yc2.p0.class)).L, "enter_immerse_type");
            kotlin.jvm.internal.o.d(str3);
            aa0.u uVar = new aa0.u(str2, j16, strK0, str3, strG, null, null, null, 224, null);
            aa0.x xVar = (aa0.x) bv4.n0.c(aa0.x.class);
            Object obj = new Object();
            Context context2 = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            pk0.f0 f0VarAa = ((z90.r) xVar).aa(obj, context2, uVar);
            this.f107321t = f0VarAa;
            if (f0VarAa != null) {
                com.tencent.mm.plugin.finder.live.widget.x20 x20Var = this.f107319r;
                x20Var.getClass();
                x20Var.f113611t = f0VarAa;
                Iterator it = x20Var.f113608q.iterator();
                while (it.hasNext()) {
                    ((qd2.p) it.next()).f335613f = f0VarAa;
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        LiveMutableData liveMutableData;
        super.y0();
        com.tencent.mm.plugin.finder.live.widget.k20 k20Var = this.f107320s;
        k20Var.L = null;
        i iVar = k20Var.f112264c;
        ((zd2.v0) iVar.P0(zd2.v0.class)).R5.observe(iVar, new com.tencent.mm.plugin.finder.live.widget.n10(k20Var));
        e72.d0 d0Var = (e72.d0) iVar.T0(e72.d0.class);
        if (d0Var != null && (liveMutableData = d0Var.f219530v) != null) {
            liveMutableData.f105769d = true;
            liveMutableData.observe(iVar, new com.tencent.mm.plugin.finder.live.widget.o10(k20Var));
        }
        zd2.v0 v0Var = (zd2.v0) P0(zd2.v0.class);
        ff0 ff0Var = new ff0(this);
        o82.b bVar = v0Var.f444142e6;
        bVar.getClass();
        bVar.observe(this, new o82.a(ff0Var));
        this.f107323v = new gf0(this);
        y60 y60Var = (y60) W0(y60.class);
        if (y60Var != null) {
            y60Var.w1(this.f107323v);
        }
    }
}
