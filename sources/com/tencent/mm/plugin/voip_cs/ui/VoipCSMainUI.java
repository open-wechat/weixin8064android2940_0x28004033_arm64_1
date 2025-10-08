package com.tencent.mm.plugin.voip_cs.ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Looper;
import android.view.KeyEvent;
import android.widget.TextView;
import be4.d;
import be4.g;
import be4.p;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StartVoipCSResultEvent;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.network.s0;
import com.tencent.mm.plugin.appbrand.jsapi.pay.e2;
import com.tencent.mm.plugin.voip.model.b2;
import com.tencent.mm.plugin.voip_cs.model.f;
import com.tencent.mm.plugin.voip_cs.model.i;
import com.tencent.mm.plugin.voip_cs.model.l;
import com.tencent.mm.plugin.voip_cs.ui.VoipCSMainUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import dl.nx;
import eo.e;
import eo.g0;
import h70.j;
import j61.w0;
import java.io.IOException;
import kotlin.jvm.internal.o;
import mf1.h;
import od4.k0;
import pp4.u;
import rd5.t0;
import rg0.j1;
import s3.j0;
import tw4.a;
import tw4.e1;
import wd4.c;
import wk.w;
import yd4.m;
import yd4.n;
import zd4.b;

@a(3)
/* loaded from: classes13.dex */
public class VoipCSMainUI extends MMActivity implements f, b {
    public static final /* synthetic */ int B = 0;

    /* renamed from: e */
    public n f167214e;

    /* renamed from: f */
    public c f167215f;

    /* renamed from: g */
    public yd4.a f167216g;

    /* renamed from: h */
    public e f167217h;

    /* renamed from: i */
    public String f167218i = "";

    /* renamed from: m */
    public String f167219m = "";

    /* renamed from: n */
    public String f167220n = "";

    /* renamed from: o */
    public String f167221o = "";

    /* renamed from: p */
    public String f167222p = "";

    /* renamed from: q */
    public String f167223q = "";

    /* renamed from: r */
    public String f167224r = "";

    /* renamed from: s */
    public String f167225s = "";

    /* renamed from: t */
    public boolean f167226t = false;

    /* renamed from: u */
    public String f167227u = a3.f181960a.getString(R.string.kb6);

    /* renamed from: v */
    public CharSequence f167228v = a3.f181960a.getString(R.string.kb6);

    /* renamed from: w */
    public CharSequence f167229w = a3.f181960a.getString(R.string.kb0);

    /* renamed from: x */
    public final e4 f167230x = new e4(Looper.getMainLooper(), (d4) new p(this), true);

    /* renamed from: y */
    public final BroadcastReceiver f167231y = new be4.b(this);

    /* renamed from: z */
    public l5 f167232z = new l5() { // from class: be4.a$$a
        @Override // com.tencent.mm.sdk.platformtools.l5
        public final void a(int i16) {
            int i17 = VoipCSMainUI.B;
            VoipCSMainUI voipCSMainUI = this.f14825a;
            voipCSMainUI.getClass();
            if (i16 == 2) {
                m2.j("MicroMsg.voipcs.VoipCSMainUI", " phone is talking ! exist voipcs !", null);
                com.tencent.mm.plugin.voip_cs.model.g.aa().f167194w = 4;
                voipCSMainUI.M6(7);
            }
        }
    };
    public final s0 A = new g(this);

    public final boolean K6() {
        ((g70.f) ((j) n0.c(j.class))).getClass();
        if (!u.a(this, "android.permission.RECORD_AUDIO", 82, "", "")) {
            m2.j("MicroMsg.voipcs.VoipCSMainUI", "has not audio record premission!", null);
            return false;
        }
        ((g70.f) ((j) n0.c(j.class))).getClass();
        boolean zA = u.a(this, "android.permission.CAMERA", 19, "", "");
        boolean z16 = x8.f182599a;
        if (zA) {
            return true;
        }
        m2.j("MicroMsg.voipcs.VoipCSMainUI", "has not camera  premission!", null);
        return false;
    }

