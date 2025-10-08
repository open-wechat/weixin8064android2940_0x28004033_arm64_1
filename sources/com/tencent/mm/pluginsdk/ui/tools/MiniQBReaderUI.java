package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.ValueCallback;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MiniQbFloatBallMenuActionEvent;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.handoff.model.HandOffFile;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.ui;
import com.tencent.mm.ui.vd;
import dl.tj;

@tw4.a(3)
/* loaded from: classes6.dex */
public class MiniQBReaderUI extends MMSecDataActivity implements n3 {
    public static final /* synthetic */ int Q = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f180957n;

    /* renamed from: q, reason: collision with root package name */
    public vx4.b f180960q;

    /* renamed from: r, reason: collision with root package name */
    public ly4.b f180961r;

    /* renamed from: s, reason: collision with root package name */
    public ly4.a f180962s;

    /* renamed from: v, reason: collision with root package name */
    public boolean f180965v;

    /* renamed from: w, reason: collision with root package name */
    public HandOffFile f180966w;

    /* renamed from: e, reason: collision with root package name */
    public long f180951e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f180952f = "";

    /* renamed from: g, reason: collision with root package name */
    public boolean f180953g = false;

    /* renamed from: h, reason: collision with root package name */
    public String f180954h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f180955i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f180956m = "";

    /* renamed from: o, reason: collision with root package name */
    public String f180958o = "";

    /* renamed from: p, reason: collision with root package name */
    public final String f180959p = Integer.toString(hashCode());

    /* renamed from: t, reason: collision with root package name */
    public boolean f180963t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f180964u = false;

    /* renamed from: x, reason: collision with root package name */
    public boolean f180967x = false;

    /* renamed from: y, reason: collision with root package name */
    public int f180968y = 0;

    /* renamed from: z, reason: collision with root package name */
    public boolean f180969z = false;
    public boolean A = false;
    public View B = null;
    public w5 C = null;
    public com.tencent.mm.pluginsdk.model.j2 D = null;
    public com.tencent.mm.pluginsdk.model.d2 E = null;
    public final IListener F = new AnonymousClass1(com.tencent.mm.app.b0.f50648d);
    public final ValueCallback G = new o4(this);
    public oc0.v H = null;
    public final ValueCallback I = new q4(this);

    /* renamed from: J, reason: collision with root package name */
    public String f180950J = null;
    public AppBrandOpenMaterialCollection K = null;
    public ra1.v0 L = null;
    public ra1.z0 M = null;
    public ra1.w0 N = null;
    public boolean P = false;

