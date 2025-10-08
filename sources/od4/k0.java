package od4;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import rd5.t0;
import vn.v1;

/* loaded from: classes13.dex */
public class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final AudioManager f318803a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f318804b;

    /* renamed from: c, reason: collision with root package name */
    public MediaPlayer f318805c;

    /* renamed from: d, reason: collision with root package name */
    public Vibrator f318806d;

    /* renamed from: g, reason: collision with root package name */
    public long f318809g;

    /* renamed from: h, reason: collision with root package name */
    public long f318810h;

    /* renamed from: k, reason: collision with root package name */
    public j0 f318813k;

    /* renamed from: e, reason: collision with root package name */
    public boolean f318807e = false;

    /* renamed from: f, reason: collision with root package name */
    public int f318808f = 65536;

    /* renamed from: i, reason: collision with root package name */
    public boolean f318811i = false;

    /* renamed from: j, reason: collision with root package name */
    public final q3 f318812j = new q3(Looper.getMainLooper());

    public k0(Context context) {
        this.f318804b = context;
        if (context != null) {
            this.f318803a = (AudioManager) context.getSystemService("audio");
            this.f318806d = (Vibrator) context.getSystemService("vibrator");
        }
        Context context2 = a3.f181960a;
        context2 = context2 instanceof Activity ? a3.f181960a : context2;
        if (eo.h.c(8)) {
            new eo.g(context2);
        }
    }

    public void a() {
        String strE = a3.e();
        Context context = this.f318804b;
        SharedPreferences sharedPreferences = context.getSharedPreferences(strE, 0);
        if (eo.h.c(26) ? sharedPreferences.getBoolean("settings_voip_scene_shake", true) : sharedPreferences.getBoolean("settings_shake", true)) {
            int ringerMode = this.f318803a.getRingerMode();
            m2.j("MicroMsg.RingPlayer", "system ringer mode: %s", Integer.valueOf(ringerMode));
            if (ringerMode != 1 && ringerMode != 2) {
                m2.j("MicroMsg.RingPlayer", "system not open vibrate", null);
                return;
            }
            Vibrator vibrator = (Vibrator) context.getSystemService("vibrator");
            this.f318806d = vibrator;
            if (vibrator == null) {
                return;
            }
            if (eo.h.c(26)) {
                this.f318806d.vibrate(VibrationEffect.createWaveform(new long[]{1000, 1000, 1000, 1000}, 0), new AudioAttributes.Builder().setUsage(6).build());
            } else {
                this.f318806d.vibrate(new long[]{1000, 1000, 1000, 1000}, 0);
            }
        }
    }

    public void b(String str, boolean z16, int i16, boolean z17) {
        if ((str.equals("playend") || str.equals("close_lower_volume")) && !nf1.f.ma() && !nf1.f.sa()) {
            AudioManager audioManager = this.f318803a;
            if (audioManager.getRingerMode() == 0 || audioManager.getRingerMode() == 1) {
                return;
            }
        }
        String strE = a3.e();
        Context context = this.f318804b;
        boolean z18 = context.getSharedPreferences(strE, 0).getBoolean("settings_shake", true);
        if (z16 && z18) {
            Vibrator vibrator = (Vibrator) context.getSystemService("vibrator");
            if (vibrator == null) {
                m2.s("MicroMsg.RingPlayer", "shake:vibrator is null!", null);
                return;
            } else if (z16) {
                vibrator.vibrate(10L);
            }
        }
        m2.j("MicroMsg.RingPlayer", "playSound, type: %s, changeStreamType: %s, shake: %s", Integer.valueOf(i16), Boolean.valueOf(z17), Boolean.valueOf(z16));
        this.f318810h = System.currentTimeMillis();
        sn.g gVar = new sn.g();
        try {
            gVar.setDataSource(context, c(str));
            gVar.setOnCompletionListener(new f0(this));
            gVar.setOnErrorListener(new g0(this));
            boolean zEquals = str.equals("playend");
            nf1.e eVar = nf1.f.f310832h;
            if (!zEquals) {
                d(eVar.k());
            }
            if (z17) {
                int iC = nf1.f.ma() ? eVar.c() : 0;
                gVar.setAudioStreamType(iC);
                if (eo.h.b(28)) {
                    gVar.setAudioAttributes(new AudioAttributes.Builder().setUsage(6).setLegacyStreamType(iC).setContentType(4).build());
                    m2.j("MicroMsg.RingPlayer", "use audio attribute to play ring", null);
                } else {
                    gVar.setAudioStreamType(iC);
                }
            }
            if (str.equals("playend") && (nf1.f.ma() || nf1.f.sa())) {
                gVar.setVolume(0.5f, 0.5f);
            }
            gVar.prepare();
            gVar.setLooping(false);
            gVar.start();
            if (System.currentTimeMillis() - this.f318810h > 2000) {
                this.f318808f = 7;
            }
        } catch (Throwable th6) {
            m2.s("MicroMsg.RingPlayer", "playSound Failed Throwable t = ", th6);
            this.f318808f = 6;
        }
    }

    public Uri c(String str) {
        str.getClass();
        boolean zEquals = str.equals("ipcall_phonering");
        Context context = this.f318804b;
        if (zEquals) {
            return Uri.parse("android.resource://" + context.getPackageName() + "/2131691487");
        }
        if (str.equals("close_lower_volume")) {
            return Uri.parse("android.resource://" + context.getPackageName() + "/2131690006");
        }
        kotlin.jvm.internal.o.g(context, "context");
        if (!kotlin.jvm.internal.o.b(str, "phonering")) {
            return kotlin.jvm.internal.o.b(str, "playend") ? tl3.f0.c(context) : tl3.f0.c(context);
        }
        tl3.f0 f0Var = tl3.f0.f365501a;
        StringBuilder sb6 = new StringBuilder();
        String str2 = tl3.f0.f365503c;
        sb6.append(str2);
        String str3 = tl3.f0.f365505e;
        sb6.append(str3);
        z7 z7VarA = z7.a(sb6.toString());
        String str4 = z7VarA.f199965f;
        if (str4 != null) {
            String strK = e8.k(str4, false, false);
            if (!str4.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            tl3.f0.f365501a.a();
        }
        Uri uriB = i1.b(context, new r6(str2 + str3));
        kotlin.jvm.internal.o.f(uriB, "getUriForFile(...)");
        return uriB;
    }

    public void d(boolean z16) {
        int i16;
        m2.o("MicroMsg.RingPlayer", "setSpeakerStatus, isSpeakerOn: %b, isSpeakerphoneOn: %s, mode: %s", Boolean.valueOf(z16), Boolean.valueOf(this.f318803a.isSpeakerphoneOn()), Integer.valueOf(this.f318803a.getMode()));
        int i17 = z16 ? 0 : eo.h.c(21) ? 3 : 2;
        if ((z16 && (i16 = v1.f384935c.f384700J) > -1) || (!z16 && (i16 = v1.f384935c.I) > -1)) {
            i17 = i16;
        }
        if (i17 != this.f318803a.getMode()) {
            m2.j("MicroMsg.RingPlayer", "set AudioManager mode: %s", Integer.valueOf(i17));
            nf1.f.aa().w(i17, null);
        }
        AudioManager audioManager = this.f318803a;
        if (audioManager == null) {
            audioManager = (AudioManager) ((oh5.n) cf1.g.f23324a).getValue();
        }
        if (z16 != cf1.g.b(audioManager)) {
            m2.j("MicroMsg.RingPlayer", "set AudioManager speakerphoneOn: %s", Boolean.valueOf(z16));
            ((t0) t0.f344539d).g(new mf1.e(nf1.f.aa(), z16));
        }
    }

    public final void e(String str, long j16, boolean z16, int i16) {
        this.f318809g = System.currentTimeMillis();
        this.f318805c = new sn.g();
        try {
            this.f318805c.setDataSource(this.f318804b, c(str));
            this.f318805c.setOnCompletionListener(new d0(this, str, j16, z16, i16));
            this.f318805c.setOnErrorListener(new e0(this));
            this.f318805c.setAudioStreamType(i16);
            if (z16) {
                this.f318805c.setVolume(0.6f, 0.6f);
            } else {
                a();
            }
            this.f318805c.setLooping(false);
            this.f318805c.prepare();
            this.f318805c.start();
            if (System.currentTimeMillis() - this.f318809g > 2000) {
                this.f318808f = 3;
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.RingPlayer", "new MediaPlayer failed, " + e16.toString(), null);
        }
    }

    public void f() {
        Vibrator vibrator = this.f318806d;
        if (vibrator != null) {
            vibrator.cancel();
            this.f318806d = null;
        }
        MediaPlayer mediaPlayer = this.f318805c;
        if (mediaPlayer == null || !this.f318807e) {
            return;
        }
        try {
            mediaPlayer.stop();
            this.f318805c.release();
            j0 j0Var = this.f318813k;
            if (j0Var != null) {
                this.f318812j.removeCallbacks(j0Var);
            }
            this.f318807e = false;
            bv4.m mVarC = n0.c(nf1.f.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            mf1.h jVar = ((nf1.f) mVarC).f310834e;
            if (jVar == null) {
                jVar = new mf1.j();
                bv4.m mVarC2 = n0.c(nf1.f.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                ((nf1.f) mVarC2).f310834e = jVar;
                bv4.m mVarC3 = n0.c(nf1.f.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                ((nf1.f) mVarC3).f310836g[0] = "music";
            }
            jVar.u();
        } catch (Exception e16) {
            m2.e("MicroMsg.RingPlayer", e16.toString(), null);
        }
    }
}