    public void L6(String str, String str2) {
        String str3;
        n nVar = this.f167214e;
        boolean zEquals = nVar.G.equals("");
        VoipCSMainUI voipCSMainUI = nVar.f434999d;
        if (zEquals && x8.K0(str2)) {
            boolean z16 = voipCSMainUI.f167226t;
            TextView textView = nVar.f435006n;
            if (z16) {
                textView.setText(R.string.kap);
            } else {
                textView.setText(R.string.kao);
            }
        } else {
            nVar.i(str2);
        }
        if (nVar.F.equals("") && x8.K0(str) && ((str3 = voipCSMainUI.f167220n) == null || str3.equals(""))) {
            nVar.f435008p.setImageResource(R.drawable.bhm);
            return;
        }
        SharedPreferences sharedPreferencesD = a3.d();
        if (!x8.K0(str) && !nVar.F.equals(str)) {
            nVar.g(str);
            sharedPreferencesD.edit().putString("voip_cs_headImageUrl_" + voipCSMainUI.f167218i, str).commit();
        }
        if (x8.K0(str2) || nVar.G.equals(str2)) {
            return;
        }
        nVar.i(str2);
        sharedPreferencesD.edit().putString("voip_cs_nickname_" + voipCSMainUI.f167218i, str2).commit();
    }

