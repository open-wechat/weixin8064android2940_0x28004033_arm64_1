package wk;

import android.media.AudioRecord;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.autogen.events.PermissionOpMarkEvent;
import com.tencent.mm.autogen.events.PermissionShowDlgEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ho;
import java.util.ArrayList;
import vn.v1;

/* loaded from: classes13.dex */
public class w {
    public bl.c A;
    public final int C;
    public String F;

    /* renamed from: f */
    public final int f392678f;

    /* renamed from: g */
    public final int f392679g;

    /* renamed from: h */
    public int f392680h;

    /* renamed from: k */
    public int f392683k;

    /* renamed from: l */
    public final int f392684l;

    /* renamed from: q */
    public int f392689q;

    /* renamed from: s */
    public int f392691s;

    /* renamed from: w */
    public final boolean f392695w;

    /* renamed from: x */
    public AudioRecord f392696x;

    /* renamed from: y */
    public c f392697y;

    /* renamed from: z */
    public f0 f392698z;

    /* renamed from: a */
    public int f392673a = 0;

    /* renamed from: b */
    public int f392674b = 0;

    /* renamed from: c */
    public int f392675c = 0;

    /* renamed from: d */
    public int f392676d = 0;

    /* renamed from: e */
    public int f392677e = 1;

    /* renamed from: i */
    public boolean f392681i = false;

    /* renamed from: j */
    public boolean f392682j = false;

    /* renamed from: m */
    public int f392685m = -123456789;

    /* renamed from: n */
    public boolean f392686n = false;

    /* renamed from: o */
    public long f392687o = -1;

    /* renamed from: p */
    public long f392688p = 0;

    /* renamed from: r */
    public boolean f392690r = false;

    /* renamed from: t */
    public boolean f392692t = false;

    /* renamed from: u */
    public int f392693u = 0;

    /* renamed from: v */
    public boolean f392694v = false;
    public boolean B = false;
    public int D = 1;
    public int E = 0;
    public long G = -1;
    public int H = -1;
    public final e0 I = new u(this);

    public w(int i16, int i17, int i18) {
        int i19;
        this.f392678f = 1;
        this.f392679g = 8000;
        this.f392680h = 120;
        this.f392683k = 10;
        this.f392684l = -1;
        this.f392695w = false;
        this.C = 16;
        this.f392678f = i17;
        this.f392679g = i16;
        this.f392684l = i18;
        if (i17 == 2) {
            this.C = 12;
        } else {
            this.C = 16;
        }
        if (i18 == 0 && (i19 = v1.f384945m.f384861g) > 0) {
            this.f392680h = i19;
        }
        vn.o oVar = v1.f384945m;
        int i26 = oVar.f384868n;
        if (i26 > 0) {
            this.C = i26;
        }
        int i27 = oVar.f384858d;
        if (i27 > 0) {
            this.f392683k = i27;
        }
        if (v1.f384935c.G) {
            this.A = new bl.c(i0.f392579a, i17, i16, 2);
        }
        ((ht.c) ((jt.t0) bv4.n0.c(jt.t0.class))).getClass();
        this.f392695w = 1 == g0.a("EnableRecorderCheckUnreasonableData", 1);
        m2.j("MicroMsg.MMPcmRecorder", "MMPcmRecorder sampleRate:%d channelCnt:%d durationPreFrame:%d newBufPreFrame:%b Biz:%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(this.f392680h), Boolean.valueOf(this.f392681i), Integer.valueOf(i18));
    }

    public final void a() {
        m2.j("MicroMsg.MMPcmRecorder", "doNewIDKeyStatOnStopRecord, mRecordDetailState: %d", Integer.valueOf(this.f392673a));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IDKey(357, 0, 1));
        if (this.f392673a != 0) {
            arrayList.add(new IDKey(357, 1, 1));
        }
        switch (this.f392673a) {
            case 1:
                arrayList.add(new IDKey(357, 2, 1));
                break;
            case 2:
                arrayList.add(new IDKey(357, 3, 1));
                break;
            case 3:
                arrayList.add(new IDKey(357, 4, 1));
                break;
            case 4:
                arrayList.add(new IDKey(357, 5, 1));
                break;
            case 5:
                arrayList.add(new IDKey(357, 6, 1));
                break;
            case 6:
                arrayList.add(new IDKey(357, 7, 1));
                break;
            case 7:
                arrayList.add(new IDKey(357, 8, 1));
                break;
            case 8:
                arrayList.add(new IDKey(357, 9, 1));
                break;
            case 9:
                arrayList.add(new IDKey(357, 10, 1));
                break;
            case 10:
                arrayList.add(new IDKey(357, 11, 1));
                break;
            case 11:
                arrayList.add(new IDKey(357, 12, 1));
                break;
            case 12:
                arrayList.add(new IDKey(357, 13, 1));
                break;
        }
        m2.j("MicroMsg.MMPcmRecorder", "do idkey, infolist size: %d", Integer.valueOf(arrayList.size()));
        ql3.f.INSTANCE.b(arrayList, false);
    }

    public int b() {
        f0 f0Var = this.f392698z;
        if (f0Var == null) {
            m2.j("MicroMsg.MMPcmRecorder", "getAudioRecordReadNum: return cached num %d", Integer.valueOf(this.H));
            return this.H;
        }
        int i16 = f0Var.f392574c;
        this.H = i16;
        return i16;
    }

    public int c() {
        int i16 = this.E;
        if (i16 > 0) {
            return i16;
        }
        int minBufferSize = AudioRecord.getMinBufferSize(this.f392679g, this.C, 2);
        m2.j("MicroMsg.MMPcmRecorder", "getDefaultMinBufferSize minBufSize:%d", Integer.valueOf(minBufferSize));
        if (minBufferSize == -2 || minBufferSize == -1) {
            return 0;
        }
        int i17 = this.f392683k * minBufferSize;
        this.E = i17;
        return i17;
    }

