package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.Iterator;
import org.json.JSONException;
import wq4.ey3;

/* loaded from: classes3.dex */
public final class v5 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f108638p;

    /* renamed from: q, reason: collision with root package name */
    public final String f108639q;

    /* renamed from: r, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.widget.r4 f108640r;

    /* renamed from: s, reason: collision with root package name */
    public pk0.f0 f108641s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f108642t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108638p = statusMonitor;
        this.f108639q = "FinderLiveAnchorGamePlugin";
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f108640r = new com.tencent.mm.plugin.finder.live.widget.r4(context, root, statusMonitor, this);
    }

    @Override // aj0.a
    public boolean B0() {
        if (this.f3734d.getVisibility() != 0) {
            return false;
        }
        com.tencent.mm.plugin.finder.live.widget.r4 r4Var = this.f108640r;
        r4Var.getClass();
        aj0.c.e(r4Var.f112989b, aj0.b.f3815t2, null, 2, null);
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // aj0.a
    public void I0() {
        pk0.f0 f0Var = this.f108641s;
        if (f0Var != null) {
            f0Var.e();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws JSONException {
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 27 || iOrdinal == 28) {
            t1();
        }
        switch (iOrdinal) {
            case 104:
                v1(ey3.ClickController, bundle);
                break;
            case 105:
                t1();
                break;
            case 106:
                v1(ey3.GoGiftSettingPage, bundle);
                break;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 2;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void k1(Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f108639q, "checkAutoShow onNewIntent", null);
        if (((zd2.v0) P0(zd2.v0.class)).W4()) {
            s1(intent);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void onResume() throws JSONException {
        ViewGroup viewGroup = this.f3734d;
        int visibility = viewGroup.getVisibility();
        String str = this.f108639q;
        if (visibility == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "onResume serverLost:" + this.f108642t, null);
            if (this.f108642t) {
                u1();
                this.f108642t = false;
            }
            com.tencent.mm.plugin.finder.live.widget.r4.h(this.f108640r, true, false, 2, null);
            pk0.f0 f0Var = this.f108641s;
            if (f0Var != null) {
                f0Var.i();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "checkAutoShow resume", null);
        if (((zd2.v0) P0(zd2.v0.class)).W4()) {
            Context context = viewGroup.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            s1(activity != null ? activity.getIntent() : null);
        }
    }

    public final void s1(Intent intent) {
        Activity activity;
        Intent intent2;
        Intent intent3;
        String stringExtra;
        int intExtra = intent != null ? intent.getIntExtra("KEY_PARAMS_DO_ACTION", 0) : 0;
        ViewGroup viewGroup = this.f3734d;
        String str = this.f108639q;
        if (intExtra == 11) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "checkAutoShow showHalf", null);
            v1(ey3.ClickController, null);
            Context context = viewGroup.getContext();
            activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null || (intent2 = activity.getIntent()) == null) {
                return;
            }
            intent2.putExtra("KEY_PARAMS_DO_ACTION", 0);
            return;
        }
        if (intExtra != 16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "checkAutoShow showHalf v2", null);
        ey3 ey3Var = ey3.GoGiftSettingPage;
        Bundle bundle = new Bundle();
        if (intent != null && (stringExtra = intent.getStringExtra("KEY_PARAMS_DO_ACTION_PARAMS")) != null) {
            if (!(stringExtra.length() > 0)) {
                stringExtra = null;
            }
            if (stringExtra != null) {
                bundle.putString("KEY_PARAMS_DO_ACTION_PARAMS", stringExtra);
            }
        }
        v1(ey3Var, bundle);
        Context context2 = viewGroup.getContext();
        activity = context2 instanceof Activity ? (Activity) context2 : null;
        if (activity == null || (intent3 = activity.getIntent()) == null) {
            return;
        }
        intent3.putExtra("KEY_PARAMS_DO_ACTION", 0);
    }

    public final void t1() {
        if (this.f3734d.getVisibility() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f108639q, "hidePlayTogether", null);
            LiveBottomSheetPanel liveBottomSheetPanel = this.f108640r.f113003p;
            if (liveBottomSheetPanel == null) {
                kotlin.jvm.internal.o.o("container");
                throw null;
            }
            if (liveBottomSheetPanel.isShowing) {
                LiveBottomSheetPanel.b(liveBottomSheetPanel, null, 1, null);
            }
        }
    }

    public final void u1() {
        String str = this.f108639q;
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
            ((z90.r) ((aa0.x) bv4.n0.c(aa0.x.class))).ga(new u5(this));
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
            this.f108641s = f0VarAa;
            if (f0VarAa != null) {
                com.tencent.mm.plugin.finder.live.widget.r4 r4Var = this.f108640r;
                r4Var.getClass();
                r4Var.f113005r = f0VarAa;
                Iterator it = r4Var.f112996i.iterator();
                while (it.hasNext()) {
                    ((qd2.p) it.next()).f335613f = f0VarAa;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v1(wq4.ey3 r5, android.os.Bundle r6) throws org.json.JSONException {
        /*
            r4 = this;
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.Class<zd2.v0> r0 = zd2.v0.class
            androidx.lifecycle.c1 r0 = r4.P0(r0)
            zd2.v0 r0 = (zd2.v0) r0
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r0 = r0.p4()
            java.lang.String r1 = r4.f108639q
            r2 = 0
            if (r0 == 0) goto L4e
            x52.nl r0 = x52.nl.f420402a
            o32.g r0 = x52.nl.f420481j6
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r3 = 2
            if (r0 == r3) goto L4e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "[showPlayTogether] scene = "
            r0.<init>(r3)
            r0.append(r5)
            java.lang.String r3 = ", param = "
            r0.append(r3)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.lang.Class<y62.sg> r0 = y62.sg.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r0 = r4.T0(r0)
            y62.sg r0 = (y62.sg) r0
            if (r0 == 0) goto L60
            r0.X3(r5, r6)
            goto L60
        L4e:
            java.lang.String r5 = "showPlayTogether"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r2)
            r5 = 0
            r4.K0(r5)
            com.tencent.mm.plugin.finder.live.widget.r4 r6 = r4.f108640r
            r0 = 3
            com.tencent.mm.plugin.finder.live.widget.r4.h(r6, r5, r5, r0, r2)
            r4.u1()
        L60:
            long r5 = com.tencent.mm.plugin.finder.assist.x2.f97170b
            r0 = 18
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 != 0) goto L81
            com.tencent.mm.plugin.finder.assist.x2 r5 = com.tencent.mm.plugin.finder.assist.x2.f97169a
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            java.lang.String r0 = "type"
            r1 = 4
            r6.put(r0, r1)
            java.lang.String r6 = r6.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.o.f(r6, r0)
            r5.e(r6)
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.v5.v1(wq4.ey3, android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        com.tencent.mm.plugin.finder.live.widget.r4 r4Var = this.f108640r;
        i iVar = r4Var.f112990c;
        ((zd2.v0) iVar.P0(zd2.v0.class)).W5.observe(iVar, new com.tencent.mm.plugin.finder.live.widget.m4(r4Var));
    }
}
