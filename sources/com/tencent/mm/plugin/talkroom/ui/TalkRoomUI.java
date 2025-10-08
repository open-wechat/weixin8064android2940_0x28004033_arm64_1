package com.tencent.mm.plugin.talkroom.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import android.widget.Chronometer;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.PauseAutoGetBigImgEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.b6;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.h6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.v5;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y9;
import com.tencent.mm.sdk.platformtools.z5;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.ad;
import iw.i;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import mf1.h;
import nf1.f;
import nt0.n8;
import nt0.s1;
import nt0.w1;
import nt0.w6;
import nt0.x1;
import nt0.x7;
import o53.a;
import tw4.e1;
import u34.g0;
import u34.l;
import w34.b;
import w34.j;
import w34.k;
import w34.m;
import w34.n;
import w34.o;
import w34.p;
import w34.q;
import w34.s;
import w34.t;
import w34.w;
import w34.y;
import w34.z;
import w90.e;
import wq4.f76;
import wv0.d;
import x90.x;

/* loaded from: classes13.dex */
public class TalkRoomUI extends MMBaseActivity implements d, u0 {
    public static final /* synthetic */ int Q = 0;
    public AlphaAnimation C;
    public AlphaAnimation D;
    public AlphaAnimation E;
    public AlphaAnimation F;

    /* renamed from: f */
    public TextView f162556f;

    /* renamed from: g */
    public TextView f162557g;

    /* renamed from: h */
    public Chronometer f162558h;

    /* renamed from: i */
    public ImageButton f162559i;

    /* renamed from: m */
    public Button f162560m;

    /* renamed from: n */
    public ImageView f162561n;

    /* renamed from: o */
    public TextView f162562o;

    /* renamed from: p */
    public TalkRoomVolumeMeter f162563p;

    /* renamed from: q */
    public TalkRoomAvatarsFrame f162564q;

    /* renamed from: r */
    public PowerManager.WakeLock f162565r;

    /* renamed from: t */
    public String f162567t;

    /* renamed from: u */
    public String f162568u;

    /* renamed from: s */
    public boolean f162566s = true;

    /* renamed from: v */
    public List f162569v = new LinkedList();

    /* renamed from: w */
    public int f162570w = 0;

    /* renamed from: x */
    public boolean f162571x = true;

    /* renamed from: y */
    public final e4 f162572y = new e4(new p(this), false);

    /* renamed from: z */
    public boolean f162573z = true;
    public int A = 0;
    public final e4 B = new e4(new q(this), true);
    public float G = -1.0f;
    public float H = -1.0f;
    public float I = -1.0f;

    /* renamed from: J */
    public boolean f162555J = false;
    public final long K = 500;
    public long L = 0;
    public final e4 M = new e4(new k(this), false);
    public final e4 N = new e4(new o(this), false);
    public int P = 0;

    public static boolean F6(TalkRoomUI talkRoomUI, MotionEvent motionEvent) {
        if (talkRoomUI.G < 0.0f) {
            talkRoomUI.G = (talkRoomUI.f162559i.getWidth() - (talkRoomUI.f162559i.getPaddingLeft() * 2.0f)) / 2.0f;
            talkRoomUI.H = (talkRoomUI.f162559i.getWidth() * 1.0f) / 2.0f;
            talkRoomUI.I = (talkRoomUI.f162559i.getHeight() * 1.0f) / 2.0f;
        }
        float x16 = motionEvent.getX();
        float y16 = motionEvent.getY();
        float f16 = x16 - talkRoomUI.H;
        float f17 = y16 - talkRoomUI.I;
        return Math.sqrt((double) ((f16 * f16) + (f17 * f17))) < ((double) talkRoomUI.G);
    }