    public final void d() {
        c cVar = this.f392697y;
        if (cVar != null) {
            cVar.a(this.D, this.f392673a);
        }
    }

    public void e(int i16) {
        this.f392677e = i16;
        m2.j("MicroMsg.MMPcmRecorder", "mAudioSource: " + i16, null);
    }

    public void f(boolean z16) {
        this.f392682j = z16;
        m2.j("MicroMsg.MMPcmRecorder", "mCheckAudioQuality: " + this.f392682j, null);
    }

    public void g(int i16) {
        this.f392680h = i16;
        m2.j("MicroMsg.MMPcmRecorder", "mDurationPreFrame: " + this.f392680h, null);
    }

    public void h(int i16, boolean z16) {
        if (10 == this.f392683k || z16) {
            this.f392683k = i16;
            m2.j("MicroMsg.MMPcmRecorder", "mMultipleOfMinBuffer: " + this.f392683k, null);
        }
    }

    public void i(boolean z16) {
        this.f392681i = z16;
        m2.j("MicroMsg.MMPcmRecorder", "mNewBufPreFrame: " + this.f392681i, null);
    }

    public void j(boolean z16) {
        this.f392686n = z16;
        m2.j("MicroMsg.MMPcmRecorder", "mUsePreProcess: " + this.f392686n, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:343:0x01ca A[PHI: r0
  0x01ca: PHI (r0v150 int) = (r0v52 int), (r0v52 int), (r0v48 int) binds: [B:339:0x01c3, B:341:0x01c7, B:330:0x01b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:379:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x05b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean k() throws java.lang.IllegalStateException {
        /*
            Method dump skipped, instructions count: 1755
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wk.w.k():boolean");
    }

    public synchronized boolean l() {
        if (true == this.f392692t) {
            m2.j("MicroMsg.MMPcmRecorder", "already have stopped", null);
            return true;
        }
        this.f392692t = true;
        boolean zM = m();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f392687o;
        this.f392688p = jCurrentTimeMillis;
        m2.j("MicroMsg.MMPcmRecorder", "stopRecord recordLen:%s ", Long.valueOf(jCurrentTimeMillis));
        if ((!this.f392690r && -1 != this.f392687o && System.currentTimeMillis() - this.f392687o >= 2000) || this.f392694v) {
            m2.j("MicroMsg.MMPcmRecorder", "stopRecord publish PermissionShowDlgEvent", null);
            PermissionShowDlgEvent permissionShowDlgEvent = new PermissionShowDlgEvent();
            permissionShowDlgEvent.f51962g.f213302a = 1;
            permissionShowDlgEvent.e();
        }
        PermissionOpMarkEvent permissionOpMarkEvent = new PermissionOpMarkEvent();
        ho hoVar = permissionOpMarkEvent.f51960g;
        hoVar.f213058b = 1;
        hoVar.f213057a = false;
        hoVar.getClass();
        permissionOpMarkEvent.e();
        a();
        return zM;
    }

    public final boolean m() throws IllegalStateException {
        eo.j jVar = new eo.j();
        bl.c cVar = this.A;
        if (cVar != null) {
            cVar.a();
            this.A = null;
        }
        jVar.b();
        f0 f0Var = this.f392698z;
        if (f0Var != null) {
            f0Var.b();
            this.f392698z = null;
        }
        this.B = false;
        m2.j("MicroMsg.MMPcmRecorder", "cost " + jVar.a() + "ms to call stopRecord", null);
        StringBuilder sb6 = new StringBuilder("stopRecord, ");
        sb6.append(Thread.currentThread().getStackTrace()[2].getMethodName());
        m2.j("MicroMsg.MMPcmRecorder", sb6.toString(), null);
        AudioRecord audioRecord = this.f392696x;
        if (audioRecord == null) {
            m2.e("MicroMsg.MMPcmRecorder", "audioRecord is null", null);
            return false;
        }
        if (audioRecord.getState() != 1) {
            m2.e("MicroMsg.MMPcmRecorder", "audioRecord sate error " + this.f392696x.getState(), null);
            return false;
        }
        if (this.F != null) {
            int i16 = this.f392684l;
            if (i16 == 0) {
                ((ht.c) ((jt.p0) bv4.n0.c(jt.p0.class))).da(0, 0, this.F, this.f392677e, this.f392679g, this.C, this.f392673a);
                ((ht.c) ((jt.p0) bv4.n0.c(jt.p0.class))).ma(i16);
                ((ht.c) ((jt.p0) bv4.n0.c(jt.p0.class))).sa(i16);
            } else if (i16 == 1) {
                ((ht.c) ((jt.p0) bv4.n0.c(jt.p0.class))).da(0, 1, this.F, this.f392677e, this.f392679g, this.C, this.f392673a);
                ((ht.c) ((jt.p0) bv4.n0.c(jt.p0.class))).ma(i16);
                ((ht.c) ((jt.p0) bv4.n0.c(jt.p0.class))).sa(i16);
            }
        }
        jVar.b();
        this.f392696x.stop();
        this.f392696x.release();
        this.f392696x = null;
        m2.j("MicroMsg.MMPcmRecorder", "cost " + jVar.a() + "ms to call stop and release", null);
        return true;
    }

    public void n(boolean z16) {
        this.B = z16;
        m2.j("MicroMsg.MMPcmRecorder", "switchMute mute:" + z16 + ", mRecordMode=" + this.f392698z, null);
        f0 f0Var = this.f392698z;
        if (f0Var != null) {
            f0Var.c(z16);
        }
    }
}
