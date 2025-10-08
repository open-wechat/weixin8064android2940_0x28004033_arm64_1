package wk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import com.tencent.mm.modelbase.e1;
import com.tencent.mm.modelbase.f1;
import com.tencent.mm.modelbase.g1;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceRecordUseBluetooth;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import nt0.w1;
import rg0.j1;
import vn.v1;

/* loaded from: classes13.dex */
public class p0 implements g1 {

    /* renamed from: u */
    public static final boolean f392593u;

    /* renamed from: v */
    public static boolean f392594v;

    /* renamed from: b */
    public ho4.j0 f392596b;

    /* renamed from: d */
    public String f392598d;

    /* renamed from: i */
    public long f392603i;

    /* renamed from: m */
    public final boolean f392607m;

    /* renamed from: p */
    public f1 f392610p;

    /* renamed from: r */
    public final ik.c f392612r;

    /* renamed from: t */
    public Runnable f392614t;

    /* renamed from: a */
    public d f392595a = null;

    /* renamed from: c */
    public o0 f392597c = null;

    /* renamed from: e */
    public String f392599e = "";

    /* renamed from: f */
    public i8 f392600f = null;

    /* renamed from: g */
    public boolean f392601g = false;

    /* renamed from: h */
    public boolean f392602h = false;

    /* renamed from: j */
    public long f392604j = 0;

    /* renamed from: k */
    public int f392605k = 0;

    /* renamed from: l */
    public boolean f392606l = false;

    /* renamed from: n */
    public int f392608n = 0;

    /* renamed from: o */
    public sn.c f392609o = sn.c.UNKNOWN;

    /* renamed from: q */
    public e1 f392611q = null;

    /* renamed from: s */
    public final e4 f392613s = new e4(new k0(this), true);

