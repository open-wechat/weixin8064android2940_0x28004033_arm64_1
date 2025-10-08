package com.tencent.mm.plugin.radar.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import androidx.appcompat.app.b;
import ch3.m;
import ch3.n;
import ch3.r;
import ch3.w;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TalkRoomeStatusBarHideEvent;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.y9;
import dh3.c1;
import dh3.s;
import dh3.t;
import dh3.u;
import g70.f;
import h70.j;
import i51.c;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.cc;
import oh5.g;
import oh5.h;
import oh5.i;
import r53.i3;
import r53.q3;
import rg0.j1;
import ru0.e;
import ru0.p;
import tw4.a;
import yt4.e1;
import yt4.g0;
import yt4.h0;
import yt4.n0;

@a(19)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/radar/ui/RadarSearchUI;", "Lcom/tencent/mm/ui/MMBaseActivity;", "<init>", "()V", "plugin-radar_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class RadarSearchUI extends MMBaseActivity {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f145776i = 0;

    /* renamed from: f, reason: collision with root package name */
    public final g f145777f = h.b(i.f319905f, new c1(this, R.id.lhe));

    /* renamed from: g, reason: collision with root package name */
    public boolean f145778g = true;

    /* renamed from: h, reason: collision with root package name */
    public final int f145779h = 30764;

    public final RadarViewController F6() {
        return (RadarViewController) this.f145777f.getValue();
    }

    public final void G6() {
        if (((e1) ((n0) bv4.n0.c(n0.class))).ga(h0.LOCAION, g0.f439600h, new u(this))) {
            return;
        }
        TalkRoomeStatusBarHideEvent talkRoomeStatusBarHideEvent = new TalkRoomeStatusBarHideEvent();
        talkRoomeStatusBarHideEvent.f52225g.getClass();
        talkRoomeStatusBarHideEvent.e();
        n.f23859e = 0;
        n.f23858d = 0L;
        n.f23858d = System.currentTimeMillis();
        n.f23860f = 0;
        n.f23857c = 0L;
        n.f23855a = 0;
        n.f23856b = 0L;
        n.f23857c = System.currentTimeMillis();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(759L, 0L, 1L, false);
        if (F6().getRadarStatus() == r.f23866d || F6().getRadarStatus() == r.f23867e) {
            w wVar = F6().f145827o;
            if (wVar == null) {
                o.o("radarManager");
                throw null;
            }
            e eVar = wVar.f23879f;
            if (eVar != null) {
                ((p) eVar).i(wVar.f23892v, true);
            }
            w wVar2 = F6().f145827o;
            if (wVar2 == null) {
                o.o("radarManager");
                throw null;
            }
            wVar2.f();
            F6().p();
        }
        com.tencent.mm.plugin.report.service.c1.e(3, 10);
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String name) {
        o.g(name, "name");
        Object systemService = super.getSystemService(name);
        return (systemService == null || !o.b("layout_inflater", name)) ? systemService : ad.c((LayoutInflater) systemService);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == this.f145779h) {
            if (intent == null) {
                this.f145778g = true;
                finish();
                return;
            }
            Bundle bundleExtra = intent.getBundleExtra("result_data");
            if (bundleExtra == null || !bundleExtra.getString("go_next", "").equals("gdpr_auth_location")) {
                this.f145778g = true;
                finish();
            } else {
                j1.u().d().x(y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC, Boolean.TRUE);
                ((f) ((j) bv4.n0.c(j.class))).getClass();
                pp4.u.i(this, "android.permission.ACCESS_FINE_LOCATION", 64);
                this.f145778g = false;
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 28) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            o.f(attributes, "getAttributes(...)");
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
        View decorView = getWindow().getDecorView();
        o.f(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | c.CTRL_INDEX);
        setContentView(R.layout.cbw);
        getWindow().getDecorView().setBackgroundColor(is4.a.d(this, R.color.f35550f3));
        getWindow().setStatusBarColor(is4.a.d(this, R.color.f35550f3));
        if (i16 >= 26 && !y9.q()) {
            getWindow().setNavigationBarColor(is4.a.d(this, R.color.f35550f3));
        }
        F6().e();
        RadarViewController radarViewControllerF6 = F6();
        m mVar = radarViewControllerF6.f145828p;
        mVar.getClass();
        ((u1) ((i3) j1.s(i3.class))).fa().a(mVar);
        mVar.f23852h.alive();
        ((PluginMessengerFoundation) ((q3) bv4.n0.c(q3.class))).getClass();
        cc.f314154a.b("addcontact", mVar.f23853i, true);
        w wVar = radarViewControllerF6.f145827o;
        if (wVar == null) {
            o.o("radarManager");
            throw null;
        }
        j1.d().a(425, wVar);
        j1.d().a(602, wVar);
        Object objL = j1.u().d().l(229377, 0);
        o.e(objL, "null cannot be cast to non-null type kotlin.Int");
        j1.u().d().w(229377, Integer.valueOf(((Integer) objL).intValue() + 1));
        b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        F6().h();
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent event) {
        o.g(event, "event");
        boolean zOnKeyDown = F6().onKeyDown(i16, event);
        return zOnKeyDown ? zOnKeyDown : super.onKeyDown(i16, event);
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        TalkRoomeStatusBarHideEvent talkRoomeStatusBarHideEvent = new TalkRoomeStatusBarHideEvent();
        talkRoomeStatusBarHideEvent.f52225g.getClass();
        talkRoomeStatusBarHideEvent.e();
        if (n.f23858d != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - n.f23858d;
            if (!(jCurrentTimeMillis <= ((long) 500))) {
                int i16 = n.f23859e;
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                String str = String.format("%d", Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
                o.f(str, "format(...)");
                g0Var.kvStat(10679, str);
                n.f23855a++;
                n.f23856b += jCurrentTimeMillis;
                n.f23858d = 0L;
            }
        }
        if (n.f23857c != 0) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - n.f23857c;
            float f16 = 1000;
            int i17 = n.f23860f;
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            String str2 = String.format("%d,%d,%s,%d,%s", Arrays.copyOf(new Object[]{1, Integer.valueOf(n.f23855a), Float.valueOf((n.f23856b * 1.0f) / f16), Integer.valueOf(i17), Float.valueOf((jCurrentTimeMillis2 * 1.0f) / f16)}, 5));
            o.f(str2, "format(...)");
            g0Var2.kvStat(10676, str2);
        }
        if (F6().getRadarStatus() == r.f23866d || F6().getRadarStatus() == r.f23867e) {
            w wVar = F6().f145827o;
            if (wVar == null) {
                o.o("radarManager");
                throw null;
            }
            wVar.h();
            w wVar2 = F6().f145827o;
            if (wVar2 == null) {
                o.o("radarManager");
                throw null;
            }
            e eVar = wVar2.f23879f;
            if (eVar != null) {
                ((p) eVar).k(wVar2.f23892v);
            }
            F6().q();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        if (grantResults.length <= 0) {
            m2.j("MicroMsg.RadarSearchUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.RadarSearchUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(grantResults[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 == 64) {
            if (grantResults[0] == 0) {
                G6();
            } else {
                this.f145778g = false;
                tw4.e1.B(this, getString(R.string.hhm), getString(R.string.hht), getString(R.string.g6z), getString(R.string.hh9), false, new s(this), new t(this));
            }
        }
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f145778g) {
            Object objL = j1.u().d().l(274436, null);
            if (cv0.c.f(objL instanceof String ? (String) objL : null)) {
                ((f) ((j) bv4.n0.c(j.class))).getClass();
                if (!pp4.u.d(this, "android.permission.ACCESS_FINE_LOCATION", true)) {
                    Object objM = j1.u().d().m(y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC, Boolean.FALSE);
                    o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) objM).booleanValue()) {
                        c01.b.c(this, getString(R.string.f48233gh2, k2.d()), this.f145779h, true);
                        return;
                    } else {
                        ((f) ((j) bv4.n0.c(j.class))).getClass();
                        pp4.u.i(this, "android.permission.ACCESS_FINE_LOCATION", 64);
                        return;
                    }
                }
            } else {
                j jVar = (j) bv4.n0.c(j.class);
                String string = getString(R.string.hqv);
                ((f) jVar).getClass();
                boolean zA = pp4.u.a(this, "android.permission.ACCESS_FINE_LOCATION", 64, null, string);
                m2.j("MicroMsg.RadarSearchUI", "summerper checkPermission checkLocation[%b]", Boolean.valueOf(zA));
                if (!zA) {
                    return;
                }
            }
            G6();
        }
    }
}