    public final void G6(String str) {
        if (!this.f162566s) {
            m2.j("MicroMsg.TalkRoomUI", "alertToFinish has exit, ignore ", null);
            return;
        }
        this.f162566s = false;
        l.ga().i();
        if (x8.K0(str)) {
            str = !w4.s(getApplication()) ? getString(R.string.jol) : getString(R.string.jok);
        }
        if (isFinishing()) {
            return;
        }
        e1.s(this, str, "", new m(this));
    }

    @Override // wv0.d
    public void H1(String str, int i16, int i17) {
        String string;
        m2.f("MicroMsg.TalkRoomUI", "onInitFailed %s", str);
        if (i16 != 4) {
            string = "";
        } else {
            if (i17 != -1) {
                this.f162566s = false;
                finish();
                return;
            }
            string = getString(R.string.jok);
        }
        G6(string);
    }

    public final void H6() {
        int i16 = this.f162570w;
        if (i16 == 3 || i16 == 5) {
            this.f162563p.setShowFlame(true);
        } else if (x8.K0(this.f162568u)) {
            this.f162563p.setShowFlame(false);
        } else {
            this.f162563p.setShowFlame(true);
        }
    }

    @Override // wv0.d
    public void I2(String str, String str2) throws Resources.NotFoundException {
        m2.j("MicroMsg.TalkRoomUI", "add %s,  del %s", str, str2);
        N6();
        if (this.f162571x) {
            return;
        }
        J6();
        boolean zK0 = x8.K0(str);
        e4 e4Var = this.N;
        if (!zK0) {
            ((a) ((p53.u0) n0.c(p53.u0.class))).getClass();
            K6(getString(R.string.job, x1.c(str)), R.color.a8d);
            e4Var.c(3000L, 3000L);
        }
        if (x8.K0(str2)) {
            return;
        }
        ((a) ((p53.u0) n0.c(p53.u0.class))).getClass();
        K6(getString(R.string.jof, x1.c(str2)), R.color.a8d);
        e4Var.c(3000L, 3000L);
    }

    public final void I6() throws Resources.NotFoundException {
        if (this.f162571x) {
            return;
        }
        if (l.ga().f369614z) {
            L6(getString(R.string.jom), R.color.a8e);
            this.f162564q.setCurMemeber(null);
            this.f162561n.setImageResource(R.drawable.bnq);
            P6();
            return;
        }
        int i16 = this.f162570w;
        if (i16 == 0) {
            if (x8.K0(this.f162568u)) {
                L6(l.ga().k().size() == 1 ? getString(R.string.jou) : "", R.color.a8d);
                this.f162564q.setCurMemeber(null);
                this.f162561n.setImageResource(R.drawable.bnq);
                P6();
                return;
            }
            p53.u0 u0Var = (p53.u0) n0.c(p53.u0.class);
            String str = this.f162568u;
            ((a) u0Var).getClass();
            K6(x1.c(str), R.color.a8d);
            this.f162564q.setCurMemeber(this.f162568u);
            this.f162561n.setImageResource(R.drawable.bnq);
            O6(1);
            return;
        }
        if (i16 == 1) {
            L6(getString(R.string.joa), R.color.a8d);
            this.f162561n.setImageResource(R.drawable.bnt);
            return;
        }
        if (i16 == 2) {
            L6(getString(R.string.jop), R.color.a8e);
            this.f162561n.setImageResource(R.drawable.bns);
            return;
        }
        if (i16 != 3) {
            if (i16 == 4) {
                L6(getString(R.string.jor), R.color.a8e);
                this.f162561n.setImageResource(R.drawable.bns);
                P6();
                return;
            } else if (i16 != 5) {
                return;
            }
        }
        L6(getString(R.string.joq), R.color.a8d);
        this.f162564q.setCurMemeber(w1.s());
        this.f162561n.setImageResource(R.drawable.bnr);
        O6(2);
    }

    public final void J6() {
        int size = l.ga().k().size();
        m2.j("MicroMsg.TalkRoomUI", "displayCount %d", Integer.valueOf(size));
        this.f162557g.setText(String.valueOf(size));
    }

