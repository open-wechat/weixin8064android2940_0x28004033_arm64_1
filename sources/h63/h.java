package h63;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Process;
import android.os.SystemClock;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.w6;
import java.io.FileDescriptor;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import vn.i1;
import vn.v1;

/* loaded from: classes13.dex */
public abstract class h {

    /* renamed from: v */
    public static final boolean f259347v;

    /* renamed from: b */
    public final g f259349b;

    /* renamed from: c */
    public final q3 f259350c;

    /* renamed from: d */
    public String f259351d;

    /* renamed from: e */
    public FileDescriptor f259352e;

    /* renamed from: i */
    public MediaFormat f259356i;

    /* renamed from: j */
    public String f259357j;

    /* renamed from: k */
    public long f259358k;

    /* renamed from: l */
    public int f259359l;

    /* renamed from: n */
    public fo.c f259361n;

    /* renamed from: o */
    public i1 f259362o;

    /* renamed from: f */
    public volatile boolean f259353f = false;

    /* renamed from: g */
    public b f259354g = null;

    /* renamed from: h */
    public long f259355h = 0;

    /* renamed from: m */
    public final MediaCodec.BufferInfo f259360m = new MediaCodec.BufferInfo();

    /* renamed from: q */
    public final Object f259364q = new Object();

    /* renamed from: r */
    public boolean f259365r = false;

    /* renamed from: s */
    public boolean f259366s = false;

    /* renamed from: t */
    public long f259367t = 0;

    /* renamed from: u */
    public long f259368u = 0;

    /* renamed from: a */
    public volatile int f259348a = 0;

    /* renamed from: p */
    public volatile int f259363p = -1;

    static {
        f259347v = qy1.d.g().i("clicfg_mediacodec_double_release_switch", 1, true, true) == 1;
    }

    public h(g gVar, q3 q3Var) {
        this.f259349b = gVar;
        this.f259350c = q3Var;
    }

    public boolean a(long j16, long j17) {
        long j18;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            if ((j16 / 1000) + 1000 < this.f259358k && j17 == -1) {
                m2.j("MicroMsg.TrackDataSource", "checkExtractor", null);
                r4 r4VarH = r4.H("TrackDataSource");
                if (this instanceof o) {
                    String str = this.f259351d;
                    if (str == null) {
                        str = "";
                    }
                    r4VarH.putString(ConstantsKinda.INTENT_LITEAPP_PATH, str);
                    r4VarH.putInt("type", 1);
                    j18 = jElapsedRealtime;
                    r4VarH.putLong("ts", System.currentTimeMillis());
                } else {
                    j18 = jElapsedRealtime;
                }
                try {
                    this.f259349b.f259341i = true;
                    this.f259353f = false;
                    this.f259361n.g();
                    this.f259361n = new fo.c();
                    if (x8.K0(this.f259351d)) {
                        FileDescriptor fileDescriptor = this.f259352e;
                        if (fileDescriptor != null && fileDescriptor.valid()) {
                            this.f259361n.j(this.f259352e, 0L, 0L);
                        }
                    } else {
                        RandomAccessFile randomAccessFileC = w6.C(this.f259351d, false);
                        FileDescriptor fd6 = randomAccessFileC.getFD();
                        if (v1.f384936d.f384882a == 1) {
                            this.f259361n.j(fd6, 0L, w6.l(this.f259351d));
                        } else {
                            this.f259361n.f232252a.setDataSource(fd6);
                        }
                        randomAccessFileC.close();
                    }
                } catch (Throwable th6) {
                    try {
                        m2.n("MicroMsg.TrackDataSource", th6, "checkExtractor", new Object[0]);
                        if (r4VarH.getString(ConstantsKinda.INTENT_LITEAPP_PATH, "").equals(this.f259351d) && (this instanceof o)) {
                            r4VarH.putInt("type", 0);
                        }
                    } catch (Throwable th7) {
                        if (r4VarH.getString(ConstantsKinda.INTENT_LITEAPP_PATH, "").equals(this.f259351d) && (this instanceof o)) {
                            r4VarH.putInt("type", 0);
                            r4VarH.putString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
                            r4VarH.putLong("ts", 0L);
                        }
                        throw th7;
                    }
                }
                if (r4VarH.getString(ConstantsKinda.INTENT_LITEAPP_PATH, "").equals(this.f259351d) && (this instanceof o)) {
                    r4VarH.putInt("type", 0);
                    r4VarH.putString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
                    r4VarH.putLong("ts", 0L);
                }
                this.f259361n.i(this.f259359l);
                this.f259361n.h(j16, 2);
                long jB = this.f259361n.b();
                q(j16, jB);
                m2.s("MicroMsg.TrackDataSource", "%s it don't play end. currTime[%d] afterSeek[%d] nextSampleTime[%d] onlineCacheMs[%d] cost[%d]", i(), Long.valueOf(j16), Long.valueOf(jB), Long.valueOf(j17), Long.valueOf(this.f259355h), Long.valueOf(SystemClock.elapsedRealtime() - j18));
                return true;
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.TrackDataSource", "%s reset extractor error %s", i(), e16.toString());
        }
        return false;
    }

