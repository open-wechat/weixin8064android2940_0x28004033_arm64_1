package com.tencent.mm.plugin.appbrand.floatball;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.plugin.appbrand.xb;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.p2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class n extends wh1.t {

    /* renamed from: m, reason: collision with root package name */
    public final k6 f73699m;

    public n(Activity activity, k6 k6Var) {
        super(activity);
        this.f73699m = k6Var;
        k6Var.E.f73846a.add(new m(this));
    }

    @Override // wh1.t, wh1.w
    public boolean c() {
        boolean z16;
        k6 k6Var = this.f73699m;
        if (k6Var != null ? k6Var.L1() : false) {
            return false;
        }
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        p2 p2Var = p2.INSTANCE;
        synchronized (p2Var) {
            z16 = p2Var.f90605d;
        }
        return (z16 || ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).aa()) ? false : true;
    }

    @Override // wh1.t, wh1.w
    public boolean f() {
        if (i()) {
            return false;
        }
        k6 k6Var = this.f73699m;
        if (k6Var != null) {
            u uVar = k6Var.f79166n2;
            if ((uVar != null ? uVar.f73717d : null) != null) {
                u uVar2 = k6Var.f79166n2;
                if ((uVar2 != null ? uVar2.f73717d : null).R1()) {
                    return false;
                }
            }
        }
        return fa1.b.a();
    }

    @Override // wh1.t, wh1.w
    public Activity getActivity() {
        k6 k6Var = this.f73699m;
        if (k6Var == null) {
            return null;
        }
        return k6Var.U();
    }

    @Override // wh1.t, wh1.w
    public Bitmap getBitmap() {
        k6 k6Var = this.f73699m;
        if (k6Var != null) {
            try {
                if (k6Var.d0() != null && k6Var.d0().getCurrentPage() != null && k6Var.d0().getCurrentPage().getCurrentPageView() != null) {
                    return k6Var.d0().getCurrentPage().getCurrentPageView().Z0();
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrandFloatBallPageAdapter", e16, "appbrand getBitmap fail exception:%s", e16.getMessage());
            }
        }
        return super.getBitmap();
    }

    @Override // wh1.t, wh1.w
    public View getContentView() {
        k6 k6Var = this.f73699m;
        if (k6Var != null) {
            return k6Var.f70478r;
        }
        return null;
    }

    @Override // wh1.t, wh1.w
    public View getMaskView() {
        return getContentView();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    @Override // wh1.t, wh1.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean i() {
        /*
            r3 = this;
            com.tencent.mm.plugin.appbrand.k6 r0 = r3.f73699m
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r1 = r0.a0()
            boolean r1 = r1.f72885x2
            r2 = 0
            if (r1 == 0) goto L20
            com.tencent.mm.plugin.appbrand.xb r0 = r0.f70464e
            if (r0 == 0) goto L17
            int r0 = r0.getStackSize()
            r1 = 1
            if (r0 != r1) goto L17
            goto L18
        L17:
            r1 = r2
        L18:
            if (r1 != 0) goto L1b
            return r2
        L1b:
            boolean r0 = fa1.b.a()
            return r0
        L20:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.floatball.n.i():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    @Override // wh1.t, wh1.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean j() {
        /*
            r3 = this;
            com.tencent.mm.plugin.appbrand.k6 r0 = r3.f73699m
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r1 = r0.a0()
            boolean r1 = r1.f72885x2
            r2 = 0
            if (r1 == 0) goto L20
            com.tencent.mm.plugin.appbrand.xb r0 = r0.f70464e
            if (r0 == 0) goto L17
            int r0 = r0.getStackSize()
            r1 = 1
            if (r0 != r1) goto L17
            goto L18
        L17:
            r1 = r2
        L18:
            if (r1 != 0) goto L1b
            return r2
        L1b:
            boolean r0 = fa1.b.a()
            return r0
        L20:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.floatball.n.j():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    @Override // wh1.t, wh1.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap n() {
        /*
            r8 = this;
            java.lang.String r0 = "MicroMsg.AppBrandFloatBallPageAdapter"
            com.tencent.mm.plugin.appbrand.k6 r1 = r8.f73699m
            if (r1 == 0) goto Lab
            com.tencent.mm.plugin.appbrand.page.l5 r2 = r1.d0()     // Catch: java.lang.Exception -> L9d
            if (r2 == 0) goto Lab
            com.tencent.mm.plugin.appbrand.page.l5 r2 = r1.d0()     // Catch: java.lang.Exception -> L9d
            com.tencent.mm.plugin.appbrand.page.u2 r2 = r2.getCurrentPage()     // Catch: java.lang.Exception -> L9d
            if (r2 == 0) goto Lab
            com.tencent.mm.plugin.appbrand.page.l5 r2 = r1.d0()     // Catch: java.lang.Exception -> L9d
            com.tencent.mm.plugin.appbrand.page.u2 r2 = r2.getCurrentPage()     // Catch: java.lang.Exception -> L9d
            com.tencent.mm.plugin.appbrand.page.p5 r2 = r2.getCurrentPageView()     // Catch: java.lang.Exception -> L9d
            if (r2 == 0) goto Lab
            com.tencent.mm.plugin.appbrand.page.l5 r2 = r1.d0()     // Catch: java.lang.Exception -> L9d
            com.tencent.mm.plugin.appbrand.page.u2 r2 = r2.getCurrentPage()     // Catch: java.lang.Exception -> L9d
            com.tencent.mm.plugin.appbrand.page.p5 r2 = r2.getCurrentPageView()     // Catch: java.lang.Exception -> L9d
            java.lang.String r2 = r2.g1()     // Catch: java.lang.Exception -> L9d
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r2)     // Catch: java.lang.Exception -> L9d
            r4 = 1
            java.lang.String r5 = "portrait"
            if (r3 == 0) goto L40
        L3e:
            r2 = r5
            goto L66
        L40:
            java.lang.String r3 = "appBrandRuntime orientation:%s,isGame:%b"
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> L9d
            r7 = 0
            r6[r7] = r2     // Catch: java.lang.Exception -> L9d
            boolean r7 = r1.L1()     // Catch: java.lang.Exception -> L9d
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)     // Catch: java.lang.Exception -> L9d
            r6[r4] = r7     // Catch: java.lang.Exception -> L9d
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r6)     // Catch: java.lang.Exception -> L9d
            java.lang.String r3 = "auto"
            boolean r3 = r3.equals(r2)     // Catch: java.lang.Exception -> L9d
            if (r3 != 0) goto L3e
            java.lang.String r3 = "UNSPECIFIED"
            boolean r3 = r3.equalsIgnoreCase(r2)     // Catch: java.lang.Exception -> L9d
            if (r3 == 0) goto L66
            goto L3e
        L66:
            boolean r3 = r1.L1()     // Catch: java.lang.Exception -> L9d
            if (r3 != 0) goto L71
            android.graphics.Bitmap r1 = r1.b2(r4)     // Catch: java.lang.Exception -> L9d
            goto L75
        L71:
            android.graphics.Bitmap r1 = r8.getBitmap()     // Catch: java.lang.Exception -> L9d
        L75:
            if (r1 != 0) goto L79
            r0 = 0
            return r0
        L79:
            boolean r2 = r5.equals(r2)     // Catch: java.lang.Exception -> L9d
            if (r2 == 0) goto L98
            int r2 = r1.getWidth()     // Catch: java.lang.Exception -> L9d
            float r2 = (float) r2     // Catch: java.lang.Exception -> L9d
            r3 = 1061997773(0x3f4ccccd, float:0.8)
            float r2 = r2 / r3
            int r2 = (int) r2     // Catch: java.lang.Exception -> L9d
            int r5 = r1.getHeight()     // Catch: java.lang.Exception -> L9d
            float r5 = (float) r5     // Catch: java.lang.Exception -> L9d
            float r5 = r5 / r3
            int r3 = (int) r5     // Catch: java.lang.Exception -> L9d
            android.graphics.Bitmap r2 = android.graphics.Bitmap.createScaledBitmap(r1, r2, r3, r4)     // Catch: java.lang.Exception -> L9d
            r1.recycle()     // Catch: java.lang.Exception -> L9d
            return r2
        L98:
            android.graphics.Bitmap r0 = fa1.e.u(r1)     // Catch: java.lang.Exception -> L9d
            return r0
        L9d:
            r1 = move-exception
            java.lang.String r2 = r1.getMessage()
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "appbrand getBitmap fail exception:%s"
            com.tencent.mm.sdk.platformtools.m2.n(r0, r1, r3, r2)
        Lab:
            android.graphics.Bitmap r0 = r8.getBitmap()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.floatball.n.n():android.graphics.Bitmap");
    }

    @Override // wh1.t, wh1.w
    public boolean p() {
        return true;
    }

    @Override // wh1.t, wh1.w
    public void q(boolean z16) {
        k6 k6Var = this.f73699m;
        if (k6Var != null) {
            if (getActivity() instanceof AppBrandUI) {
                ((AppBrandUI) getActivity()).B = !z16;
            }
            k6Var.a2();
        }
    }

    @Override // wh1.t, wh1.w
    public boolean r() {
        xb xbVar = this.f73699m.f70464e;
        return xbVar != null && xbVar.getStackSize() == 1;
    }

    @Override // wh1.t, wh1.w
    public boolean t() {
        return false;
    }
}