    @Override // wv0.d
    public void K0(int i16, int i17, String str) {
        m2.f("MicroMsg.TalkRoomUI", "errType %d, errCode %d, errInfo %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        G6("");
    }

    public final void K6(String str, int i16) throws Resources.NotFoundException {
        x xVar = (x) n0.c(x.class);
        float textSize = this.f162556f.getTextSize();
        ((e) xVar).getClass();
        L6(a0.j(this, str, textSize), i16);
    }

    public final void L6(CharSequence charSequence, int i16) throws Resources.NotFoundException {
        if (x8.K0(charSequence.toString())) {
            this.f162556f.startAnimation(this.F);
            return;
        }
        this.f162556f.setTextColor(getResources().getColor(i16));
        this.f162556f.setText(charSequence);
        this.f162556f.startAnimation(this.E);
    }

    public final void M6() throws Resources.NotFoundException {
        if (this.f162570w != 5) {
            return;
        }
        this.M.d();
        I6();
        H6();
        z5.c(a3.f181960a, R.string.jpy, new w34.l(this));
        this.f162572y.c(1000L, 1000L);
    }

    @Override // wv0.d
    public void N4(int i16) throws Resources.NotFoundException {
        m2.j("MicroMsg.TalkRoomUI", "onSeizeMicFailed", null);
        if (i16 == 340) {
            if (this.f162570w != 3) {
                return;
            } else {
                this.f162570w = 4;
            }
        } else if (this.f162570w != 1) {
            return;
        } else {
            this.f162570w = 2;
        }
        H6();
        I6();
        Context context = a3.f181960a;
        v5 v5Var = new v5(new j(this));
        h6 h6Var = h6.f182120a;
        kotlin.jvm.internal.o.g(context, "context");
        h6.e(context, R.string.jq4, b6.f181990e, -1, false, v5Var);
    }

    public final void N6() {
        List listK = l.ga().k();
        LinkedList linkedList = new LinkedList();
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            linkedList.add(((f76) it.next()).f398857e);
        }
        this.f162564q.setMembersList(linkedList);
    }

    public final void O6(int i16) {
        if (i16 == 0 || this.P != i16) {
            this.f162558h.setVisibility(0);
            this.f162558h.startAnimation(this.C);
            Chronometer chronometer = this.f162558h;
            boolean z16 = x8.f182599a;
            chronometer.setBase(SystemClock.elapsedRealtime());
            this.f162558h.start();
            this.P = i16;
        }
    }

    @Override // wv0.d
    public void P() throws Resources.NotFoundException {
        L6(getString(R.string.joo), R.color.a8e);
    }

    @Override // wv0.d
    public void P2() throws Resources.NotFoundException {
        I6();
    }

    @Override // wv0.d
    public void P3() {
        if (!this.f162566s) {
            m2.j("MicroMsg.TalkRoomUI", "alertToFinish has exit, ignore ", null);
        } else {
            this.f162566s = false;
            finish();
        }
    }

    public final void P6() {
        if (this.P == 0) {
            return;
        }
        this.f162558h.stop();
        this.P = 0;
        this.f162558h.startAnimation(this.D);
    }

    @Override // wv0.d
    public void Q1() throws Resources.NotFoundException {
        I6();
    }

