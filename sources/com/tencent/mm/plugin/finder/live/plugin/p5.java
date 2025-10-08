package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ViewGroup;
import wq4.oj1;

/* loaded from: classes.dex */
public final class p5 extends i {

    /* renamed from: p */
    public final Activity f107787p;

    /* renamed from: q */
    public com.tencent.mm.plugin.finder.live.widget.w3 f107788q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        Context context = root.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        this.f107787p = (Activity) context;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // aj0.a
    public void J0() throws Resources.NotFoundException {
        s1(this.f107787p.getIntent());
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 7) {
            s1(this.f107787p.getIntent());
        } else {
            if (iOrdinal != 215) {
                return;
            }
            t1(bundle);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        com.tencent.mm.plugin.finder.live.widget.w3 w3Var = this.f107788q;
        if (w3Var != null) {
            w3Var.f113501b.i();
            w3Var.f113502c.f111805J = null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void k1(Intent intent) throws Resources.NotFoundException {
        s1(intent);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1(Intent intent) throws Resources.NotFoundException {
        com.tencent.mm.plugin.finder.live.widget.fe feVar;
        if (intent == null) {
            return;
        }
        boolean z16 = false;
        if (intent.getIntExtra("KEY_PARAMS_DO_ACTION", 0) == 2) {
            intent.removeExtra("KEY_PARAMS_DO_ACTION");
            if (this.f107788q == null) {
                com.tencent.mm.plugin.finder.live.widget.w3 w3Var = new com.tencent.mm.plugin.finder.live.widget.w3(this.f107787p, this.f3734d, S0());
                this.f107788q = w3Var;
                w3Var.f113501b.a(this);
            }
            oj1 oj1Var = ((zd2.f2) P0(zd2.f2.class)).f443767g;
            if (oj1Var != null && oj1Var.getBoolean(1)) {
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.plugin.finder.live.widget.w3 w3Var2 = this.f107788q;
                if (w3Var2 != null) {
                    w3Var2.c(true);
                    return;
                }
                return;
            }
            com.tencent.mm.plugin.finder.live.widget.w3 w3Var3 = this.f107788q;
            if (w3Var3 == null || (feVar = w3Var3.f113502c) == null) {
                return;
            }
            feVar.R();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t1(android.os.Bundle r5) throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            com.tencent.mm.plugin.finder.live.widget.w3 r0 = r4.f107788q
            if (r0 != 0) goto L18
            com.tencent.mm.plugin.finder.live.widget.w3 r0 = new com.tencent.mm.plugin.finder.live.widget.w3
            tb2.e r1 = r4.S0()
            android.app.Activity r2 = r4.f107787p
            android.view.ViewGroup r3 = r4.f3734d
            r0.<init>(r2, r3, r1)
            r4.f107788q = r0
            com.tencent.mm.plugin.finder.live.widget.eg r0 = r0.f113501b
            r0.a(r4)
        L18:
            com.tencent.mm.plugin.finder.live.widget.w3 r0 = r4.f107788q
            if (r0 == 0) goto L1f
            com.tencent.mm.plugin.finder.live.widget.fe r0 = r0.f113502c
            goto L20
        L1f:
            r0 = 0
        L20:
            r1 = 0
            if (r0 != 0) goto L24
            goto L30
        L24:
            if (r5 == 0) goto L2d
            java.lang.String r2 = "PARAM_FINDER_LIVE_SHOW_FANS_FROM_WISH"
            boolean r2 = r5.getBoolean(r2)
            goto L2e
        L2d:
            r2 = r1
        L2e:
            r0.T = r2
        L30:
            java.lang.Class<zd2.f2> r0 = zd2.f2.class
            androidx.lifecycle.c1 r0 = r4.P0(r0)
            zd2.f2 r0 = (zd2.f2) r0
            wq4.oj1 r0 = r0.f443767g
            if (r0 == 0) goto L44
            r2 = 1
            boolean r0 = r0.getBoolean(r2)
            if (r0 != r2) goto L44
            goto L45
        L44:
            r2 = r1
        L45:
            if (r2 == 0) goto L57
            com.tencent.mm.plugin.finder.live.widget.w3 r0 = r4.f107788q
            if (r0 == 0) goto L62
            if (r5 == 0) goto L53
            java.lang.String r1 = "PARAM_FINDER_LIVE_SHOW_FANS_MODIFY"
            boolean r1 = r5.getBoolean(r1)
        L53:
            r0.c(r1)
            goto L62
        L57:
            com.tencent.mm.plugin.finder.live.widget.w3 r5 = r4.f107788q
            if (r5 == 0) goto L62
            com.tencent.mm.plugin.finder.live.widget.fe r5 = r5.f113502c
            if (r5 == 0) goto L62
            r5.R()
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.p5.t1(android.os.Bundle):void");
    }

    @Override // aj0.a
    public void w0(boolean z16, int i16) {
        com.tencent.mm.plugin.finder.live.widget.w3 w3Var = this.f107788q;
        if (w3Var != null) {
            w3Var.a(i16, z16);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        com.tencent.mm.plugin.finder.live.widget.w3 w3Var = this.f107788q;
        if (w3Var != null) {
            w3Var.f113501b.a(this);
        }
    }
}