    public void M6(int i16) {
        int i17 = com.tencent.mm.plugin.voip_cs.model.g.fa().f167207n;
        if (com.tencent.mm.plugin.voip_cs.model.g.fa().f167207n == 0) {
            finish();
            return;
        }
        n nVar = this.f167214e;
        if (nVar != null) {
            nVar.e(i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x032a A[Catch: all -> 0x0417, TryCatch #5 {all -> 0x0417, blocks: (B:274:0x0307, B:276:0x032a, B:278:0x0337, B:279:0x0357, B:283:0x0369, B:285:0x036f, B:300:0x039d, B:302:0x03a5, B:307:0x03d2, B:312:0x03f7, B:314:0x0413, B:308:0x03d8, B:310:0x03ec, B:311:0x03ef, B:303:0x03c8, B:286:0x037a, B:291:0x0385, B:293:0x0389, B:294:0x038e, B:298:0x0394, B:299:0x0398), top: B:361:0x0307, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:365:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N6() throws java.lang.IllegalStateException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip_cs.ui.VoipCSMainUI.N6():void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d4q;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03ce  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r13) throws java.lang.IllegalStateException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 984
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip_cs.ui.VoipCSMainUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws IllegalStateException {
        int iG;
        int iB;
        m2.j("MicroMsg.voipcs.VoipCSMainUI", "onDestroy voipcs....", null);
        e eVar = this.f167217h;
        if (eVar != null) {
            eVar.a();
        }
        StartVoipCSResultEvent startVoipCSResultEvent = new StartVoipCSResultEvent();
        int i16 = com.tencent.mm.plugin.voip_cs.model.g.fa().f167210q;
        int i17 = 4;
        nx nxVar = startVoipCSResultEvent.f52199g;
        if (i16 == -1) {
            nxVar.f213722a = 3;
        } else if (com.tencent.mm.plugin.voip_cs.model.g.fa().f167210q == 823) {
            nxVar.f213722a = 4;
        } else if (com.tencent.mm.plugin.voip_cs.model.g.fa().f167207n <= 1) {
            nxVar.f213722a = 1;
        } else if (com.tencent.mm.plugin.voip_cs.model.g.fa().f167207n >= 2) {
            nxVar.f213722a = 2;
        }
        startVoipCSResultEvent.e();
        c cVar = this.f167215f;
        cVar.getClass();
        i iVarAa = com.tencent.mm.plugin.voip_cs.model.g.aa();
        if (cVar.f391262l == null || com.tencent.mm.plugin.voip_cs.model.g.aa().D != 1) {
            iG = 0;
        } else {
            com.tencent.mm.plugin.voip.model.e eVar2 = cVar.f391262l;
            o.d(eVar2);
            iG = eVar2.g();
        }
        iVarAa.R = (int) ((cVar.g(iG) / cVar.f(iG)) * 100);
        i iVarAa2 = com.tencent.mm.plugin.voip_cs.model.g.aa();
        if (cVar.f391261k == null || com.tencent.mm.plugin.voip_cs.model.g.aa().D != 1) {
            iB = 0;
        } else {
            w wVar = cVar.f391261k;
            o.d(wVar);
            iB = wVar.b();
        }
        iVarAa2.P = iB;
        w wVar2 = cVar.f391261k;
        if (wVar2 != null) {
            wVar2.l();
        }
        com.tencent.mm.plugin.voip.model.e eVar3 = cVar.f391262l;
        if (eVar3 != null) {
            eVar3.e();
        }
        k0 k0Var = this.f167216g.f434984a;
        if (k0Var != null) {
            k0Var.f();
        }
        n nVar = this.f167214e;
        if (nVar != null) {
            if (com.tencent.mm.plugin.voip_cs.model.g.aa().f167168a == 0) {
                if (com.tencent.mm.plugin.voip_cs.model.g.fa().f167207n < 2) {
                    com.tencent.mm.plugin.voip_cs.model.g.aa().f167168a = 1;
                } else {
                    com.tencent.mm.plugin.voip_cs.model.g.aa().f167168a = 3;
                }
            }
            nVar.f435013u.g();
            nVar.f435011s.g();
            nVar.l();
            m mVar = nVar.N;
            if (mVar != null) {
                mVar.f434995e = true;
                mVar.b();
                nVar.N = null;
            }
            l lVarFa = com.tencent.mm.plugin.voip_cs.model.g.fa();
            lVarFa.getClass();
            m2.j("MicroMsg.voipcs.VoipCSService", "now stop service", null);
            j1.d().s(823, lVarFa);
            j1.d().s(106, lVarFa);
            j1.d().s(818, lVarFa);
            j1.d().s(com.tencent.mm.plugin.appbrand.jsapi.share.g.CTRL_INDEX, lVarFa);
            j1.d().s(e2.CTRL_INDEX, lVarFa);
            j1.d().s(312, lVarFa);
            lVarFa.f167207n = 3;
            if (lVarFa.f167210q != 823) {
                j1.d().a(w0.CTRL_INDEX, lVarFa);
                int i18 = lVarFa.f167203g;
                if (i18 == 0) {
                    i17 = 1;
                } else if (i18 == 2) {
                    i17 = 2;
                } else if (i18 == 3) {
                    i17 = 3;
                }
                m2.j("MicroMsg.voipcs.VoipCSService", "start netscene hangup for username:" + lVarFa.f167208o + ",inviteId\uff1a" + com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.f166844u + ",csroomId:" + com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.f166835r + ",roomkey:" + com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.f166841t + ",reason:" + i17, null);
                j1.d().g(new ae4.a(com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.f166844u, com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.f166835r, com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.f166841t, lVarFa.f167208o, i17));
            }
            lVarFa.f167212s.d();
            lVarFa.f167213t.d();
            lVarFa.f167201e = 0;
            lVarFa.f167202f = 0;
            lVarFa.f167203g = 0;
            lVarFa.f167204h = 0;
            lVarFa.f167205i = null;
            lVarFa.f167206m = 0;
            lVarFa.f167207n = 0;
            lVarFa.f167208o = "";
            lVarFa.f167210q = 0;
            lVarFa.f167211r = 999;
            zd4.c cVarDa = com.tencent.mm.plugin.voip_cs.model.g.da();
            cVarDa.getClass();
            m2.j("MicroMsg.VoipCSEngine", "now stop engine", null);
            com.tencent.mm.plugin.voip_cs.model.a aVar = cVarDa.f444390a;
            aVar.C(true);
            com.tencent.mm.plugin.voip_cs.model.g.aa().a();
            l lVarFa2 = com.tencent.mm.plugin.voip_cs.model.g.fa();
            lVarFa2.getClass();
            j1.d().a(312, lVarFa2);
            j1.d().g(new ae4.e(com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.f166835r, com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.f166841t));
            aVar.D();
            b2.a().e();
            b2.a().b(null);
        }
        this.f167214e = null;
        c cVar2 = this.f167215f;
        cVar2.getClass();
        h.x(cVar2, 0, null, 2, null);
        cVar2.p("voipcs");
        a3.f181960a.unregisterReceiver(this.f167231y);
        j1.n().d(this.A);
        e4 e4Var = this.f167230x;
        if (e4Var != null) {
            e4Var.d();
        }
        ((x) ((ed3.h) ((gd3.j) n0.c(gd3.j.class))).f220517d).f(44);
        if (this.f167232z != null) {
            ((p5) n0.c(p5.class)).ga(this.f167232z);
            this.f167232z = null;
        }
        this.f167215f.getClass();
        nf1.f.f310832h.m("voipcs");
        this.f167215f = null;
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            return true;
        }
        if (i16 == 25) {
            sn.a.a(this.f167215f.c(), this.f167215f.D(this.f167216g.f434984a != null ? !r5.f318807e : true), -1, 5);
            return true;
        }
        if (i16 != 24) {
            return super.onKeyDown(i16, keyEvent);
        }
        sn.a.a(this.f167215f.c(), this.f167215f.D(this.f167216g.f434984a != null ? !r5.f318807e : true), 1, 5);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        k0 k0Var = this.f167216g.f434984a;
        if (!(k0Var != null ? !k0Var.f318807e : true) && k0Var != null) {
            k0Var.f();
        }
        int i16 = com.tencent.mm.plugin.voip_cs.model.g.fa().f167207n;
        e4 e4Var = this.f167230x;
        if (i16 == 1 || com.tencent.mm.plugin.voip_cs.model.g.fa().f167207n == 2) {
            Intent intent = new Intent(a3.f181960a, (Class<?>) VoipCSMainUI.class);
            intent.putExtra("voipCSBizId", this.f167218i);
            intent.putExtra("voipCSAppId", this.f167219m);
            intent.putExtra("voipCSScene", this.f167224r);
            intent.putExtra("voipCSType", this.f167225s);
            intent.putExtra("voipCSAllowBackCamera", this.f167221o);
            intent.putExtra("voipCSShowOther", this.f167222p);
            intent.putExtra("voipCSAvatarUrl", this.f167220n);
            intent.putExtra("voipCSContext", this.f167223q);
            intent.putExtra("launch_from_appbrand", this.f167226t);
            PendingIntent activity = PendingIntent.getActivity(a3.f181960a, 44, intent, g0.a(134217728));
            j0 j0Var = new j0(a3.f181960a, "reminder_channel_id");
            j0Var.m(this.f167228v);
            j0Var.B.when = System.currentTimeMillis();
            j0Var.g(this.f167229w);
            j0Var.f(this.f167227u);
            j0Var.f351597g = activity;
            j0Var.h(2, true);
            Notification notificationC = j0Var.c();
            notificationC.icon = R.drawable.c7v;
            notificationC.flags |= 32;
            ((x) ((ed3.h) ((gd3.j) n0.c(gd3.j.class))).f220517d).m(44, notificationC, false);
            if (e4Var != null && e4Var.e()) {
                e4Var.c(5000L, 5000L);
            }
        } else {
            ((x) ((ed3.h) ((gd3.j) n0.c(gd3.j.class))).f220517d).f(44);
            if (e4Var != null) {
                e4Var.d();
            }
        }
        this.f167214e.l();
        this.f167214e.A = true;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) throws IllegalStateException, IOException {
        if (strArr == null || strArr.length == 0 || iArr == null || iArr.length == 0) {
            m2.e("MicroMsg.voipcs.VoipCSMainUI", "[voip_cs]onRequestPermissionsResult %d data is invalid", Integer.valueOf(i16));
            return;
        }
        int i17 = iArr[0];
        Thread.currentThread().getId();
        int i18 = R.string.hhn;
        if (i16 == 19) {
            if (iArr[0] == 0) {
                N6();
                return;
            }
            if ("android.permission.CAMERA".equals(strArr[0])) {
                i18 = R.string.hh8;
            }
            e1.B(this, getString(i18), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new be4.e(this), new be4.f(this));
            return;
        }
        if (i16 != 82) {
            return;
        }
        if (iArr[0] != 0) {
            e1.B(this, getString(R.string.hhn), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new be4.c(this), new d(this));
            return;
        }
        ((g70.f) ((j) n0.c(j.class))).getClass();
        if (u.a(this, "android.permission.CAMERA", 19, "", "")) {
            N6();
        }
    }

    @Override // android.app.Activity
    public void onRestart() throws IllegalStateException, IOException {
        m2.j("MicroMsg.voipcs.VoipCSMainUI", "onRestart voipcs....", null);
        super.onRestart();
        if (K6() && com.tencent.mm.plugin.voip_cs.model.g.fa().f167207n <= 1) {
            N6();
        }
        n nVar = this.f167214e;
        if (nVar != null) {
            nVar.A = false;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws IllegalStateException, IOException {
        m2.j("MicroMsg.voipcs.VoipCSMainUI", "onResume voipcs....", null);
        super.onResume();
        n nVar = this.f167214e;
        if (nVar != null) {
            nVar.A = false;
            if (com.tencent.mm.plugin.voip_cs.model.g.fa().f167207n > 1) {
                N6();
                String str = this.f167222p;
                if (str != null && str.equals("1")) {
                    n nVar2 = this.f167214e;
                    m mVar = nVar2.N;
                    if (mVar != null) {
                        mVar.f434995e = true;
                        mVar.b();
                        nVar2.N = null;
                    }
                    nVar2.N = new m(nVar2);
                    ((t0) t0.f344539d).g(nVar2.N);
                }
            }
        }
        e4 e4Var = this.f167230x;
        if (e4Var != null) {
            e4Var.d();
        }
        ((x) ((ed3.h) ((gd3.j) n0.c(gd3.j.class))).f220517d).f(44);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }
}
