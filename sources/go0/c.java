package go0;

import android.os.Looper;
import com.tencent.mm.plugin.appbrand.jsapi.audio.b3;
import com.tencent.mm.plugin.appbrand.jsapi.audio.j3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import rd5.t0;
import wk.w;

/* loaded from: classes15.dex */
public final class c {

    /* renamed from: v, reason: collision with root package name */
    public static c f254737v;

    /* renamed from: w, reason: collision with root package name */
    public static final Object f254738w = new Object();

    /* renamed from: d, reason: collision with root package name */
    public k f254742d;

    /* renamed from: g, reason: collision with root package name */
    public String f254745g;

    /* renamed from: h, reason: collision with root package name */
    public String f254746h;

    /* renamed from: q, reason: collision with root package name */
    public q3 f254755q;

    /* renamed from: r, reason: collision with root package name */
    public b f254756r;

    /* renamed from: s, reason: collision with root package name */
    public a f254757s;

    /* renamed from: a, reason: collision with root package name */
    public o f254739a = null;

    /* renamed from: b, reason: collision with root package name */
    public boolean f254740b = false;

    /* renamed from: c, reason: collision with root package name */
    public final Object f254741c = new Object();

    /* renamed from: e, reason: collision with root package name */
    public j f254743e = j.INITIALIZING;

    /* renamed from: f, reason: collision with root package name */
    public fo0.f f254744f = null;

    /* renamed from: i, reason: collision with root package name */
    public fo0.g f254747i = null;

    /* renamed from: j, reason: collision with root package name */
    public boolean f254748j = false;

    /* renamed from: k, reason: collision with root package name */
    public int f254749k = 0;

    /* renamed from: l, reason: collision with root package name */
    public e4 f254750l = null;

    /* renamed from: m, reason: collision with root package name */
    public long f254751m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f254752n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f254753o = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f254754p = 0;

    /* renamed from: t, reason: collision with root package name */
    public final n f254758t = new d(this);

    /* renamed from: u, reason: collision with root package name */
    public final fo0.e f254759u = new e(this);

