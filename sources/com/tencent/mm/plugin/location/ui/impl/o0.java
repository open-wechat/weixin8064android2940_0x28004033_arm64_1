package com.tencent.mm.plugin.location.ui.impl;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.PowerManager;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.plugin.location.ui.ShareHeader;
import com.tencent.mm.plugin.location.ui.TipSayingWidget;
import com.tencent.mm.plugin.location.ui.VolumeMeter;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import tw4.m9;

/* loaded from: classes13.dex */
public class o0 extends p2 implements b13.s0 {
    public Button S;
    public LocationCrossHairView T;
    public CustomIndoorPicker U;
    public View V;
    public TipSayingWidget W;
    public b13.a1 X;
    public final x03.v0 Y;
    public b13.t0 Z;

    /* renamed from: l1 */
    public PowerManager.WakeLock f136182l1;

    /* renamed from: p0 */
    public b13.m0 f136183p0;

    /* renamed from: p1 */
    public ShareHeader f136184p1;

    /* renamed from: q1 */
    public String f136185q1;

    /* renamed from: r1 */
    public long f136186r1;

    /* renamed from: s1 */
    public final x03.u0 f136187s1;

    /* renamed from: t1 */
    public final x03.t0 f136188t1;

    /* renamed from: u1 */
    public final ru0.c f136189u1;

    /* renamed from: v1 */
    public final IListener f136190v1;

    /* renamed from: w1 */
    public final HashMap f136191w1;

    /* renamed from: x0 */
    public b13.y f136192x0;

    /* renamed from: y0 */
    public final ru0.e f136193y0;

