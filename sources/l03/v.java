package l03;

import android.os.Looper;
import com.tencent.mm.plugin.appbrand.jsapi.audio.j3;
import com.tencent.mm.plugin.appbrand.media.record.i0;
import com.tencent.mm.plugin.appbrand.media.record.m0;
import com.tencent.mm.plugin.appbrand.media.record.record_imp.RecordParam;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.concurrent.ExecutionException;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import rd5.u0;
import wk.w;

/* loaded from: classes15.dex */
public class v {
    public static final Object A;

    /* renamed from: z, reason: collision with root package name */
    public static v f295041z;

    /* renamed from: d, reason: collision with root package name */
    public RecordParam f295045d;

    /* renamed from: g, reason: collision with root package name */
    public String f295048g;

    /* renamed from: k, reason: collision with root package name */
    public String f295052k;

    /* renamed from: t, reason: collision with root package name */
    public q3 f295061t;

    /* renamed from: a, reason: collision with root package name */
    public e f295042a = null;

    /* renamed from: b, reason: collision with root package name */
    public boolean f295043b = false;

    /* renamed from: c, reason: collision with root package name */
    public final Object f295044c = new Object();

    /* renamed from: e, reason: collision with root package name */
    public u f295046e = u.INITIALIZING;

    /* renamed from: f, reason: collision with root package name */
    public y91.e f295047f = null;

    /* renamed from: h, reason: collision with root package name */
    public boolean f295049h = false;

    /* renamed from: i, reason: collision with root package name */
    public int f295050i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f295051j = -1;

    /* renamed from: l, reason: collision with root package name */
    public int f295053l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f295054m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f295055n = 1;

    /* renamed from: o, reason: collision with root package name */
    public e4 f295056o = null;

    /* renamed from: p, reason: collision with root package name */
    public long f295057p = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f295058q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f295059r = 0;

    /* renamed from: s, reason: collision with root package name */
    public long f295060s = 0;

    /* renamed from: u, reason: collision with root package name */
    public boolean f295062u = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f295063v = false;

    /* renamed from: w, reason: collision with root package name */
    public final d f295064w = new m(this);

    /* renamed from: x, reason: collision with root package name */
    public final y91.d f295065x = new n(this);

