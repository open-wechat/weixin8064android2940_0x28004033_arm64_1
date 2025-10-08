package b13;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.widget.Button;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TalkRoomServerEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.location.ui.TipSayingWidget;
import com.tencent.mm.plugin.location.ui.VolumeMeter;
import com.tencent.mm.plugin.location.ui.impl.TrackPoint;
import com.tencent.mm.plugin.location_soso.ViewManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.b6;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.h6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.v5;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z5;
import com.tencent.mm.storage.d3;
import java.util.LinkedList;
import java.util.List;
import nt0.s1;
import nt0.w1;
import nt0.w6;
import nt0.x1;
import nt0.x7;

/* loaded from: classes13.dex */
public class m0 implements wv0.d, com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public Activity f11021d;

    /* renamed from: e */
    public final Button f11022e;

    /* renamed from: f */
    public VolumeMeter f11023f;

    /* renamed from: g */
    public RelativeLayout f11024g;

    /* renamed from: i */
    public String f11026i;

    /* renamed from: m */
    public String f11027m;

    /* renamed from: v */
    public final wv0.c f11036v;

    /* renamed from: w */
    public l0 f11037w;

    /* renamed from: h */
    public boolean f11025h = true;

    /* renamed from: n */
    public List f11028n = new LinkedList();

    /* renamed from: o */
    public boolean f11029o = false;

    /* renamed from: p */
    public int f11030p = 0;

    /* renamed from: q */
    public final long f11031q = 500;

    /* renamed from: r */
    public long f11032r = 0;

    /* renamed from: s */
    public final e4 f11033s = new e4(new d0(this), false);

    /* renamed from: t */
    public final e4 f11034t = new e4(new e0(this), false);

    /* renamed from: u */
    public final e4 f11035u = new e4(new f0(this), false);

    /* renamed from: x */
    public final e4 f11038x = new e4(new h0(this), true);

    public m0(Activity activity, Button button, TipSayingWidget tipSayingWidget) {
        this.f11021d = activity;
        this.f11022e = button;
        RelativeLayout relativeLayout = (RelativeLayout) activity.findViewById(R.id.p89);
        this.f11024g = relativeLayout;
        relativeLayout.setVisibility(8);
        VolumeMeter volumeMeter = (VolumeMeter) this.f11024g.findViewById(R.id.p8_);
        this.f11023f = volumeMeter;
        volumeMeter.setArchView(button);
        VolumeMeter volumeMeter2 = this.f11023f;
        if (volumeMeter2.f136010n == null) {
            volumeMeter2.f136010n = new q3("VolumeMeter_handler");
        }
        ((u34.l) ((t50.r) bv4.n0.c(t50.r.class))).getClass();
        u34.f0 f0VarGa = u34.l.ga();
        this.f11036v = f0VarGa;
        if (f0VarGa == null) {
            m2.e("MicroMsg.TalkMgr", "cannot get talkroom server", null);
        }
    }

    @Override // wv0.d
    public void H1(String str, int i16, int i17) {
        m2.f("MicroMsg.TalkMgr", "onInitFailed %s", str);
        x03.j0.sa().a(3);
        this.f11021d.finish();
    }

    @Override // wv0.d
    public void I2(String str, String str2) {
        m2.j("MicroMsg.TalkMgr", "add %s,  del %s", str, str2);
    }

    @Override // wv0.d
    public void K0(int i16, int i17, String str) {
    }

    @Override // wv0.d
    public void N4(int i16) {
        m2.j("MicroMsg.TalkMgr", "onSeizeMicFailed", null);
        if (i16 == 340) {
            if (this.f11030p != 3) {
                return;
            } else {
                this.f11030p = 4;
            }
        } else if (this.f11030p != 1) {
            return;
        } else {
            this.f11030p = 2;
        }
        a();
        Context context = a3.f181960a;
        v5 v5Var = new v5(null);
        h6 h6Var = h6.f182120a;
        kotlin.jvm.internal.o.g(context, "context");
        h6.e(context, R.string.jq4, b6.f181990e, -1, false, v5Var);
    }

    @Override // wv0.d
    public void P() {
    }

    @Override // wv0.d
    public void P2() {
        a();
    }

    @Override // wv0.d
    public void P3() {
    }

    @Override // wv0.d
    public void Q1() {
        a();
    }

    @Override // wv0.d
    public void U0(String str) {
    }

    public final void a() {
        l0 l0Var;
        TrackPoint trackPoint;
        ViewManager viewManager;
        l0 l0Var2;
        if (this.f11025h) {
            return;
        }
        ((u34.l) ((t50.r) bv4.n0.c(t50.r.class))).getClass();
        if (u34.l.ga().f369614z && (l0Var2 = this.f11037w) != null) {
            ((y) l0Var2).a(null);
            ((y) this.f11037w).b();
        }
        int i16 = this.f11030p;
        if (i16 == 0) {
            String str = this.f11026i;
            if (this.f11037w != null) {
                if (x8.K0(str)) {
                    ((y) this.f11037w).a(null);
                    return;
                } else {
                    ((y) this.f11037w).a(this.f11026i);
                    return;
                }
            }
            return;
        }
        if (i16 == 1) {
            l0 l0Var3 = this.f11037w;
            if (l0Var3 != null) {
                q3 q3Var = ((y) l0Var3).f11075d.f10955l;
                q3Var.removeMessages(8);
                Message messageObtain = Message.obtain();
                messageObtain.what = 8;
                q3Var.sendMessageAtFrontOfQueue(messageObtain);
                return;
            }
            return;
        }
        if (i16 == 2) {
            String str2 = this.f11026i;
            if (this.f11037w == null || x8.K0(str2)) {
                return;
            }
            l0 l0Var4 = this.f11037w;
            String str3 = this.f11026i;
            a0 a0Var = ((y) l0Var4).f11075d;
            a0Var.getClass();
            if (x8.K0(str3)) {
                return;
            }
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            if (x8.K0(x1.c(str3))) {
                return;
            }
            a0Var.f10953j = true;
            q3 q3Var2 = a0Var.f10955l;
            q3Var2.removeMessages(7);
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 7;
            q3Var2.sendMessageAtFrontOfQueue(messageObtain2);
            return;
        }
        if ((i16 == 3 || i16 == 5) && (l0Var = this.f11037w) != null) {
            y yVar = (y) l0Var;
            yVar.f11078g = true;
            String strS = w1.s();
            yVar.f11074c.c();
            yVar.f11074c.a(strS);
            q3 q3Var3 = yVar.f11075d.f10955l;
            q3Var3.removeMessages(6);
            q3Var3.removeMessages(5);
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 6;
            q3Var3.sendMessageAtFrontOfQueue(messageObtain3);
            Object viewByItag = yVar.f11079h.getViewByItag(strS);
            if ((viewByItag instanceof TrackPoint) && (viewManager = (trackPoint = (TrackPoint) viewByItag).f136051p) != null) {
                viewManager.setMarker2Top(trackPoint.f136043e);
                viewManager.setMarker2Top(trackPoint.f136044f);
            }
            yVar.f11077f = strS;
        }
    }

    public final void b() {
        if (this.f11030p != 5) {
            return;
        }
        this.f11033s.d();
        a();
        z5.c(a3.f181960a, R.string.jpy, new g0(this));
        this.f11034t.c(1000L, 1000L);
    }

    public void c() {
        TalkRoomServerEvent talkRoomServerEvent = new TalkRoomServerEvent();
        talkRoomServerEvent.f52222g.f213550b = true;
        talkRoomServerEvent.e();
        ((mf1.h) ((ht.a) ((jt.o0) bv4.n0.c(jt.o0.class))).aa()).u();
    }

    public void d() {
        this.f11027m = this.f11021d.getIntent().getStringExtra("map_talker_name");
        ((u34.f0) this.f11036v).a(this);
        String str = this.f11027m;
        if (x8.K0(str)) {
            return;
        }
        if (d3.E4(str)) {
            ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
            List listM = s1.m(str);
            if (listM == null) {
                ((w6) x7.a()).f(str, "");
            } else {
                this.f11028n = listM;
            }
        } else {
            ((LinkedList) this.f11028n).clear();
            ((LinkedList) this.f11028n).add(str);
            ((LinkedList) this.f11028n).add(w1.s());
        }
        new q3(Looper.getMainLooper()).post(new i0(this, str));
        this.f11022e.setOnTouchListener(new k0(this));
    }

    @Override // wv0.d
    public void j3() {
        if (this.f11030p != 1) {
            return;
        }
        this.f11030p = 5;
        long j16 = this.f11032r;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        long j17 = this.f11031q;
        if (jElapsedRealtime >= j17) {
            b();
            return;
        }
        m2.j("MicroMsg.TalkMgr", "onSeizeMicSuccess waiting to execute", null);
        e4 e4Var = this.f11033s;
        long jElapsedRealtime2 = j17 - (SystemClock.elapsedRealtime() - this.f11032r);
        e4Var.c(jElapsedRealtime2, jElapsedRealtime2);
    }

    @Override // wv0.d
    public void n5(String str) {
        this.f11026i = str;
        a();
        boolean zK0 = x8.K0(str);
        e4 e4Var = this.f11038x;
        if (zK0) {
            e4Var.d();
        } else {
            z5.b(a3.f181960a, R.string.jq1);
            e4Var.c(100L, 100L);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
    }

    @Override // wv0.d
    public void q1() {
        this.f11025h = false;
        this.f11022e.setEnabled(true);
        a();
    }
}