    /* renamed from: com.tencent.mm.pluginsdk.ui.tools.MiniQBReaderUI$1, reason: invalid class name */
    public class AnonymousClass1 extends IListener<MiniQbFloatBallMenuActionEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1644922434;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0180  */
        @Override // com.tencent.mm.sdk.event.IListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean callback(com.tencent.mm.sdk.event.IEvent r20) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 418
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.tools.MiniQBReaderUI.AnonymousClass1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
        }
    }

    public static oc0.v M6(MiniQBReaderUI miniQBReaderUI, boolean z16) {
        oc0.v vVar;
        if (!z16 && (vVar = miniQBReaderUI.H) != null) {
            return vVar;
        }
        oc0.v vVar2 = miniQBReaderUI.H;
        if (vVar2 != null) {
            vVar2.f317779a = true;
        }
        p4 p4Var = new p4(miniQBReaderUI);
        miniQBReaderUI.H = p4Var;
        return p4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N6(com.tencent.mm.pluginsdk.ui.tools.v4 r7) {
        /*
            r6 = this;
            java.lang.Class<com.tencent.mm.plugin.appbrand.service.m4> r0 = com.tencent.mm.plugin.appbrand.service.m4.class
            bv4.m r0 = bv4.n0.c(r0)
            com.tencent.mm.plugin.appbrand.service.m4 r0 = (com.tencent.mm.plugin.appbrand.service.m4) r0
            r1 = 0
            java.lang.String r2 = "MicroMsg.MiniQBReaderUI"
            if (r0 != 0) goto L15
            java.lang.String r0 = "prepareServiceAndMaterialModel, openMaterialService is null"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r0, r1)
        L13:
            r4 = r1
            goto L42
        L15:
            ta1.g r3 = ta1.g.ATTACH
            ra1.p r0 = (ra1.p) r0
            boolean r3 = r0.Ba(r3)
            if (r3 != 0) goto L26
            java.lang.String r0 = "prepareServiceAndMaterialModel, openMaterialService is not enabled"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            goto L13
        L26:
            java.lang.String r3 = r6.f180954h
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r3 == 0) goto L35
            java.lang.String r0 = "prepareServiceAndMaterialModel, filePath is empty"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            goto L13
        L35:
            java.lang.String r3 = r6.f180954h
            java.lang.String r4 = r6.f180955i
            com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel r3 = com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel.b(r3, r4)
            android.util.Pair r4 = new android.util.Pair
            r4.<init>(r0, r3)
        L42:
            if (r4 != 0) goto L4a
            java.lang.String r7 = "doSomeOpenMaterialTask, serviceAndMaterialModel is null"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r7, r1)
            return
        L4a:
            java.lang.Object r0 = r4.first
            com.tencent.mm.plugin.appbrand.service.m4 r0 = (com.tencent.mm.plugin.appbrand.service.m4) r0
            java.lang.Object r3 = r4.second
            com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel r3 = (com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel) r3
            java.lang.String r4 = r6.f180954h
            if (r4 == 0) goto L6d
            java.lang.String r5 = r6.f180950J
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L6d
            com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection r4 = r6.K
            if (r4 == 0) goto L6d
            java.lang.String r3 = "doSomeOpenMaterialTask, already fetchOpenMaterials"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
            com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection r1 = r6.K
            r7.a(r6, r0, r1)
            return
        L6d:
            com.tencent.mm.pluginsdk.ui.tools.u4 r1 = new com.tencent.mm.pluginsdk.ui.tools.u4
            r1.<init>(r6, r3, r0, r7)
            ra1.p r0 = (ra1.p) r0
            r0.ma(r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.tools.MiniQBReaderUI.N6(com.tencent.mm.pluginsdk.ui.tools.v4):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O6() {
        /*
            Method dump skipped, instructions count: 575
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.tools.MiniQBReaderUI.O6():void");
    }

    public final void P6(int i16) {
        ra1.w0 w0Var = this.N;
        if (w0Var != null) {
            ((va1.f) w0Var).d();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "tryReportOpenMaterialEntranceExposure, openMaterialReporter is null", null);
        if (10 > i16) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            s4 s4Var = new s4(this, i16 + 1);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(s4Var, 100L, false);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.n3
    public lw.g0 b5() {
        return new lw.g0(true, "", "", "", false, false);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        vx4.b bVar = this.f180960q;
        if (bVar == null) {
            super.finish();
            return;
        }
        bVar.w1();
        if (!this.f180960q.v2()) {
            super.finish();
        } else {
            xh1.m.e(this);
            this.f180960q.i2(new Runnable() { // from class: com.tencent.mm.pluginsdk.ui.tools.MiniQBReaderUI$$b
                @Override // java.lang.Runnable
                public final void run() {
                    super/*com.tencent.mm.ui.vas.VASActivity*/.finish();
                }
            });
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 2;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).getClass();
        f.h(this, i16, i17, intent, true, R.string.brq, R.string.brr, 1);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f180954h = getIntent().getStringExtra("file_path");
        N6(new z4(null));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "onCreate filePath:%s %s", this.f180954h, toString());
        MiniQbFloatBallMenuActionEvent miniQbFloatBallMenuActionEvent = new MiniQbFloatBallMenuActionEvent();
        tj tjVar = miniQbFloatBallMenuActionEvent.f51842g;
        tjVar.f214162a = 3;
        tjVar.f214163b = getIntent().getStringExtra("file_path");
        miniQbFloatBallMenuActionEvent.b(Looper.getMainLooper());
        ((rd5.t0) rd5.t0.f344539d).j(new m4(this), 300L);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "onDestroy %s", toString());
        com.tencent.mm.xwebutil.i.a(this, this.f180959p, this.f180954h);
        if (ui.b(this)) {
            ui.d(MiniQBReaderUI.class, 0);
        }
        super.onDestroy();
        IListener iListener = this.F;
        if (iListener != null) {
            iListener.dead();
        }
        ly4.b bVar = this.f180961r;
        if (bVar != null) {
            bVar.getClass();
        }
        vx4.b bVar2 = this.f180960q;
        if (bVar2 != null) {
            bVar2.r2();
        }
        if (this.f180966w != null) {
            ((mx2.i) bv4.n0.c(mx2.i.class)).j8(this.f180966w);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        ly4.b bVar;
        if (i16 == 4 && (bVar = this.f180961r) != null && bVar.U(2, bVar.f301419y)) {
            return true;
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "onNewIntent %s", toString());
        setIntent(intent);
        String stringExtra = getIntent().getStringExtra("file_path");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "onNewIntent() newFilePath:%s filePath:%s", stringExtra, this.f180954h);
        if (com.tencent.mm.sdk.platformtools.x8.D0(stringExtra, this.f180954h)) {
            return;
        }
        this.f180963t = false;
        com.tencent.mm.xwebutil.i.a(this, this.f180959p, this.f180954h);
        ly4.b bVar = this.f180961r;
        if (bVar != null) {
            bVar.A();
            this.f180961r.getClass();
        }
        vx4.b bVar2 = this.f180960q;
        if (bVar2 != null) {
            bVar2.F1();
            this.f180960q.r2();
        }
        O6();
        N6(new z4(null));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "onPause %s", toString());
        super.onPause();
        ly4.b bVar = this.f180961r;
        if (bVar != null) {
            this.P = false;
            bVar.A();
        }
        vx4.b bVar2 = this.f180960q;
        if (bVar2 != null) {
            bVar2.F1();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "onResume %s", toString());
        super.onResume();
        vx4.b bVar = this.f180960q;
        if (bVar != null) {
            bVar.E1();
        }
        ly4.b bVar2 = this.f180961r;
        if (bVar2 != null) {
            bVar2.z();
        } else {
            this.P = true;
        }
        if (this.f180969z) {
            if (this.A) {
                O6();
                this.A = false;
            }
            vd.g(getTaskId(), this.f180968y);
            this.f180969z = false;
        }
    }
}