    /* renamed from: y, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.media.record.k f295066y = new k(this);

    static {
        m0.f80886a = new l();
        A = new Object();
    }

    public static void c(v vVar) {
        com.tencent.mm.plugin.appbrand.media.record.l lVar;
        vVar.getClass();
        try {
            m2.j("MicroMsg.LiteAppRecordMgr", "LiteAppRecorderManager _start in runnable", null);
            vVar.f295052k = "";
            if (!vVar.f()) {
                vVar.h(2);
                m2.e("MicroMsg.LiteAppRecordMgr", "init encoder fail", null);
                vVar.f295052k = "init encoder fail";
                return;
            }
            vVar.f295049h = false;
            vVar.f295050i = 0;
            if (!vVar.f295062u) {
                vVar.f295062u = true;
                RecordParam recordParam = vVar.f295045d;
                if (recordParam != null && (lVar = recordParam.f80902r) != null) {
                    ((i0) lVar).f80876a = vVar.f295066y;
                    ((i0) lVar).b();
                }
            }
            if (!vVar.j()) {
                vVar.h(6);
                m2.e("MicroMsg.LiteAppRecordMgr", "start record fail", null);
                return;
            }
            y91.e eVar = vVar.f295047f;
            w wVar = vVar.f295042a.f295010a;
            ((y91.c) eVar).d(wVar != null ? wVar.c() : 0);
            ((y91.c) vVar.f295047f).c(vVar.f295045d.f80898n);
            vVar.f295059r = 0;
            vVar.f295057p = vVar.f295045d.f80891d;
            vVar.f295060s = System.currentTimeMillis();
            long j16 = vVar.f295057p;
            vVar.f295058q = j16;
            m2.j("MicroMsg.LiteAppRecordMgr", "mDuration:%d, mCurrentTime:%d", Long.valueOf(j16), Long.valueOf(vVar.f295060s));
            vVar.e().post(new g(vVar));
            m2.j("MicroMsg.LiteAppRecordMgr", "onStart", null);
            vVar.f295046e = u.START;
            vVar.f295043b = true;
            m2.j("MicroMsg.LiteAppRecordMgr", "start record success", null);
        } catch (Exception e16) {
            m2.n("MicroMsg.LiteAppRecordMgr", e16, "_start", new Object[0]);
            vVar.h(4);
        }
    }

    public static void d(v vVar) {
        vVar.getClass();
        try {
            m2.j("MicroMsg.LiteAppRecordMgr", "_resume in runnable", null);
            vVar.f295052k = "";
            if (vVar.f295047f == null) {
                vVar.h(3);
                m2.e("MicroMsg.LiteAppRecordMgr", "resume record fail, mAudioEncoder is null", null);
                vVar.f295052k = "resume record fail, mAudioEncoder is null";
            } else if (vVar.f295058q <= 0) {
                vVar.b();
                m2.e("MicroMsg.LiteAppRecordMgr", "resume record fail, record time reach max time, to stop record", null);
                vVar.f295052k = "resume record fail, record time reach max time, to stop record";
            } else if (vVar.j()) {
                vVar.f295060s = System.currentTimeMillis();
                m2.j("MicroMsg.LiteAppRecordMgr", "mLimitTime:%d, currentTime:%d", Long.valueOf(vVar.f295058q), Long.valueOf(vVar.f295060s));
                vVar.e().post(new h(vVar));
                m2.j("MicroMsg.LiteAppRecordMgr", "onResume", null);
                vVar.f295046e = u.RESUME;
                vVar.f295043b = true;
                m2.j("MicroMsg.LiteAppRecordMgr", "resume record success", null);
            } else {
                vVar.h(7);
                m2.e("MicroMsg.LiteAppRecordMgr", "resume record fail", null);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.LiteAppRecordMgr", e16, "_resume", new Object[0]);
            vVar.h(5);
        }
    }

    public static v g() {
        v vVar;
        synchronized (A) {
            if (f295041z == null) {
                f295041z = new v();
            }
            vVar = f295041z;
        }
        return vVar;
    }

    public void a() {
        boolean zA;
        com.tencent.mm.plugin.appbrand.media.record.l lVar;
        u uVar = u.PAUSE;
        m2.j("MicroMsg.LiteAppRecordMgr", "pause record in runnable", null);
        this.f295052k = "";
        try {
        } catch (Exception e16) {
            m2.n("MicroMsg.LiteAppRecordMgr", e16, "_pause", new Object[0]);
            zA = false;
        }
        if (this.f295046e == uVar) {
            m2.e("MicroMsg.LiteAppRecordMgr", "recorder is paused, don't pause again", null);
            this.f295052k = "recorder is paused, don't pause again";
            return;
        }
        e eVar = this.f295042a;
        if (eVar != null) {
            zA = eVar.a();
            this.f295042a = null;
        } else {
            zA = false;
        }
        RecordParam recordParam = this.f295045d;
        if (recordParam != null && (lVar = recordParam.f80902r) != null) {
            boolean zA2 = ((i0) lVar).a();
            m2.j("MicroMsg.LiteAppRecordMgr", "isInterrupted:%b, interrupted:%b", Boolean.valueOf(this.f295063v), Boolean.valueOf(zA2));
            if (zA2 && !this.f295063v) {
                this.f295063v = true;
                m2.j("MicroMsg.LiteAppRecordMgr", "onInterruptionBegin", null);
            }
        }
        e().post(new i(this));
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = jCurrentTimeMillis - this.f295060s;
        m2.j("MicroMsg.LiteAppRecordMgr", "currentTime:%d, interval:%d, mRealRecordedTime:%d", Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16), Integer.valueOf(this.f295059r));
        int i16 = (int) (this.f295059r + j16);
        this.f295059r = i16;
        long j17 = this.f295057p - i16;
        this.f295058q = j17;
        m2.j("MicroMsg.LiteAppRecordMgr", "mLimitTime:%d, mRealRecordTime:%d", Long.valueOf(j17), Integer.valueOf(this.f295059r));
        m2.j("MicroMsg.LiteAppRecordMgr", "stop:%b", Boolean.valueOf(zA));
        if (!zA) {
            h(8);
            m2.e("MicroMsg.LiteAppRecordMgr", "pause record fail", null);
        } else {
            m2.j("MicroMsg.LiteAppRecordMgr", "onPause", null);
            this.f295046e = uVar;
            this.f295043b = false;
            m2.j("MicroMsg.LiteAppRecordMgr", "pause record success", null);
        }
    }

    public final void b() {
        boolean zA;
        u uVar = u.STOP;
        m2.j("MicroMsg.LiteAppRecordMgr", "stop record in runnable", null);
        this.f295052k = "";
        try {
        } catch (Exception e16) {
            m2.n("MicroMsg.LiteAppRecordMgr", e16, "_stop", new Object[0]);
            zA = false;
        }
        if (this.f295046e == uVar) {
            m2.e("MicroMsg.LiteAppRecordMgr", "recorder is stopped, don't stop again", null);
            this.f295052k = "recorder is stopped, don't stop again";
            return;
        }
        e eVar = this.f295042a;
        if (eVar != null) {
            zA = eVar.a();
            this.f295042a = null;
        } else {
            m2.e("MicroMsg.LiteAppRecordMgr", "mRecorder is null, has stop record!", null);
            zA = true;
        }
        this.f295049h = true;
        m2.j("MicroMsg.LiteAppRecordMgr", "mPcmDuration:%d", Integer.valueOf(this.f295050i));
        y91.e eVar2 = this.f295047f;
        if (eVar2 != null) {
            eVar2.flush();
            this.f295047f.close();
            this.f295047f = null;
        }
        e().post(new j(this));
        if (this.f295046e == u.PAUSE) {
            m2.e("MicroMsg.LiteAppRecordMgr", "don't calculate time again if it is pause state", null);
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.f295060s;
            m2.j("MicroMsg.LiteAppRecordMgr", "currentTime:%d, interval:%d, mRealRecordedTime:%d", Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis2), Integer.valueOf(this.f295059r));
            int i16 = (int) (this.f295059r + jCurrentTimeMillis2);
            this.f295059r = i16;
            long j16 = this.f295057p - i16;
            this.f295058q = j16;
            m2.j("MicroMsg.LiteAppRecordMgr", "mLimitTime:%d, mRealRecordTime:%d", Long.valueOf(j16), Integer.valueOf(this.f295059r));
        }
        m2.j("MicroMsg.LiteAppRecordMgr", "stop:%b", Boolean.valueOf(zA));
        if (zA) {
            m2.j("MicroMsg.LiteAppRecordMgr", "onStop", null);
            this.f295046e = uVar;
            this.f295043b = false;
            m2.j("MicroMsg.LiteAppRecordMgr", "stop record success", null);
        } else {
            h(9);
            m2.e("MicroMsg.LiteAppRecordMgr", "stop record fail", null);
        }
        String str = this.f295045d.f80900p;
        Long l16 = b.f295005a;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        if (jCurrentTimeMillis3 - b.f295007c <= b.f295006b.longValue()) {
            m2.e("MicroMsg.LiteAppRecordCacheClean", "The last clean time is in AUDIO_RECORD_NO_SCAN_TIME time", null);
        } else {
            m2.j("MicroMsg.LiteAppRecordCacheClean", "start clean audio record file", null);
            b.f295007c = jCurrentTimeMillis3;
            ((t0) t0.f344539d).h(new a(str), "LiteAppRecorderCacheClean");
        }
        this.f295045d = null;
    }

    public final q3 e() {
        if (this.f295061t == null) {
            this.f295061t = new q3(Looper.getMainLooper());
        }
        return this.f295061t;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean f() {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l03.v.f():boolean");
    }

    public void h(int i16) {
        m2.j("MicroMsg.LiteAppRecordMgr", "onError errType:%d", Integer.valueOf(i16));
        u uVar = this.f295046e;
        u uVar2 = u.ERROR;
        if (uVar != uVar2) {
            m0.b(i16);
        }
        this.f295046e = uVar2;
        this.f295043b = false;
    }

    public String i(String str, String str2, boolean z16) {
        if (x8.K0(str)) {
            str = "";
        }
        if (x8.K0(str2)) {
            str2 = "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, str);
            jSONObject.put("error", str2);
            jSONObject.put("isNoisy", z16);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public final boolean j() throws IllegalStateException {
        m2.j("MicroMsg.LiteAppRecordMgr", "startRecordInternal", null);
        e eVar = this.f295042a;
        if (eVar != null) {
            eVar.a();
            this.f295042a = null;
            m2.j("MicroMsg.LiteAppRecordMgr", "mRecorder is not null, stop it", null);
        }
        if (this.f295042a == null) {
            this.f295054m = 0;
            this.f295055n = 1;
            e eVar2 = new e(this.f295045d);
            this.f295042a = eVar2;
            eVar2.f295015f = this.f295064w;
        }
        e eVar3 = this.f295042a;
        eVar3.getClass();
        m2.j("MicroMsg.LiteAppRecorder", "LiteApp startRecord", null);
        w wVar = eVar3.f295010a;
        if (wVar != null) {
            wVar.l();
            eVar3.f295010a = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        eVar3.f295014e = jCurrentTimeMillis;
        m2.j("MicroMsg.LiteAppRecorder", "LiteApp start record time ticket:%d", Long.valueOf(jCurrentTimeMillis));
        eVar3.f295010a = new w(eVar3.f295012c, eVar3.f295013d, eVar3.f295016g);
        RecordParam recordParam = eVar3.f295011b;
        if ("mp3".equalsIgnoreCase(recordParam.f80895h)) {
            eVar3.f295010a.g(40);
        } else {
            eVar3.f295010a.g(20);
        }
        eVar3.f295010a.i(false);
        w wVar2 = eVar3.f295010a;
        wVar2.f392697y = eVar3.f295017h;
        wVar2.e(recordParam.f80901q.f80870d);
        boolean zK = eVar3.f295010a.k();
        m2.j("MicroMsg.LiteAppRecordMgr", "record start:%b", Boolean.valueOf(zK));
        return zK;
    }

    public String k() {
        m2.j("MicroMsg.LiteAppRecordMgr", j3.NAME, null);
        boolean z16 = false;
        if (this.f295042a == null && this.f295047f == null) {
            m2.e("MicroMsg.LiteAppRecordMgr", "mRecord is null and mAudioEncoder is null, stop fail", null);
            return i("", "mRecord is null and mAudioEncoder is null, stop fail", false);
        }
        u0 u0Var = t0.f344539d;
        t tVar = new t(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        try {
            t0Var.k(tVar, 0L, "lite_app_stop_record").get();
        } catch (InterruptedException | ExecutionException unused) {
        }
        int i16 = this.f295053l;
        if (i16 != 0 && this.f295054m >= i16) {
            this.f295054m = 0;
            z16 = true;
            this.f295055n = 1;
        }
        return i(this.f295048g, this.f295052k, z16);
    }

    public final void l() {
        m2.j("MicroMsg.LiteAppRecordMgr", "LiteAppRecorderManager stopTimer", null);
        e4 e4Var = this.f295056o;
        if (e4Var != null) {
            e4Var.d();
        }
        this.f295056o = null;
    }
}