    public f b(String str) {
        return null;
    }

    public int c(long j16, long j17) throws Throwable {
        i();
        if (this.f259362o != null) {
            while (d(j16, j17)) {
                try {
                    this.f259367t = System.currentTimeMillis();
                    if (!d.a(this.f259348a)) {
                    }
                } catch (Exception e16) {
                    if (this.f259365r) {
                        m2.e("MicroMsg.TrackDataSource", "%s do some work drain output buffer error %s", i(), e16.toString());
                    } else {
                        this.f259365r = true;
                        m2.n("MicroMsg.TrackDataSource", e16, "%s do some work drain output buffer error", i());
                    }
                    if (!d.a(this.f259348a)) {
                        f();
                    }
                    g gVar = this.f259349b;
                    String strU = u();
                    if (!gVar.f259346n) {
                        String str = z.f182616a;
                        ql3.f fVar = ql3.f.INSTANCE;
                        fVar.idkeyStat(gVar.a(), 158L, 1L, false);
                        fVar.c(gVar.b(), 506, Long.valueOf(x8.i1()), strU);
                        gVar.f259346n = true;
                    }
                    if (this.f259367t == 0) {
                        this.f259367t = System.currentTimeMillis();
                    }
                    if (System.currentTimeMillis() - this.f259367t >= 20000) {
                        m2.e("MicroMsg.TrackDataSource", "drainOutputBuffer continue fails over 20s, set state error", null);
                        t(-1);
                        this.f259367t = System.currentTimeMillis();
                    }
                }
            }
            try {
                e();
            } catch (Exception e17) {
                if (this.f259366s) {
                    m2.e("MicroMsg.TrackDataSource", "%s do some work feed input buffer error %s", i(), e17.toString());
                } else {
                    this.f259366s = true;
                    m2.n("MicroMsg.TrackDataSource", e17, "%s do some work feed input buffer error", i());
                }
                if (!d.a(this.f259348a)) {
                    f();
                }
                g gVar2 = this.f259349b;
                String strU2 = u();
                if (!gVar2.f259345m) {
                    String str2 = z.f182616a;
                    ql3.f fVar2 = ql3.f.INSTANCE;
                    fVar2.idkeyStat(gVar2.a(), 157L, 1L, false);
                    fVar2.c(gVar2.b(), 505, Long.valueOf(x8.i1()), strU2);
                    gVar2.f259345m = true;
                }
                if (this.f259368u == 0) {
                    this.f259368u = System.currentTimeMillis();
                }
                if (System.currentTimeMillis() - this.f259368u >= 20000) {
                    m2.e("MicroMsg.TrackDataSource", "feedInputBuffer continue fails over 20s, set state error", null);
                    t(-1);
                    this.f259368u = System.currentTimeMillis();
                }
            }
        }
        i();
        return this.f259348a;
    }