    @Override // wv0.d
    public void U0(String str) {
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // wv0.d
    public void j3() throws Resources.NotFoundException {
        m2.j("MicroMsg.TalkRoomUI", "onSeizeMicSuccess", null);
        if (this.f162570w != 1) {
            return;
        }
        this.f162570w = 5;
        long j16 = this.L;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        long j17 = this.K;
        if (jElapsedRealtime >= j17) {
            M6();
            return;
        }
        m2.j("MicroMsg.TalkRoomUI", "onSeizeMicSuccess waiting to execute", null);
        e4 e4Var = this.M;
        long jElapsedRealtime2 = j17 - (SystemClock.elapsedRealtime() - this.L);
        e4Var.c(jElapsedRealtime2, jElapsedRealtime2);
    }

    @Override // wv0.d
    public void n5(String str) throws Resources.NotFoundException {
        this.f162568u = str;
        H6();
        I6();
        boolean zK0 = x8.K0(str);
        e4 e4Var = this.B;
        if (zK0) {
            e4Var.d();
        } else {
            z5.c(a3.f181960a, R.string.jq1, new n(this));
            e4Var.c(100L, 100L);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("enter_room_username");
        m2.j("MicroMsg.TalkRoomUI", "onCreate talkRoomName : %s", stringExtra);
        this.f162567t = stringExtra;
        if (x8.K0(stringExtra)) {
            G6("");
        } else {
            if (d3.E4(stringExtra)) {
                ((hw.a) ((i) n0.c(i.class))).getClass();
                List listM = s1.m(stringExtra);
                if (listM == null) {
                    ((w6) x7.a()).f(stringExtra, "");
                } else {
                    this.f162569v = listM;
                }
            } else {
                ((LinkedList) this.f162569v).clear();
                ((LinkedList) this.f162569v).add(stringExtra);
                ((LinkedList) this.f162569v).add(w1.s());
            }
            new q3(Looper.getMainLooper()).post(new w34.i(this, stringExtra));
        }
        setContentView(ad.b(a3.f181960a).inflate(R.layout.cxn, (ViewGroup) null));
        this.f162565r = ((PowerManager) getSystemService("power")).newWakeLock(26, "TalkRoomUI Lock");
        this.f162562o = (TextView) findViewById(R.id.odf);
        this.f162556f = (TextView) findViewById(R.id.jj3);
        this.f162557g = (TextView) findViewById(R.id.cjm);
        this.f162560m = (Button) findViewById(R.id.hck);
        this.f162558h = (Chronometer) findViewById(R.id.bwf);
        this.f162561n = (ImageView) findViewById(R.id.hzw);
        new b(this);
        this.f162560m.setOnClickListener(new s(this));
        findViewById(R.id.osz).setOnClickListener(new t(this));
        ImageButton imageButton = (ImageButton) findViewById(R.id.jit);
        this.f162559i = imageButton;
        imageButton.setEnabled(false);
        this.f162559i.setImageResource(R.drawable.bnw);
        this.f162559i.setOnTouchListener(new w(this));
        this.f162563p = (TalkRoomVolumeMeter) findViewById(R.id.p8_);
        findViewById(R.id.ohz).setOnTouchListener(new y(this, new w34.x(this)));
        this.f162564q = (TalkRoomAvatarsFrame) findViewById(R.id.a9z);
        this.f162562o.setOnClickListener(new z(this));
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.C = alphaAnimation;
        alphaAnimation.setDuration(300L);
        this.C.setFillAfter(true);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.D = alphaAnimation2;
        alphaAnimation2.setDuration(300L);
        this.D.setFillAfter(true);
        AlphaAnimation alphaAnimation3 = new AlphaAnimation(0.0f, 1.0f);
        this.E = alphaAnimation3;
        alphaAnimation3.setDuration(300L);
        this.E.setFillAfter(true);
        AlphaAnimation alphaAnimation4 = new AlphaAnimation(1.0f, 0.0f);
        this.F = alphaAnimation4;
        alphaAnimation4.setDuration(300L);
        this.F.setFillAfter(true);
        n8.e().a(364, this);
        l.ga().a(this);
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        l.ga().r(this);
        n8.e().s(364, this);
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 25) {
            bv4.m mVarC = n0.c(f.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            h jVar = ((f) mVarC).f310834e;
            if (jVar == null) {
                jVar = new mf1.j();
                bv4.m mVarC2 = n0.c(f.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                ((f) mVarC2).f310834e = jVar;
                bv4.m mVarC3 = n0.c(f.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                ((f) mVarC3).f310836g[0] = "music";
            }
            sn.a.a(jVar.c(), 3, -1, 5);
            return true;
        }
        if (i16 != 24) {
            return super.onKeyDown(i16, keyEvent);
        }
        bv4.m mVarC4 = n0.c(f.class);
        kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
        h jVar2 = ((f) mVarC4).f310834e;
        if (jVar2 == null) {
            jVar2 = new mf1.j();
            bv4.m mVarC5 = n0.c(f.class);
            kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
            ((f) mVarC5).f310834e = jVar2;
            bv4.m mVarC6 = n0.c(f.class);
            kotlin.jvm.internal.o.f(mVarC6, "getService(...)");
            ((f) mVarC6).f310836g[0] = "music";
        }
        sn.a.a(jVar2.c(), 3, 1, 5);
        return true;
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        sendBroadcast(new Intent("com.tencent.mm.ui.ACTION_DEACTIVE").setPackage(a3.f181961b).putExtra("classname", getClass().getName()), y9.a());
        PowerManager.WakeLock wakeLock = this.f162565r;
        ie0.a.c(wakeLock, "com/tencent/mm/plugin/talkroom/ui/TalkRoomUI", "onPause", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        wakeLock.release();
        ie0.a.f(wakeLock, "com/tencent/mm/plugin/talkroom/ui/TalkRoomUI", "onPause", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        this.B.d();
        l.da().f369644f = false;
        l.da().getClass();
        u34.p pVarDa = l.da();
        if (pVarDa.f369643e) {
            pVarDa.b(a3.f181960a.getString(R.string.jon));
        } else if (x8.K0(pVarDa.f369642d)) {
            pVarDa.b(g0.a(a3.f181960a, l.ga().f369599h));
        } else {
            Context context = a3.f181960a;
            p53.u0 u0Var = (p53.u0) n0.c(p53.u0.class);
            String str = pVarDa.f369642d;
            ((a) u0Var).getClass();
            String string = context.getString(R.string.jos, x1.c(str));
            pVarDa.a();
            pVarDa.b(string);
        }
        PauseAutoGetBigImgEvent pauseAutoGetBigImgEvent = new PauseAutoGetBigImgEvent();
        pauseAutoGetBigImgEvent.f51955g.f212506a = false;
        pauseAutoGetBigImgEvent.b(getMainLooper());
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        sendBroadcast(new Intent("com.tencent.mm.ui.ACTION_ACTIVE").setPackage(a3.f181961b).putExtra("isTalkroom", true).putExtra("classname", getClass().getName()), y9.a());
        PowerManager.WakeLock wakeLock = this.f162565r;
        ie0.a.c(wakeLock, "com/tencent/mm/plugin/talkroom/ui/TalkRoomUI", "onResume", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
        wakeLock.acquire();
        ie0.a.f(wakeLock, "com/tencent/mm/plugin/talkroom/ui/TalkRoomUI", "onResume", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
        String strA = g0.a(this, this.f162567t);
        x xVar = (x) n0.c(x.class);
        float textSize = this.f162562o.getTextSize();
        ((e) xVar).getClass();
        this.f162562o.setText(a0.j(this, strA, textSize));
        l.da().f369644f = true;
        l.da().getClass();
        l.da().a();
        PauseAutoGetBigImgEvent pauseAutoGetBigImgEvent = new PauseAutoGetBigImgEvent();
        pauseAutoGetBigImgEvent.f51955g.f212506a = true;
        pauseAutoGetBigImgEvent.b(getMainLooper());
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n1Var.getType();
    }

    @Override // wv0.d
    public void q1() throws Resources.NotFoundException {
        this.f162571x = false;
        this.f162559i.setEnabled(true);
        this.f162559i.setImageResource(R.drawable.bnu);
        this.f162560m.setVisibility(0);
        I6();
        J6();
        N6();
    }
}
