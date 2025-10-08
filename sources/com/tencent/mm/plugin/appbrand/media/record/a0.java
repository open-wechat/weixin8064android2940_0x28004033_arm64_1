package com.tencent.mm.plugin.appbrand.media.record;

import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.OperateRecordEvent;
import com.tencent.mm.plugin.appbrand.jsapi.audio.b3;
import com.tencent.mm.plugin.appbrand.jsapi.audio.j3;
import com.tencent.mm.plugin.appbrand.media.record.record_imp.RecordParam;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import dl.wn;

/* loaded from: classes15.dex */
public class a0 {

    /* renamed from: u, reason: collision with root package name */
    public static a0 f80841u;

    /* renamed from: v, reason: collision with root package name */
    public static final Object f80842v;

    /* renamed from: d, reason: collision with root package name */
    public RecordParam f80846d;

    /* renamed from: g, reason: collision with root package name */
    public String f80849g;

    /* renamed from: o, reason: collision with root package name */
    public q3 f80857o;

    /* renamed from: a, reason: collision with root package name */
    public z91.c f80843a = null;

    /* renamed from: b, reason: collision with root package name */
    public boolean f80844b = false;

    /* renamed from: c, reason: collision with root package name */
    public final Object f80845c = new Object();

    /* renamed from: e, reason: collision with root package name */
    public z f80847e = z.INITIALIZING;

    /* renamed from: f, reason: collision with root package name */
    public y91.e f80848f = null;

    /* renamed from: h, reason: collision with root package name */
    public boolean f80850h = false;

    /* renamed from: i, reason: collision with root package name */
    public int f80851i = 0;

    /* renamed from: j, reason: collision with root package name */
    public e4 f80852j = null;

    /* renamed from: k, reason: collision with root package name */
    public long f80853k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f80854l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f80855m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f80856n = 0;

    /* renamed from: p, reason: collision with root package name */
    public boolean f80858p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f80859q = false;

    /* renamed from: r, reason: collision with root package name */
    public final z91.b f80860r = new r(this);

    /* renamed from: s, reason: collision with root package name */
    public final y91.d f80861s = new s(this);

    /* renamed from: t, reason: collision with root package name */
    public final k f80862t = new p(this);

    static {
        m0.f80886a = new q();
        f80842v = new Object();
    }

    public static void c(a0 a0Var) {
        l lVar;
        a0Var.getClass();
        try {
            m2.j("MicroMsg.Record.AudioRecordMgr", "_start in runnable", null);
            if (!a0Var.f()) {
                a0Var.h(2);
                m2.e("MicroMsg.Record.AudioRecordMgr", "init encoder fail", null);
                return;
            }
            a0Var.f80850h = false;
            a0Var.f80851i = 0;
            if (!a0Var.f80858p) {
                a0Var.f80858p = true;
                RecordParam recordParam = a0Var.f80846d;
                if (recordParam != null && (lVar = recordParam.f80902r) != null) {
                    ((i0) lVar).f80876a = a0Var.f80862t;
                    ((i0) lVar).b();
                }
            }
            if (!a0Var.l()) {
                a0Var.h(6);
                m2.e("MicroMsg.Record.AudioRecordMgr", "start record fail", null);
                return;
            }
            y91.e eVar = a0Var.f80848f;
            wk.w wVar = a0Var.f80843a.f442886a;
            ((y91.c) eVar).d(wVar != null ? wVar.c() : 0);
            ((y91.c) a0Var.f80848f).c(a0Var.f80846d.f80898n);
            a0Var.f80855m = 0;
            a0Var.f80853k = a0Var.f80846d.f80891d;
            a0Var.f80856n = System.currentTimeMillis();
            long j16 = a0Var.f80853k;
            a0Var.f80854l = j16;
            m2.j("MicroMsg.Record.AudioRecordMgr", "mDuration:%d, mCurrentTime:%d", Long.valueOf(j16), Long.valueOf(a0Var.f80856n));
            a0Var.e().post(new y(a0Var));
            a0Var.k();
            m2.j("MicroMsg.Record.AudioRecordMgr", "start record success", null);
        } catch (Exception e16) {
            m2.n("MicroMsg.Record.AudioRecordMgr", e16, "_start", new Object[0]);
            a0Var.h(4);
        }
    }