    public final boolean d(long j16, long j17) {
        i();
        this.f259361n.b();
        SystemClock.elapsedRealtime();
        if (this.f259363p < 0) {
            synchronized (this.f259364q) {
                this.f259363p = this.f259362o.g(this.f259360m, 0L);
            }
            if (this.f259363p < 0) {
                if (this.f259363p == -2) {
                    MediaFormat mediaFormatO = this.f259362o.o();
                    this.f259356i = mediaFormatO;
                    j(this.f259362o, mediaFormatO);
                    return true;
                }
                if (this.f259363p == -3) {
                    return true;
                }
                i();
                return false;
            }
            if ((this.f259360m.flags & 4) != 0) {
                m2.j("MicroMsg.TrackDataSource", "%s process end of stream", i());
                t(9);
                this.f259363p = -1;
                return false;
            }
        }
        if (this.f259348a == 1) {
            this.f259362o.s(this.f259363p, true);
            this.f259363p = -1;
            t(2);
            return true;
        }
        i();
        SystemClock.elapsedRealtime();
        synchronized (this.f259364q) {
            if (this.f259363p >= 0) {
                ByteBuffer byteBufferM = this.f259362o.m(this.f259363p);
                if (byteBufferM != null) {
                    byteBufferM.position(this.f259360m.offset);
                    MediaCodec.BufferInfo bufferInfo = this.f259360m;
                    byteBufferM.limit(bufferInfo.offset + bufferInfo.size);
                }
                if (n(j16, j17, this.f259362o, byteBufferM, this.f259363p, this.f259360m)) {
                    this.f259363p = -1;
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:217:0x00d9 A[Catch: Exception -> 0x02ac, TryCatch #1 {Exception -> 0x02ac, blocks: (B:159:0x0003, B:161:0x000d, B:164:0x0013, B:165:0x0015, B:179:0x0036, B:181:0x004e, B:185:0x0067, B:188:0x0071, B:189:0x0073, B:199:0x0093, B:197:0x0086, B:198:0x0087, B:215:0x00d1, B:217:0x00d9, B:219:0x00ec, B:220:0x00ee, B:230:0x010e, B:228:0x0101, B:229:0x0102, B:234:0x0118, B:236:0x011c, B:237:0x011e, B:256:0x0174, B:258:0x0185, B:260:0x018b, B:262:0x01c5, B:283:0x02a1, B:263:0x01e6, B:265:0x01ee, B:267:0x01f4, B:269:0x0224, B:270:0x0249, B:272:0x024d, B:275:0x025c, B:277:0x0266, B:279:0x028b, B:280:0x0295, B:282:0x0299, B:251:0x013d, B:254:0x0140, B:255:0x014b, B:213:0x00bd, B:287:0x02a7, B:288:0x02a8, B:190:0x0074, B:192:0x0078, B:193:0x0082, B:166:0x0016, B:168:0x001d, B:170:0x0023, B:171:0x0026, B:176:0x002d, B:178:0x0035, B:221:0x00ef, B:223:0x00f3, B:224:0x00fd), top: B:295:0x0003, inners: #0, #3, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean e() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 695
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h63.h.e():boolean");
    }

    public void f() {
        m2.j("MicroMsg.TrackDataSource", "%s flush codec", i());
        this.f259363p = -1;
        try {
            i1 i1Var = this.f259362o;
            if (i1Var != null) {
                i1Var.h();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.TrackDataSource", e16, "flushCodec exception", new Object[0]);
        }
    }

    public void g(MediaFormat mediaFormat, String str, int i16) {
        m2.j("MicroMsg.TrackDataSource", "%s found media format mime[%s] track[%d] format[%s]", i(), str, Integer.valueOf(i16), mediaFormat);
        this.f259359l = i16;
        this.f259357j = str;
        this.f259358k = mediaFormat.getLong("durationUs") / 1000;
        this.f259356i = mediaFormat;
    }

    public abstract boolean h(i1 i1Var);

    public String i() {
        g gVar = this.f259349b;
        if (gVar == null) {
            return u() + "_" + Process.myTid();
        }
        return u() + "_" + gVar.c() + "_" + Process.myTid();
    }

    public void j(i1 i1Var, MediaFormat mediaFormat) {
    }

    public void k() {
    }

    public void l() {
        m2.j("MicroMsg.TrackDataSource", "%s start to pause", i());
        t(4);
        k();
    }

    public boolean m() {
        m2.j("MicroMsg.TrackDataSource", "%s start to prepare path %s", i(), this.f259351d);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        r4 r4VarH = r4.H("TrackDataSource");
        this.f259353f = false;
        long jElapsedRealtime2 = 0;
        try {
            try {
                m2.j("MicroMsg.TrackDataSource", "%s start to init extractor", i());
                this.f259361n = new fo.c();
                if (this instanceof o) {
                    String str = this.f259351d;
                    if (str == null) {
                        str = "";
                    }
                    r4VarH.putString(ConstantsKinda.INTENT_LITEAPP_PATH, str);
                    r4VarH.putInt("type", 1);
                    r4VarH.putLong("ts", System.currentTimeMillis());
                }
                if (x8.K0(this.f259351d)) {
                    FileDescriptor fileDescriptor = this.f259352e;
                    if (fileDescriptor != null && fileDescriptor.valid()) {
                        this.f259361n.j(this.f259352e, 0L, 0L);
                    }
                } else {
                    RandomAccessFile randomAccessFileC = w6.C(this.f259351d, false);
                    FileDescriptor fd6 = randomAccessFileC.getFD();
                    this.f259352e = fd6;
                    if (v1.f384936d.f384882a == 1) {
                        this.f259361n.j(fd6, 0L, w6.l(this.f259351d));
                    } else {
                        this.f259361n.f232252a.setDataSource(fd6);
                    }
                    randomAccessFileC.close();
                }
                int iD = this.f259361n.d();
                if (iD <= 0) {
                    m2.e("MicroMsg.TrackDataSource", "extractor get track count 0.", null);
                    this.f259361n.g();
                    fo.c cVar = new fo.c();
                    this.f259361n = cVar;
                    cVar.k(this.f259351d);
                    iD = this.f259361n.d();
                }
                this.f259359l = -1;
                int i16 = 0;
                while (true) {
                    if (i16 < iD) {
                        MediaFormat mediaFormatE = this.f259361n.e(i16);
                        String string = mediaFormatE.getString("mime");
                        if (string != null && string.contains(u())) {
                            g(mediaFormatE, string, i16);
                            break;
                        }
                        i16++;
                    } else {
                        break;
                    }
                }
                int i17 = this.f259359l;
                if (i17 <= -1) {
                    m2.s("MicroMsg.TrackDataSource", "%s prepare track but can not find track index.[%d, %d]", i(), Integer.valueOf(iD), Integer.valueOf(this.f259359l));
                    this.f259349b.e("can not find ");
                    return false;
                }
                this.f259361n.i(i17);
                if (!x8.K0(this.f259351d)) {
                    b(this.f259351d);
                }
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                if (r4VarH.getString(ConstantsKinda.INTENT_LITEAPP_PATH, "").equals(this.f259351d) && (this instanceof o)) {
                    r4VarH.putInt("type", 0);
                    r4VarH.putString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
                    r4VarH.putLong("ts", 0L);
                }
                try {
                    m2.j("MicroMsg.TrackDataSource", "%s start to init decoder mime[%s] state[%d]", i(), this.f259357j, Integer.valueOf(this.f259348a));
                    if (!d.a(this.f259348a)) {
                        synchronized (this.f259364q) {
                            i();
                            i1 i1VarC = i1.c(this.f259357j);
                            this.f259362o = i1VarC;
                            h(i1VarC);
                            this.f259362o.x();
                        }
                        jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    }
                    t(1);
                    m2.j("MicroMsg.TrackDataSource", "%s finish to prepare cost[%d %d %d]", i(), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Long.valueOf(jElapsedRealtime3 - jElapsedRealtime), Long.valueOf(jElapsedRealtime2 - jElapsedRealtime));
                    return true;
                } catch (Exception e16) {
                    m2.n("MicroMsg.TrackDataSource", e16, "%s prepare init decoder error %s", i(), e16.toString());
                    m2.n("MicroMsg.TrackDataSource", e16, "%s prepare init decoder error, format info: %s", i(), this.f259356i);
                    this.f259349b.d(u());
                    return false;
                }
            } catch (Exception e17) {
                m2.n("MicroMsg.TrackDataSource", e17, "%s prepare init extractor error", i());
                this.f259349b.e(e17.toString());
                if (r4VarH.getString(ConstantsKinda.INTENT_LITEAPP_PATH, "").equals(this.f259351d) && (this instanceof o)) {
                    r4VarH.putInt("type", 0);
                    r4VarH.putString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
                    r4VarH.putLong("ts", 0L);
                }
                return false;
            } catch (Throwable th6) {
                m2.e("MicroMsg.TrackDataSource", "%s prepare init extractor error %s", i(), th6.toString());
                this.f259349b.e(th6.toString());
                if (r4VarH.getString(ConstantsKinda.INTENT_LITEAPP_PATH, "").equals(this.f259351d) && (this instanceof o)) {
                    r4VarH.putInt("type", 0);
                    r4VarH.putString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
                    r4VarH.putLong("ts", 0L);
                }
                return false;
            }
        } finally {
            if (r4VarH.getString(ConstantsKinda.INTENT_LITEAPP_PATH, "").equals(this.f259351d) && (this instanceof o)) {
                r4VarH.putInt("type", 0);
                r4VarH.putString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
                r4VarH.putLong("ts", 0L);
            }
        }
    }

    public abstract boolean n(long j16, long j17, i1 i1Var, ByteBuffer byteBuffer, int i16, MediaCodec.BufferInfo bufferInfo);

    public void o() {
        String strI = i();
        boolean z16 = f259347v;
        m2.j("MicroMsg.TrackDataSource", "%s release doubleReleaseSwitch:[%b]", strI, Boolean.valueOf(z16));
        if (z16) {
            m2.j("MicroMsg.TrackDataSource", "%s into release fun", i());
            if (this.f259361n != null) {
                m2.j("MicroMsg.TrackDataSource", "%s release,  extractor != null", i());
                this.f259361n.g();
                this.f259361n = null;
            }
            p();
            m2.j("MicroMsg.TrackDataSource", "%s finish release", i());
            return;
        }
        m2.j("MicroMsg.TrackDataSource", "%s release", i());
        fo.c cVar = this.f259361n;
        if (cVar != null) {
            cVar.g();
            this.f259361n = null;
        }
        i1 i1Var = this.f259362o;
        if (i1Var != null) {
            i1Var.q();
            this.f259362o = null;
        }
        m2.j("MicroMsg.TrackDataSource", "%s finish release", i());
    }

    public void p() {
        String strI = i();
        boolean z16 = f259347v;
        m2.j("MicroMsg.TrackDataSource", "%s releaseDecoder doubleReleaseSwitch:[%b]", strI, Boolean.valueOf(z16));
        if (z16) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            synchronized (this.f259364q) {
                if (this.f259362o != null) {
                    m2.j("MicroMsg.TrackDataSource", "%s release decoder", i());
                    f();
                    m2.j("MicroMsg.TrackDataSource", "%s wait lock cost[%d]", i(), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                    try {
                        try {
                            this.f259362o.y();
                        } catch (Exception unused) {
                            this.f259362o.q();
                        } catch (Throwable th6) {
                            try {
                                this.f259362o.q();
                                throw th6;
                            } finally {
                            }
                        }
                        try {
                            this.f259362o.q();
                            this.f259362o = null;
                            m2.j("MicroMsg.TrackDataSource", "%s finish release decoder [%d]", i(), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                        } finally {
                        }
                    } finally {
                    }
                } else {
                    m2.j("MicroMsg.TrackDataSource", "%s releaseDecoder decoder == null, break", i());
                }
            }
            return;
        }
        if (this.f259362o != null) {
            m2.j("MicroMsg.TrackDataSource", "%s release decoder", i());
            f();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            synchronized (this.f259364q) {
                m2.j("MicroMsg.TrackDataSource", "%s wait lock cost[%d]", i(), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
                try {
                    try {
                        this.f259362o.y();
                    } catch (Exception unused2) {
                        this.f259362o.q();
                    } catch (Throwable th7) {
                        try {
                            this.f259362o.q();
                            throw th7;
                        } finally {
                        }
                    }
                    try {
                        this.f259362o.q();
                        this.f259362o = null;
                    } finally {
                    }
                } finally {
                }
            }
            m2.j("MicroMsg.TrackDataSource", "%s finish release decoder [%d]", i(), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
        }
    }

    public final void q(long j16, long j17) {
        String str;
        long j18 = j17 - j16;
        try {
            if (Math.abs(j18) <= 3000000 || (str = this.f259351d) == null || !str.contains("sns")) {
                return;
            }
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.s(150, 75);
            fVar.c(17844, 1, "" + j18);
        } catch (Throwable unused) {
        }
    }

    public boolean r(int i16, long j16) {
        return false;
    }

    public long s(int i16) {
        m2.j("MicroMsg.TrackDataSource", "%s start to seek to ms[%d] isFeedEnd[%b]", i(), Integer.valueOf(i16), Boolean.valueOf(this.f259353f));
        this.f259353f = false;
        try {
            int i17 = i16 * 1000;
            this.f259361n.h(i17, 0);
            if (this.f259361n.b() < 0) {
                a(i16 * 1000, -1L);
            }
            if (this.f259361n.b() < 0) {
                a(0L, -1L);
                g gVar = this.f259349b;
                gVar.getClass();
                ql3.f fVar = ql3.f.INSTANCE;
                fVar.idkeyStat(gVar.a(), 155L, 1L, false);
                fVar.c(gVar.b(), 503, Long.valueOf(x8.i1()), "");
            }
            long jB = this.f259361n.b();
            int sampleFlags = this.f259361n.f232252a.getSampleFlags();
            m2.j("MicroMsg.TrackDataSource", "%s finish to seek extractor [%d, %d], sampleFlag:%s", i(), Long.valueOf(jB), Long.valueOf(this.f259361n.f232252a.getCachedDuration()), Integer.valueOf(sampleFlags));
            if ((sampleFlags & 1) == 0) {
                m2.e("MicroMsg.TrackDataSource", "%s seek error, not in keyframe!!", i());
            }
            if (jB == 0 && i16 > 0) {
                m2.e("MicroMsg.TrackDataSource", "%s seek error, not seek to %s", Integer.valueOf(i17), i());
            }
            return jB / 1000;
        } catch (Exception e16) {
            m2.n("MicroMsg.TrackDataSource", e16, "%s extractor seek exception %s", i(), e16.toString());
            return 0L;
        }
    }

    public void t(int i16) {
        m2.j("MicroMsg.TrackDataSource", "%s set state old %d new %d", i(), Integer.valueOf(this.f259348a), Integer.valueOf(i16));
        this.f259348a = i16;
    }

    public abstract String u();
}