    static {
        f392593u = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigVoiceRecordUseBluetooth()) == 1;
        f392594v = false;
    }

    public p0(Context context, boolean z16) {
        this.f392607m = false;
        this.f392607m = z16;
        boolean z17 = f392593u;
        if (z17) {
            this.f392612r = new ik.c(new j0(this));
        }
        m2.j("MicroMsg.SceneVoice.Recorder", "new SceneVoiceRecorder, useSpeex: %s, useBlurtooth: %s", Boolean.valueOf(z16), Boolean.valueOf(z17));
    }

    @Override // com.tencent.mm.modelbase.g1
    public String a() {
        return this.f392599e;
    }

    @Override // com.tencent.mm.modelbase.g1
    public void b(e1 e1Var) {
        this.f392611q = e1Var;
    }

    @Override // com.tencent.mm.modelbase.g1
    public long c() {
        long j16 = this.f392604j;
        if (j16 == 0) {
            return 0L;
        }
        boolean z16 = x8.f182599a;
        return SystemClock.elapsedRealtime() - j16;
    }

    @Override // com.tencent.mm.modelbase.g1
    public boolean cancel() {
        d dVar;
        synchronized (this) {
            dVar = this.f392595a;
        }
        if (dVar != null) {
            m2.j("MicroMsg.SceneVoice.Recorder", "lock[%s] of cancel[%s]! stop synchronized Record:" + this.f392599e, Long.valueOf(Thread.currentThread().getId()), this);
            dVar.stopRecord();
            l();
        }
        if (f392593u) {
            this.f392612r.B();
        }
        dw0.x0.p(this.f392599e);
        dw0.r0.fa().e();
        if (this.f392595a != null && !x8.K0(this.f392599e) && !this.f392607m) {
            String str = this.f392599e;
            long jC = c();
            int iA = this.f392595a.a();
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append(",");
            stringBuffer.append(jC);
            stringBuffer.append(",");
            stringBuffer.append(1);
            stringBuffer.append(",");
            stringBuffer.append(iA);
            g0Var.kvStat(10513, stringBuffer.toString());
        }
        this.f392599e = "";
        return true;
    }

    @Override // com.tencent.mm.modelbase.g1
    public int d() {
        d dVar = this.f392595a;
        if (dVar == null) {
            return 0;
        }
        return dVar.d();
    }

    @Override // com.tencent.mm.modelbase.g1
    public int e() {
        if (this.f392607m) {
            return 1;
        }
        sn.c cVar = this.f392609o;
        if (cVar == sn.c.PCM || cVar == sn.c.AMR) {
            return 0;
        }
        return cVar == sn.c.SILK ? 2 : -1;
    }

    @Override // com.tencent.mm.modelbase.g1
    public void f() {
        e4 e4Var = this.f392613s;
        if (e4Var != null) {
            e4Var.d();
            this.f392613s.removeCallbacksAndMessages(null);
        }
        if (f392593u) {
            this.f392612r.B();
        }
        synchronized (this) {
            m2.j("MicroMsg.SceneVoice.Recorder", "lock[%s] of stop2[%s]! stop synchronized Record:" + this.f392599e, Long.valueOf(Thread.currentThread().getId()), this);
            d dVar = this.f392595a;
            if (dVar != null) {
                dVar.stopRecord();
                l();
            }
        }
        this.f392608n = -1;
    }

    @Override // com.tencent.mm.modelbase.g1
    public boolean g(String str, i8 i8Var) {
        m2.j("MicroMsg.SceneVoice.Recorder", "Start Record to  " + str, null);
        reset();
        this.f392600f = i8Var;
        this.f392598d = str;
        boolean z16 = x8.f182599a;
        this.f392603i = SystemClock.elapsedRealtime();
        if (str == null) {
            m2.e("MicroMsg.SceneVoice.Recorder", "Start Record toUser null", null);
            return false;
        }
        this.f392601g = str.equals("_USER_FOR_THROWBOTTLE_");
        if (str.equals("medianote")) {
            this.f392602h = (w1.q() & 16384) == 0;
        }
        if (this.f392607m) {
            this.f392599e = dw0.x0.g(str, "spx_");
        } else if (this.f392601g) {
            this.f392599e = dw0.g1.q0(w1.s(), "amr_");
        } else if (this.f392602h) {
            this.f392599e = dw0.g1.q0("medianote", "amr_");
        } else {
            this.f392599e = dw0.x0.g(str, "amr_");
        }
        String str2 = this.f392599e;
        if (str2 == null || str2.length() <= 0) {
            m2.e("MicroMsg.SceneVoice.Recorder", "Start Record DBError fileName:%s", this.f392599e);
            return false;
        }
        this.f392606l = false;
        this.f392596b = ((ho4.k0) bv4.n0.c(ho4.k0.class)).ig(ho4.h0.f263798c, null);
        if (f392593u) {
            ik.c cVar = this.f392612r;
            cVar.getClass();
            nf1.f.f310832h.h(cVar, "record");
            m2.j("MicroMsg.SceneVoiceRecorderAudioManager", "some one has been request audio to record", null);
            boolean zB = pf1.c.f326869a.b();
            di5.l lVar = cVar.f270556k;
            if (!zB || !pf1.c.f326872d) {
                lVar.invoke(Boolean.TRUE);
            } else if (cVar.j()) {
                cVar.f270558m = true;
                lVar.invoke(Boolean.TRUE);
                cVar.q("record", 1);
            } else {
                cVar.f270558m = true;
                if (cVar.q("record", 4) != -1) {
                    cVar.f270557l.sendEmptyMessageDelayed(0, 1000L);
                } else {
                    lVar.invoke(Boolean.TRUE);
                }
            }
        } else {
            m();
        }
        return true;
    }

    @Override // com.tencent.mm.modelbase.g1
    public void h(f1 f1Var) {
        this.f392610p = f1Var;
    }

    @Override // com.tencent.mm.modelbase.g1
    public boolean i() {
        d dVar = this.f392595a;
        return dVar != null && dVar.getStatus() == 1;
    }

    @Override // com.tencent.mm.modelbase.g1
    public i8 j() {
        return this.f392600f;
    }

    @Override // com.tencent.mm.modelbase.g1
    public int k() {
        return this.f392605k;
    }

    public final void l() {
        m2.j("MicroMsg.SceneVoice.Recorder", "abandonFocus: ", null);
        if (this.f392596b != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(this.f392596b);
            this.f392596b = null;
        }
    }

    public final void m() {
        if (this.f392606l) {
            m2.j("MicroMsg.SceneVoice.Recorder", "[startRecordInternal] return mHasBeginRec is true!", null);
            return;
        }
        this.f392606l = true;
        if (this.f392607m) {
            this.f392609o = sn.c.SPEEX;
            this.f392595a = new dw0.m0();
        } else {
            SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences(a3.e(), 0);
            vn.c cVar = v1.f384935c;
            boolean z16 = cVar.f384717i != 1;
            if (!sharedPreferences.contains("settings_voicerecorder_mode")) {
                sharedPreferences.edit().putBoolean("settings_voicerecorder_mode", z16).commit();
            }
            m2.j("AudioConfig", "getModeByConfig mVoiceRecordMode:%d defValue:%b settings_voicerecorder_mode:%b", Integer.valueOf(cVar.f384717i), Boolean.valueOf(z16), Boolean.valueOf(sharedPreferences.getBoolean("settings_voicerecorder_mode", z16)));
            boolean z17 = sharedPreferences.getBoolean("settings_voicerecorder_mode", z16);
            sn.c cVar2 = sn.c.PCM;
            sn.c cVar3 = sn.c.AMR;
            this.f392609o = z17 ? cVar2 : cVar3;
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("VoiceFormat");
            String strD2 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("VoiceFormatToQQ");
            if (this.f392609o == cVar2) {
                if (4 == x8.O(strD, 4) && w0.f392700b) {
                    this.f392609o = sn.c.SILK;
                }
                String str = this.f392598d;
                if (str != null && str.endsWith("@qqim")) {
                    this.f392609o = cVar3;
                }
            }
            if (this.f392609o == cVar2) {
                m2.j("MicroMsg.SceneVoice.Recorder", "refreshRecordMode, still in pcm mode, force to amr mode", null);
                this.f392609o = cVar3;
            }
            m2.j("MicroMsg.SceneVoice.Recorder", "refreshRecordMode dynamicFormat:%s dynamicFormatQQ:%s recdMode:%s isSilkSoLoadSuccess:%b", strD, strD2, this.f392609o, Boolean.valueOf(w0.f392700b));
            this.f392595a = new dw0.f1(this.f392609o);
        }
        l0 l0Var = new l0(this);
        d dVar = this.f392595a;
        if (dVar != null) {
            dVar.b(l0Var);
        }
        m0 m0Var = new m0(this);
        this.f392614t = m0Var;
        x3.i(m0Var, 600L);
        this.f392597c = new o0(this);
        m2.j("MicroMsg.SceneVoice.Recorder", "[startRecordInternal] mRecordStartRunnable has post! threadPool:%s", ((rd5.t0) rd5.t0.f344540e).f());
        ((rd5.t0) rd5.t0.f344539d).g(this.f392597c);
        this.f392608n = 1;
        this.f392613s.c(3000L, 3000L);
        boolean z18 = x8.f182599a;
        SystemClock.elapsedRealtime();
    }

    @Override // com.tencent.mm.modelbase.g1
    public void reset() {
        d dVar = this.f392595a;
        if (dVar != null) {
            dVar.stopRecord();
            l();
            m2.e("MicroMsg.SceneVoice.Recorder", "Reset recorder.stopReocrd", null);
        }
        this.f392599e = "";
        this.f392603i = 0L;
        this.f392597c = null;
        this.f392609o = sn.c.UNKNOWN;
        this.f392608n = 0;
        this.f392604j = 0L;
    }

    @Override // com.tencent.mm.modelbase.g1
    public boolean stop() {
        d dVar;
        e4 e4Var = this.f392613s;
        if (e4Var != null) {
            e4Var.d();
            this.f392613s.removeCallbacksAndMessages(null);
        }
        if (f392593u) {
            this.f392612r.B();
        }
        int iC = (int) c();
        this.f392605k = iC;
        m2.j("MicroMsg.SceneVoice.Recorder", "stop Record : %s, len: %s", this.f392599e, Integer.valueOf(iC));
        if (this.f392595a != null && !x8.K0(this.f392599e) && !this.f392607m) {
            String str = this.f392599e;
            long j16 = this.f392605k;
            int iA = this.f392595a.a();
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append(",");
            stringBuffer.append(j16);
            stringBuffer.append(",2,");
            stringBuffer.append(iA);
            g0Var.kvStat(10513, stringBuffer.toString());
        }
        synchronized (this) {
            dVar = this.f392595a;
            if (dVar == null) {
                dVar = null;
            }
        }
        m2.j("MicroMsg.SceneVoice.Recorder", "stop synchronized Record:%s, recorder:%s, lock[%s] of stop[%s]!", this.f392599e, dVar, Long.valueOf(Thread.currentThread().getId()), this);
        if (dVar != null) {
            dVar.stopRecord();
        }
        l();
        boolean z16 = false;
        if (this.f392608n != 2) {
            dw0.x0.b(this.f392599e);
            this.f392599e = null;
            StringBuilder sb6 = new StringBuilder("Stop ");
            sb6.append(this.f392599e);
            sb6.append(" by not onPart: ");
            long j17 = this.f392603i;
            boolean z17 = x8.f182599a;
            sb6.append(SystemClock.elapsedRealtime() - j17);
            m2.j("MicroMsg.SceneVoice.Recorder", sb6.toString(), null);
        } else {
            int i16 = this.f392605k;
            long j18 = i16;
            if (j18 < 800 || (this.f392601g && j18 < 1000)) {
                m2.j("MicroMsg.SceneVoice.Recorder", "Stop " + this.f392599e + " by voiceLen: " + this.f392605k, null);
                dw0.x0.b(this.f392599e);
                this.f392599e = "";
            } else {
                dw0.x0.t(this.f392599e, i16, 0, this.f392600f);
                dw0.r0.fa().e();
                m2.j("MicroMsg.SceneVoice.Recorder", "Stop file success: " + this.f392599e, null);
                z16 = true;
            }
            this.f392599e = "";
        }
        this.f392608n = -1;
        return z16;
    }
}