    public o0(Activity activity) {
        super(activity);
        this.f136186r1 = 0L;
        this.f136187s1 = new h0(this);
        this.f136188t1 = new i0(this);
        this.f136189u1 = new j0(this);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f136190v1 = new IListener<VoipEvent>(b0Var) { // from class: com.tencent.mm.plugin.location.ui.impl.RealTimeLocationUI$5
            {
                this.__eventId = -797557590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoipEvent voipEvent = (VoipEvent) iEvent;
                if (!rg0.j1.a()) {
                    return false;
                }
                if (voipEvent.f52286g.f214525b == 3) {
                    o0 o0Var = this.f136041d;
                    o0Var.X.e(false);
                    x03.v0 v0Var = o0Var.Y;
                    v0Var.f();
                    v0Var.a(2);
                    o0Var.f136183p0.c();
                    o0Var.f136058d.finish();
                }
                return true;
            }
        };
        this.f136191w1 = new HashMap();
        this.Y = x03.j0.sa();
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        this.f136193y0 = ru0.p.d();
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.p2
    public void A() {
        b13.a1 a1Var = this.X;
        if (a1Var != null) {
            a1Var.f10970n = false;
            a1Var.d(false);
            this.T.setSelected(false);
        }
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.p2
    public void D() {
    }

    public void I() {
        p();
        this.X.e(false);
        x03.v0 v0Var = this.Y;
        v0Var.f();
        v0Var.a(3);
        this.f136183p0.c();
        v0Var.f419294y = this.f136063i.f136134f.getZoom();
        this.f136058d.finish();
    }

    @Override // c13.e
    public boolean a(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0) {
            return false;
        }
        j();
        this.f136058d.finish();
        return true;
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.a, c13.e
    public void d() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10997, "11", 0, 0, 0);
        this.Z.a();
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.p2, c13.e
    public void e(Bundle bundle) {
        super.e(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealTimeLocationUI", "onCreate", null);
        this.f136186r1 = System.currentTimeMillis();
        this.f136190v1.alive();
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.p2, c13.e
    public void f() {
        super.f();
        x03.u0 u0Var = this.f136187s1;
        x03.v0 v0Var = this.Y;
        HashSet hashSet = v0Var.f419280h;
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference != null && weakReference.get() != null && ((x03.u0) weakReference.get()).equals(u0Var)) {
                hashSet.remove(weakReference);
                break;
            }
        }
        this.f136190v1.dead();
        v0Var.f419293x = null;
        b13.m0 m0Var = this.f136183p0;
        if (m0Var != null) {
            m0Var.f11021d = null;
            ((u34.f0) m0Var.f11036v).r(m0Var);
            VolumeMeter volumeMeter = m0Var.f11023f;
            volumeMeter.f136010n.removeCallbacks(volumeMeter);
            volumeMeter.f136010n.post(volumeMeter.B);
        }
        b13.a1 a1Var = this.X;
        if (a1Var != null) {
            synchronized (b13.a1.f10956x) {
                List list = a1Var.f10958b;
                if (list != null) {
                    ((ArrayList) list).clear();
                }
                a1Var.f10968l.clean();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealTimeLocationUI", "onDestory", null);
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.p2, c13.e
    public boolean g(int i16, KeyEvent keyEvent) {
        return true;
    }

    @Override // c13.e
    public void h() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealTimeLocationUI", "pause", null);
        m9.a(false, new Intent().putExtra("classname", o0.class.getName()));
        ru0.e eVar = this.f136074w;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.f136199J);
        }
        PowerManager.WakeLock wakeLock = this.f136182l1;
        ie0.a.c(wakeLock, "com/tencent/mm/plugin/location/ui/impl/RealTimeLocationUI", "onPause", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        wakeLock.release();
        ie0.a.f(wakeLock, "com/tencent/mm/plugin/location/ui/impl/RealTimeLocationUI", "onPause", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        x03.v0 v0Var = this.Y;
        if (!v0Var.f419286q) {
            ((ru0.p) v0Var.f419278f).k(v0Var.G);
            v0Var.f419279g.c(v0Var.H);
            v0Var.f419287r = true;
            v0Var.f419295z = true;
        }
        c13.h hVar = this.f136063i.f136134f;
        v0Var.f419289t = v0Var.f419282m;
        v0Var.f419282m = 0;
        if (v0Var.c()) {
            v0Var.C = (hVar.getMapCenterX() * 1.0d) / 1000000.0d;
            v0Var.D = (hVar.getMapCenterY() * 1.0d) / 1000000.0d;
            v0Var.E = hVar.getZoom();
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10997, "17", 0, 0, Long.valueOf(System.currentTimeMillis() - this.f136186r1));
        this.f136186r1 = System.currentTimeMillis();
        ru0.e eVar2 = this.f136193y0;
        if (eVar2 != null) {
            ((ru0.p) eVar2).k(this.f136189u1);
        }
        b13.a1 a1Var = this.X;
        if (a1Var != null) {
            a1Var.b();
        }
    }

    @Override // c13.e
    public void i() {
        boolean z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealTimeLocationUI", "resume", null);
        m9.a(true, new Intent().putExtra("classname", o0.class.getName()));
        ru0.e eVar = this.f136074w;
        if (eVar != null) {
            ((ru0.p) eVar).h(this.f136199J, true);
        }
        PowerManager.WakeLock wakeLock = this.f136182l1;
        ie0.a.c(wakeLock, "com/tencent/mm/plugin/location/ui/impl/RealTimeLocationUI", "onResume", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
        wakeLock.acquire();
        ie0.a.f(wakeLock, "com/tencent/mm/plugin/location/ui/impl/RealTimeLocationUI", "onResume", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
        x03.v0 v0Var = this.Y;
        if (v0Var.f419287r) {
            v0Var.A = System.currentTimeMillis();
            ((ru0.p) v0Var.f419278f).h(v0Var.G, true);
            v0Var.f419279g.a(v0Var.H);
        }
        v0Var.f419287r = false;
        v0Var.e();
        c13.h hVar = this.f136063i.f136134f;
        v0Var.f419282m = v0Var.f419289t;
        if (v0Var.C == -1000.0d || v0Var.D == -1000.0d || v0Var.E == -1) {
            z16 = false;
        } else {
            hVar.getIController().setCenter(v0Var.C, v0Var.D);
            hVar.getIController().setZoom(v0Var.E);
            z16 = true;
        }
        if (z16) {
            this.T.setSelected(false);
            b13.a1 a1Var = this.X;
            a1Var.f10970n = false;
            a1Var.f10962f = true;
        }
        c13.h hVar2 = this.f136063i.f136134f;
        if (v0Var.f419294y != -1) {
            hVar2.getIController().setZoom(v0Var.f419294y);
        }
        ru0.e eVar2 = this.f136193y0;
        if (eVar2 != null) {
            ((ru0.p) eVar2).h(this.f136189u1, true);
        }
        b13.a1 a1Var2 = this.X;
        if (a1Var2 != null) {
            a1Var2.c();
        }
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.p2, com.tencent.mm.plugin.location.ui.impl.a
    public void j() {
        super.j();
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.p2, com.tencent.mm.plugin.location.ui.impl.a
    public void k() {
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.a
    public int o() {
        return R.layout.ccd;
    }

    @Override // yt4.k0
    public void onBusinessPermissionDenied(String str) {
        if (str.equals(yt4.h0.LOCAION.f439632d)) {
            this.X.e(false);
            x03.v0 v0Var = this.Y;
            v0Var.f();
            v0Var.a(0);
            this.f136183p0.c();
            this.f136058d.finish();
        }
    }

    @Override // yt4.k0
    public void onBusinessPermissionGranted(String str) {
        this.f136058d.recreate();
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x02cd  */
    @Override // com.tencent.mm.plugin.location.ui.impl.p2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void y() {
        /*
            Method dump skipped, instructions count: 781
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.location.ui.impl.o0.y():void");
    }
}