    public static void b(c cVar, Boolean bool) {
        boolean zA;
        cVar.getClass();
        j jVar = j.STOP;
        m2.j("MicroMsg.Record.MJAudioRecordMgr", "stop record in runnable", null);
        try {
        } catch (Exception e16) {
            m2.n("MicroMsg.Record.MJAudioRecordMgr", e16, "_stop", new Object[0]);
            zA = false;
        }
        if (cVar.f254743e == jVar) {
            m2.e("MicroMsg.Record.MJAudioRecordMgr", "is stopped, don't stop again", null);
            return;
        }
        o oVar = cVar.f254739a;
        if (oVar != null) {
            zA = oVar.a();
            cVar.f254739a = null;
        } else {
            m2.e("MicroMsg.Record.MJAudioRecordMgr", "mRecorder is null, has stop record!", null);
            zA = true;
        }
        cVar.f254748j = true;
        m2.j("MicroMsg.Record.MJAudioRecordMgr", "mPcmDuration:%d", Integer.valueOf(cVar.f254749k));
        fo0.f fVar = cVar.f254744f;
        if (fVar != null) {
            ((fo0.h) fVar).a(new byte[0], 0, true);
            cVar.f254744f.close();
            cVar.f254744f = null;
        }
        fo0.g gVar = cVar.f254747i;
        if (gVar != null) {
            gVar.d();
            cVar.f254747i = null;
        }
        if (cVar.f254755q == null) {
            cVar.f254755q = new q3(Looper.getMainLooper());
        }
        cVar.f254755q.post(new i(cVar));
        if (cVar.f254743e == j.PAUSE) {
            m2.e("MicroMsg.Record.MJAudioRecordMgr", "don't calculate time again if it is pause state", null);
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - cVar.f254754p;
            m2.j("MicroMsg.Record.MJAudioRecordMgr", "currentTime:%d, interval:%d, mRealRecordedTime:%d", Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis2), Integer.valueOf(cVar.f254753o));
            int i16 = (int) (cVar.f254753o + jCurrentTimeMillis2);
            cVar.f254753o = i16;
            long j16 = cVar.f254751m - i16;
            cVar.f254752n = j16;
            m2.j("MicroMsg.Record.MJAudioRecordMgr", "mLimitTime:%d, mRealRecordTime:%d", Long.valueOf(j16), Integer.valueOf(cVar.f254753o));
        }
        m2.j("MicroMsg.Record.MJAudioRecordMgr", "stop:%b", Boolean.valueOf(zA));
        if (zA) {
            m2.j("MicroMsg.Record.MJAudioRecordMgr", "onStop", null);
            cVar.f254743e = jVar;
            cVar.f254740b = false;
            b bVar = cVar.f254756r;
            if (bVar != null) {
                bVar.d(cVar.f254753o, cVar.f254745g, cVar.f254746h, bool);
            }
            m2.j("MicroMsg.Record.MJAudioRecordMgr", "stop record success", null);
        } else {
            cVar.f(9);
            m2.e("MicroMsg.Record.MJAudioRecordMgr", "stop record fail", null);
        }
        cVar.f254742d = null;
    }

    public static c e() {
        c cVar;
        synchronized (f254738w) {
            if (f254737v == null) {
                f254737v = new c();
            }
            cVar = f254737v;
        }
        return cVar;
    }

    public final void a() {
        try {
            m2.j("MicroMsg.Record.MJAudioRecordMgr", "_start in runnable", null);
            if (!c()) {
                f(2);
                m2.e("MicroMsg.Record.MJAudioRecordMgr", "init encoder fail", null);
                return;
            }
            this.f254742d.getClass();
            if (!d()) {
                f(2);
                m2.e("MicroMsg.Record.MJAudioRecordMgr", "init SilkWriter fail", null);
                return;
            }
            this.f254748j = false;
            this.f254749k = 0;
            if (!g()) {
                f(6);
                m2.e("MicroMsg.Record.MJAudioRecordMgr", "start record fail", null);
                return;
            }
            fo0.f fVar = this.f254744f;
            w wVar = this.f254739a.f254787a;
            int iC = wVar != null ? wVar.c() : 0;
            fo0.b bVar = (fo0.b) fVar;
            m2.j("MicroMsg.Record.AudioEncoder", "mMinBufferSize:%d", Integer.valueOf(bVar.f232261b));
            bVar.f232261b = iC;
            fo0.f fVar2 = this.f254744f;
            double d16 = this.f254742d.f254783h;
            fo0.b bVar2 = (fo0.b) fVar2;
            bVar2.f232262c = (int) (1024.0d * d16);
            m2.j("MicroMsg.Record.AudioEncoder", "setEncodeBuffFrameSize frameKbSize:%b frameByteSize:%d", Double.valueOf(d16), Integer.valueOf(bVar2.f232262c));
            bVar2.f232263d = new byte[bVar2.f232262c];
            this.f254753o = 0;
            this.f254751m = this.f254742d.f254776a;
            this.f254754p = System.currentTimeMillis();
            long j16 = this.f254751m;
            this.f254752n = j16;
            m2.j("MicroMsg.Record.MJAudioRecordMgr", "mDuration:%d, mCurrentTime:%d", Long.valueOf(j16), Long.valueOf(this.f254754p));
            if (this.f254755q == null) {
                this.f254755q = new q3(Looper.getMainLooper());
            }
            this.f254755q.post(new h(this));
            m2.j("MicroMsg.Record.MJAudioRecordMgr", "onStart", null);
            this.f254743e = j.START;
            this.f254740b = true;
            b bVar3 = this.f254756r;
            if (bVar3 != null) {
                bVar3.onStart();
            }
            m2.j("MicroMsg.Record.MJAudioRecordMgr", "start record success", null);
        } catch (Exception e16) {
            m2.n("MicroMsg.Record.MJAudioRecordMgr", e16, "_start", new Object[0]);
            f(4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c() {
        /*
            r7 = this;
            java.lang.String r0 = "MicroMsg.Record.MJAudioRecordMgr"
            java.lang.String r1 = "initEncode"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            fo0.f r1 = r7.f254744f
            if (r1 == 0) goto L11
            r1.close()
            r7.f254744f = r2
        L11:
            go0.k r1 = r7.f254742d
            java.lang.String r3 = r1.f254780e
            java.lang.String r1 = r1.f254781f
            java.lang.String r1 = go0.l.a(r3, r1)
            r7.f254745g = r1
            java.lang.String r3 = "mFilePath:%s"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r1)
            go0.k r1 = r7.f254742d
            java.lang.String r1 = r1.f254780e
            java.lang.Object[] r3 = new java.lang.Object[]{r1}
            java.lang.String r4 = "MicroMsg.Record.MJAudioRecordUtil"
            java.lang.String r5 = "createEncodeByType:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r3)
            boolean r3 = go0.l.c(r1)
            if (r3 != 0) goto L3c
            goto L6a
        L3c:
            java.lang.String r3 = "aac"
            boolean r3 = r3.equalsIgnoreCase(r1)
            if (r3 == 0) goto L45
            goto L6a
        L45:
            java.lang.String r3 = "mp3"
            boolean r3 = r3.equalsIgnoreCase(r1)
            if (r3 == 0) goto L4e
            goto L6a
        L4e:
            java.lang.String r3 = "wav"
            boolean r3 = r3.equalsIgnoreCase(r1)
            if (r3 == 0) goto L5c
            fo0.i r1 = new fo0.i
            r1.<init>()
            goto L6b
        L5c:
            java.lang.String r3 = "pcm"
            boolean r1 = r3.equalsIgnoreCase(r1)
            if (r1 == 0) goto L6a
            fo0.h r1 = new fo0.h
            r1.<init>()
            goto L6b
        L6a:
            r1 = r2
        L6b:
            r7.f254744f = r1
            r3 = 0
            if (r1 == 0) goto L9f
            java.lang.String r1 = r7.f254745g
            boolean r1 = go0.l.d(r1)
            if (r1 != 0) goto L7e
            java.lang.String r1 = "prepare cache file fail"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)
            return r3
        L7e:
            fo0.f r1 = r7.f254744f     // Catch: java.lang.Exception -> L8f
            java.lang.String r2 = r7.f254745g     // Catch: java.lang.Exception -> L8f
            go0.k r4 = r7.f254742d     // Catch: java.lang.Exception -> L8f
            int r5 = r4.f254777b     // Catch: java.lang.Exception -> L8f
            int r6 = r4.f254778c     // Catch: java.lang.Exception -> L8f
            int r4 = r4.f254779d     // Catch: java.lang.Exception -> L8f
            boolean r3 = r1.init(r2, r5, r6, r4)     // Catch: java.lang.Exception -> L8f
            goto L97
        L8f:
            r1 = move-exception
            java.lang.String r2 = "init encoder fail"
            java.lang.Object[] r4 = new java.lang.Object[r3]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r1, r2, r4)
        L97:
            fo0.f r0 = r7.f254744f
            fo0.e r1 = r7.f254759u
            fo0.b r0 = (fo0.b) r0
            r0.f232260a = r1
        L9f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: go0.c.c():boolean");
    }

    public final boolean d() {
        m2.j("MicroMsg.Record.MJAudioRecordMgr", "initSilkWriter", null);
        fo0.g gVar = this.f254747i;
        if (gVar != null) {
            gVar.c();
            this.f254747i = null;
        }
        String strA = l.a("silk", this.f254742d.f254781f);
        this.f254746h = strA;
        m2.j("MicroMsg.Record.MJAudioRecordMgr", "mSilkFilePath:%s", strA);
        k kVar = this.f254742d;
        this.f254747i = new fo0.g(kVar.f254777b, kVar.f254779d);
        if (!l.d(this.f254746h)) {
            m2.e("MicroMsg.Record.MJAudioRecordMgr", "prepare silk cache file fail", null);
            return false;
        }
        try {
            return this.f254747i.b(this.f254746h);
        } catch (Exception e16) {
            m2.n("MicroMsg.Record.MJAudioRecordMgr", e16, "init silkWriter fail", new Object[0]);
            return false;
        }
    }

    public final void f(int i16) {
        m2.j("MicroMsg.Record.MJAudioRecordMgr", "onError errType:%d", Integer.valueOf(i16));
        this.f254743e = j.ERROR;
        this.f254740b = false;
        b bVar = this.f254756r;
        if (bVar != null) {
            bVar.b(i16);
        }
    }

    public final boolean g() throws IllegalStateException {
        m2.j("MicroMsg.Record.MJAudioRecordMgr", "startRecordInternal", null);
        o oVar = this.f254739a;
        if (oVar != null) {
            oVar.a();
            this.f254739a = null;
            m2.j("MicroMsg.Record.MJAudioRecordMgr", "mRecorder is not null, stop it, and not callback stop event", null);
        }
        if (this.f254739a == null) {
            o oVar2 = new o(this.f254742d);
            this.f254739a = oVar2;
            a aVar = this.f254757s;
            if (aVar != null) {
                oVar2.f254795i = aVar;
            }
            oVar2.f254794h = this.f254758t;
        }
        o oVar3 = this.f254739a;
        oVar3.getClass();
        m2.j("MicroMsg.Record.MJAudioRecorder", b3.NAME, null);
        w wVar = oVar3.f254787a;
        if (wVar != null) {
            wVar.l();
            oVar3.f254787a = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        oVar3.f254793g = jCurrentTimeMillis;
        m2.j("MicroMsg.Record.MJAudioRecorder", "start time ticket:%d", Long.valueOf(jCurrentTimeMillis));
        w wVar2 = new w(oVar3.f254789c, oVar3.f254790d, oVar3.f254791e);
        oVar3.f254787a = wVar2;
        wVar2.g(oVar3.f254792f);
        oVar3.f254787a.i(false);
        w wVar3 = oVar3.f254787a;
        wVar3.f392697y = oVar3.f254796j;
        wVar3.e(oVar3.f254788b.f254785j);
        boolean zK = oVar3.f254787a.k();
        m2.j("MicroMsg.Record.MJAudioRecordMgr", "record start:%b", Boolean.valueOf(zK));
        return zK;
    }

    public boolean h(Boolean bool) {
        m2.j("MicroMsg.Record.MJAudioRecordMgr", j3.NAME, null);
        ((t0) t0.f344539d).h(new g(this, bool), "app_brand_stop_record");
        return true;
    }
}