    public static void d(a0 a0Var) {
        a0Var.getClass();
        try {
            m2.j("MicroMsg.Record.AudioRecordMgr", "_resume in runnable", null);
            if (a0Var.f80848f == null) {
                a0Var.h(3);
                m2.e("MicroMsg.Record.AudioRecordMgr", "resume record fail", null);
            } else if (a0Var.f80854l <= 0) {
                a0Var.b();
                m2.e("MicroMsg.Record.AudioRecordMgr", "resume record fail, record time reach max time, to stop record", null);
            } else if (a0Var.l()) {
                a0Var.f80856n = System.currentTimeMillis();
                m2.j("MicroMsg.Record.AudioRecordMgr", "mLimitTime:%d, currentTime:%d", Long.valueOf(a0Var.f80854l), Long.valueOf(a0Var.f80856n));
                a0Var.e().post(new m(a0Var));
                a0Var.j();
                m2.j("MicroMsg.Record.AudioRecordMgr", "resume record success", null);
            } else {
                a0Var.h(7);
                m2.e("MicroMsg.Record.AudioRecordMgr", "resume record fail", null);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Record.AudioRecordMgr", e16, "_resume", new Object[0]);
            a0Var.h(5);
        }
    }

    public static a0 g() {
        a0 a0Var;
        synchronized (f80842v) {
            if (f80841u == null) {
                f80841u = new a0();
            }
            a0Var = f80841u;
        }
        return a0Var;
    }

    public void a() {
        boolean zA;
        l lVar;
        z zVar = z.PAUSE;
        m2.j("MicroMsg.Record.AudioRecordMgr", "pause record in runnable", null);
        try {
        } catch (Exception e16) {
            m2.n("MicroMsg.Record.AudioRecordMgr", e16, "_pause", new Object[0]);
            zA = false;
        }
        if (this.f80847e == zVar) {
            m2.e("MicroMsg.Record.AudioRecordMgr", "is paused, don't pause again", null);
            return;
        }
        z91.c cVar = this.f80843a;
        if (cVar != null) {
            zA = cVar.a();
            this.f80843a = null;
        } else {
            zA = false;
        }
        RecordParam recordParam = this.f80846d;
        if (recordParam != null && (lVar = recordParam.f80902r) != null) {
            boolean zA2 = ((i0) lVar).a();
            m2.j("MicroMsg.Record.AudioRecordMgr", "isInterrupted:%b, interrupted:%b", Boolean.valueOf(this.f80859q), Boolean.valueOf(zA2));
            if (zA2 && !this.f80859q) {
                i();
            }
        }
        e().post(new n(this));
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = jCurrentTimeMillis - this.f80856n;
        m2.j("MicroMsg.Record.AudioRecordMgr", "currentTime:%d, interval:%d, mRealRecordedTime:%d", Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16), Integer.valueOf(this.f80855m));
        int i16 = (int) (this.f80855m + j16);
        this.f80855m = i16;
        long j17 = this.f80853k - i16;
        this.f80854l = j17;
        m2.j("MicroMsg.Record.AudioRecordMgr", "mLimitTime:%d, mRealRecordTime:%d", Long.valueOf(j17), Integer.valueOf(this.f80855m));
        m2.j("MicroMsg.Record.AudioRecordMgr", "stop:%b", Boolean.valueOf(zA));
        if (!zA) {
            h(8);
            m2.e("MicroMsg.Record.AudioRecordMgr", "pause record fail", null);
            return;
        }
        m2.j("MicroMsg.Record.AudioRecordMgr", "onPause", null);
        this.f80847e = zVar;
        this.f80844b = false;
        OperateRecordEvent operateRecordEvent = new OperateRecordEvent();
        wn wnVar = operateRecordEvent.f51949g;
        wnVar.f214476a = 3;
        wnVar.f214478c = "pause";
        RecordParam recordParam2 = this.f80846d;
        if (recordParam2 != null) {
            wnVar.f214485j = recordParam2.f80900p;
        }
        operateRecordEvent.b(Looper.getMainLooper());
        m2.j("MicroMsg.Record.AudioRecordMgr", "pause record success", null);
    }

    public final void b() {
        boolean zA;
        long jZ;
        z zVar = z.STOP;
        m2.j("MicroMsg.Record.AudioRecordMgr", "stop record in runnable", null);
        try {
        } catch (Exception e16) {
            m2.n("MicroMsg.Record.AudioRecordMgr", e16, "_stop", new Object[0]);
            zA = false;
        }
        if (this.f80847e == zVar) {
            m2.e("MicroMsg.Record.AudioRecordMgr", "is stopped, don't stop again", null);
            return;
        }
        z91.c cVar = this.f80843a;
        if (cVar != null) {
            zA = cVar.a();
            this.f80843a = null;
        } else {
            m2.e("MicroMsg.Record.AudioRecordMgr", "mRecorder is null, has stop record!", null);
            zA = true;
        }
        this.f80850h = true;
        m2.j("MicroMsg.Record.AudioRecordMgr", "mPcmDuration:%d", Integer.valueOf(this.f80851i));
        y91.e eVar = this.f80848f;
        if (eVar != null) {
            eVar.flush();
            this.f80848f.close();
            this.f80848f = null;
        }
        e().post(new o(this));
        if (this.f80847e == z.PAUSE) {
            m2.e("MicroMsg.Record.AudioRecordMgr", "don't calculate time again if it is pause state", null);
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.f80856n;
            m2.j("MicroMsg.Record.AudioRecordMgr", "currentTime:%d, interval:%d, mRealRecordedTime:%d", Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis2), Integer.valueOf(this.f80855m));
            int i16 = (int) (this.f80855m + jCurrentTimeMillis2);
            this.f80855m = i16;
            long j16 = this.f80853k - i16;
            this.f80854l = j16;
            m2.j("MicroMsg.Record.AudioRecordMgr", "mLimitTime:%d, mRealRecordTime:%d", Long.valueOf(j16), Integer.valueOf(this.f80855m));
        }
        m2.j("MicroMsg.Record.AudioRecordMgr", "stop:%b", Boolean.valueOf(zA));
        if (zA) {
            m2.j("MicroMsg.Record.AudioRecordMgr", "onStop", null);
            this.f80847e = zVar;
            this.f80844b = false;
            OperateRecordEvent operateRecordEvent = new OperateRecordEvent();
            wn wnVar = operateRecordEvent.f51949g;
            wnVar.f214476a = 2;
            wnVar.f214478c = "stop";
            RecordParam recordParam = this.f80846d;
            if (recordParam != null) {
                wnVar.f214485j = recordParam.f80900p;
            }
            m2.j("MicroMsg.Record.AudioRecordMgr", "mPcmDuration:%d, mRealRecordedTime%d", Integer.valueOf(this.f80851i), Integer.valueOf(this.f80855m));
            wnVar.f214477b = Math.min(this.f80851i, this.f80855m);
            String str = this.f80849g;
            wnVar.f214479d = str;
            r6 r6Var = new r6(z7.a(str));
            if (r6Var.m()) {
                m2.j("MicroMsg.Record.AudioRecordUtil", "exist audio file", null);
                jZ = r6Var.z();
            } else {
                m2.j("MicroMsg.Record.AudioRecordUtil", "audio file not exit, path:%s", str);
                jZ = -1;
            }
            wnVar.f214480e = (int) jZ;
            operateRecordEvent.b(Looper.getMainLooper());
            m2.j("MicroMsg.Record.AudioRecordMgr", "stop record success", null);
        } else {
            h(9);
            m2.e("MicroMsg.Record.AudioRecordMgr", "stop record fail", null);
        }
        this.f80846d = null;
        Long l16 = j.f80881a;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        if (jCurrentTimeMillis3 - j.f80883c <= j.f80882b.longValue()) {
            m2.e("MicroMsg.Record.AudioRecordCacheClean", "The last clean time is in AUDIO_RECORD_NO_SCAN_TIME time", null);
            return;
        }
        m2.j("MicroMsg.Record.AudioRecordCacheClean", "start clean audio record file", null);
        j.f80883c = jCurrentTimeMillis3;
        ot4.d.b(new i(), "AudioRecordCacheClean");
    }

    public final q3 e() {
        if (this.f80857o == null) {
            this.f80857o = new q3(Looper.getMainLooper());
        }
        return this.f80857o;
    }

    public final boolean f() {
        m2.j("MicroMsg.Record.AudioRecordMgr", "initEncode", null);
        y91.e eVar = this.f80848f;
        if (eVar != null) {
            eVar.close();
            this.f80848f = null;
        }
        RecordParam recordParam = this.f80846d;
        String str = recordParam.f80895h;
        String str2 = recordParam.f80896i;
        r6 r6Var = new r6(vj0.b.D(), "AudioRecord");
        if (!r6Var.m()) {
            r6Var.H();
        }
        StringBuilder sb6 = new StringBuilder("audio");
        String str3 = "";
        sb6.append(z2.a("" + str2));
        if (!TextUtils.isEmpty(str)) {
            if ("aac".equalsIgnoreCase(str)) {
                str3 = ".m4a";
            } else if ("mp3".equalsIgnoreCase(str)) {
                str3 = ".mp3";
            } else if ("wav".equalsIgnoreCase(str)) {
                str3 = ".wav";
            }
        }
        sb6.append(str3);
        r6 r6Var2 = new r6(r6Var, sb6.toString());
        r6Var2.n();
        String strO = r6Var2.o();
        this.f80849g = strO;
        m2.j("MicroMsg.Record.AudioRecordMgr", "mFilePath:%s", strO);
        y91.e eVarA = y91.b.a(this.f80846d.f80895h);
        this.f80848f = eVarA;
        boolean zInit = false;
        if (eVarA != null) {
            boolean zB = d0.b(this.f80849g);
            if (!zB) {
                m2.e("MicroMsg.Record.AudioRecordMgr", "prepare cache file fail", null);
                return zB;
            }
            try {
                y91.e eVar2 = this.f80848f;
                String str4 = this.f80849g;
                RecordParam recordParam2 = this.f80846d;
                zInit = eVar2.init(str4, recordParam2.f80892e, recordParam2.f80893f, recordParam2.f80894g);
            } catch (Exception e16) {
                m2.n("MicroMsg.Record.AudioRecordMgr", e16, "init encoder fail", new Object[0]);
            }
            ((y91.c) this.f80848f).f432959a = this.f80861s;
        }
        return zInit;
    }

    public void h(int i16) {
        m2.j("MicroMsg.Record.AudioRecordMgr", "onError errType:%d", Integer.valueOf(i16));
        z zVar = this.f80847e;
        z zVar2 = z.ERROR;
        if (zVar != zVar2) {
            m0.b(i16);
        }
        this.f80847e = zVar2;
        this.f80844b = false;
        OperateRecordEvent operateRecordEvent = new OperateRecordEvent();
        wn wnVar = operateRecordEvent.f51949g;
        wnVar.f214476a = 4;
        wnVar.f214478c = "error";
        RecordParam recordParam = this.f80846d;
        if (recordParam != null) {
            wnVar.f214485j = recordParam.f80900p;
        }
        wnVar.f214483h = i16;
        StringBuilder sb6 = new StringBuilder();
        sb6.append("errType:" + i16 + ", err:");
        switch (i16) {
            case 1:
                sb6.append("error PCM record callback");
                break;
            case 2:
                sb6.append("init encoder fail, occur exception");
                break;
            case 3:
                sb6.append("encoder un initial occur exception");
                break;
            case 4:
                sb6.append("start record occur exception");
                break;
            case 5:
                sb6.append("resume record occur exception");
                break;
            case 6:
                sb6.append("fail to start record");
                break;
            case 7:
                sb6.append("fail to resume record");
                break;
            case 8:
                sb6.append("fail to pause record");
                break;
            case 9:
                sb6.append("fail to stop record");
                break;
            default:
                switch (i16) {
                    case 15:
                        sb6.append("check param invalid");
                        break;
                    case 16:
                        sb6.append("not support format type");
                        break;
                    case 17:
                        sb6.append("fail to init mp3 encoder");
                        break;
                    case 18:
                        sb6.append("mp3 file not found exception");
                        break;
                    case 19:
                        sb6.append("mp3 encode exception");
                        break;
                    case 20:
                        sb6.append("mp3 write buffer exception");
                        break;
                    case 21:
                        sb6.append("fail to init aac encoder");
                        break;
                    case 22:
                        sb6.append("fail to create mp4 file");
                        break;
                    case 23:
                        sb6.append("aac encode exception");
                        break;
                    case 24:
                        sb6.append("create cache file fail");
                        break;
                    case 25:
                        sb6.append("init encoder fail");
                        break;
                    case 26:
                        sb6.append("not support sample rate");
                        break;
                    default:
                        sb6.append("unknow error");
                        break;
                }
        }
        wnVar.f214484i = sb6.toString();
        operateRecordEvent.b(Looper.getMainLooper());
    }

    public void i() {
        this.f80859q = true;
        m2.j("MicroMsg.Record.AudioRecordMgr", "onInterruptionBegin", null);
        OperateRecordEvent operateRecordEvent = new OperateRecordEvent();
        wn wnVar = operateRecordEvent.f51949g;
        wnVar.f214476a = 6;
        wnVar.f214478c = "interruptionBegin";
        RecordParam recordParam = this.f80846d;
        if (recordParam != null) {
            wnVar.f214485j = recordParam.f80900p;
        }
        operateRecordEvent.b(Looper.getMainLooper());
    }

    public void j() {
        m2.j("MicroMsg.Record.AudioRecordMgr", "onResume", null);
        this.f80847e = z.RESUME;
        this.f80844b = true;
        OperateRecordEvent operateRecordEvent = new OperateRecordEvent();
        wn wnVar = operateRecordEvent.f51949g;
        wnVar.f214476a = 1;
        wnVar.f214478c = "resume";
        RecordParam recordParam = this.f80846d;
        if (recordParam != null) {
            wnVar.f214485j = recordParam.f80900p;
        }
        operateRecordEvent.b(Looper.getMainLooper());
    }

    public void k() {
        m2.j("MicroMsg.Record.AudioRecordMgr", "onStart", null);
        this.f80847e = z.START;
        this.f80844b = true;
        OperateRecordEvent operateRecordEvent = new OperateRecordEvent();
        wn wnVar = operateRecordEvent.f51949g;
        wnVar.f214476a = 0;
        wnVar.f214478c = "start";
        RecordParam recordParam = this.f80846d;
        if (recordParam != null) {
            wnVar.f214485j = recordParam.f80900p;
        }
        operateRecordEvent.b(Looper.getMainLooper());
    }

    public final boolean l() throws IllegalStateException {
        m2.j("MicroMsg.Record.AudioRecordMgr", "startRecordInternal", null);
        z91.c cVar = this.f80843a;
        if (cVar != null) {
            cVar.a();
            this.f80843a = null;
            m2.j("MicroMsg.Record.AudioRecordMgr", "mRecorder is not null, stop it, and not callback stop event", null);
        }
        if (this.f80843a == null) {
            z91.c cVar2 = new z91.c(this.f80846d);
            this.f80843a = cVar2;
            cVar2.f442891f = this.f80860r;
        }
        z91.c cVar3 = this.f80843a;
        cVar3.getClass();
        m2.j("MicroMsg.Record.AppBrandRecorder", b3.NAME, null);
        wk.w wVar = cVar3.f442886a;
        if (wVar != null) {
            wVar.l();
            cVar3.f442886a = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        cVar3.f442890e = jCurrentTimeMillis;
        m2.j("MicroMsg.Record.AppBrandRecorder", "start time ticket:%d", Long.valueOf(jCurrentTimeMillis));
        cVar3.f442886a = new wk.w(cVar3.f442888c, cVar3.f442889d, cVar3.f442892g);
        RecordParam recordParam = cVar3.f442887b;
        if ("mp3".equalsIgnoreCase(recordParam.f80895h)) {
            cVar3.f442886a.g(40);
        } else {
            cVar3.f442886a.g(20);
        }
        cVar3.f442886a.i(false);
        wk.w wVar2 = cVar3.f442886a;
        wVar2.f392697y = cVar3.f442893h;
        wVar2.e(recordParam.f80901q.f80870d);
        boolean zK = cVar3.f442886a.k();
        m2.j("MicroMsg.Record.AudioRecordMgr", "record start:%b", Boolean.valueOf(zK));
        return zK;
    }

    public boolean m() {
        m2.j("MicroMsg.Record.AudioRecordMgr", j3.NAME, null);
        if (this.f80843a == null && this.f80848f == null) {
            m2.e("MicroMsg.Record.AudioRecordMgr", "mRecord is null and mAudioEncoder is null, stop fail", null);
            return false;
        }
        ot4.d.b(new x(this), "app_brand_stop_record");
        return true;
    }

    public final void n() {
        m2.j("MicroMsg.Record.AudioRecordMgr", "stopTimer", null);
        e4 e4Var = this.f80852j;
        if (e4Var != null) {
            e4Var.d();
        }
        this.f80852j = null;
    }
}
