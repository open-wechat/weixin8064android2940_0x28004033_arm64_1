package com.tencent.mm.plugin.collect.model.voice;

import bv4.n0;
import com.tencent.cso.CsoLoader;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mapsdk.internal.ep;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.autogen.events.CollectRcvVoiceEvent;
import com.tencent.mm.autogen.events.ReInitVoiceOffLineSynthesizerEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import dl.s2;
import rd5.t0;
import rg0.j1;

/* loaded from: classes10.dex */
public class m {

    /* renamed from: i, reason: collision with root package name */
    public static boolean f90764i;

    /* renamed from: j, reason: collision with root package name */
    public static final String f90765j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f90766k;

    /* renamed from: l, reason: collision with root package name */
    public static final String f90767l;

    /* renamed from: m, reason: collision with root package name */
    public static m f90768m;

    /* renamed from: b, reason: collision with root package name */
    public t f90770b;

    /* renamed from: d, reason: collision with root package name */
    public String f90772d;

    /* renamed from: f, reason: collision with root package name */
    public final IListener f90774f;

    /* renamed from: g, reason: collision with root package name */
    public final IListener f90775g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f90776h;

    /* renamed from: a, reason: collision with root package name */
    public final Object f90769a = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final j f90771c = new j(this, new e(this));

    /* renamed from: e, reason: collision with root package name */
    public int f90773e = 0;

    static {
        String str = vj0.b.Y() + "files/wxofflinevoicenew/";
        f90765j = str;
        f90766k = str + "libreadMoney.so";
        f90767l = str + "woman_putonghua.pos";
    }

    public m() {
        final b0 b0Var = b0.f50648d;
        this.f90774f = new IListener<CheckResUpdateCacheFileEvent>(b0Var) { // from class: com.tencent.mm.plugin.collect.model.voice.F2fRcvVoiceOffLineLogic$2
            {
                this.__eventId = 905296653;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = (CheckResUpdateCacheFileEvent) iEvent;
                m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "CheckResUpdateCacheFileEvent callback", null);
                if (checkResUpdateCacheFileEvent.f51400g.f214046a == 60) {
                    synchronized (this.f90737d.f90769a) {
                        s2 s2Var = checkResUpdateCacheFileEvent.f51400g;
                        m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "CheckResUpdateCacheFileEvent resTyep:%s subType:%s md5:%s fileVersion:%s", Integer.valueOf(checkResUpdateCacheFileEvent.f51400g.f214046a), Integer.valueOf(checkResUpdateCacheFileEvent.f51400g.f214047b), s2Var.f214051f, Integer.valueOf(s2Var.f214049d));
                        int i16 = checkResUpdateCacheFileEvent.f51400g.f214047b;
                        if (i16 != 1) {
                            if (i16 == 3) {
                                m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "CheckResUpdateCacheFileEvent subType == RES_SUB_TYPE_RES", null);
                                String str = m.f90767l;
                                if (w6.k(str)) {
                                    m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", " file exists\uff0cfirst delete exist file", null);
                                    w6.h(str);
                                }
                                w6.c(checkResUpdateCacheFileEvent.f51400g.f214048c, str);
                                m.o("0", checkResUpdateCacheFileEvent.f51400g.f214051f);
                            }
                            if (m.f90764i) {
                                m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "CheckResUpdateCacheFileEvent OFF_LINE == true, do not reInit Synthesizer", null);
                            } else {
                                this.f90737d.m();
                            }
                        }
                    }
                }
                return false;
            }
        };
        this.f90775g = new IListener<ReInitVoiceOffLineSynthesizerEvent>(b0Var) { // from class: com.tencent.mm.plugin.collect.model.voice.F2fRcvVoiceOffLineLogic$3
            {
                this.__eventId = 788171318;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "ReInitVoiceOffLineSynthesizerEvent", null);
                synchronized (this.f90738d.f90769a) {
                    bp1.f.ga().sa();
                    this.f90738d.m();
                }
                return false;
            }
        };
        this.f90776h = false;
    }

    public static int c(String str, String str2, String str3, String str4) {
        CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
        String str5 = f90765j + str4 + ".pos";
        c2CDownloadRequest.fileKey = str4;
        c2CDownloadRequest.url = str2;
        c2CDownloadRequest.setSavePath(str5);
        c2CDownloadRequest.fileType = 101;
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c2CDownloadRequest.taskStartTime = jCurrentTimeMillis;
        m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "voice resource download beginTime : %s", Long.valueOf(jCurrentTimeMillis));
        return CdnLogic.startURLDownload(c2CDownloadRequest, new h(jCurrentTimeMillis, str2, str5, str4, str, str3));
    }

    public static m d() {
        synchronized (m.class) {
            if (f90768m == null) {
                f90768m = new m();
            }
        }
        return f90768m;
    }

    public static String f() {
        return (String) j1.u().d().m(y2.USERINFO_VOICE_OFFLINE_RES_ID_STRING_SYNC, "0");
    }

    public static String g(String str) {
        return r4.H("voice_offline_res_new").getString(str + ep.f30814u, "");
    }

    public static String h(String str) {
        return r4.H("voice_offline_res_new").getString(str + ep.f30813t, "");
    }

    public static void n(String str) {
        j1.u().d().x(y2.USERINFO_VOICE_OFFLINE_RES_ID_STRING_SYNC, str);
        new ReInitVoiceOffLineSynthesizerEvent().e();
    }

    public static void o(String str, String str2) {
        r4 r4VarH = r4.H("voice_offline_res_new");
        r4VarH.getClass();
        String str3 = str + ep.f30814u;
        if (str2 == null) {
            str2 = "";
        }
        r4VarH.putString(str3, str2);
    }

    public final boolean a() {
        return w6.k(f90767l) ? p(g("0")) : b();
    }

    public final boolean b() {
        String strFa = ((qw.a) ((rw.r) n0.c(rw.r.class))).fa(60, 3);
        boolean zK = w6.k(strFa);
        Boolean boolValueOf = Boolean.valueOf(zK);
        String str = f90767l;
        m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "checkDefaultResFromCache() %s no exist, cacheExist: %s", str, boolValueOf);
        if (zK) {
            long jD = w6.d(strFa, str, false);
            o("0", "");
            m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "copyFile VOICE_DEFAULT_RES_PATH result == %s", Long.valueOf(jD));
            if (!x8.B0(jD, -1L)) {
                String strMa = ((qw.a) ((rw.r) n0.c(rw.r.class))).ma(60, 3);
                o("0", strMa);
                m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "checkDefaultResEnviroment() getOriginalMd5() resMd5:%s", strMa);
                return p(strMa);
            }
        }
        return false;
    }

    public String e() {
        return x8.D0(this.f90772d, "woman_putonghua") ? "0" : this.f90772d;
    }

    public void i() {
        synchronized (this.f90769a) {
            if (f90764i) {
                m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "initTTS() OFF_LINE == true", null);
                return;
            }
            bp1.f.ga().sa();
            this.f90775g.alive();
            if (j()) {
                m2.e("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "initTTS() success!! ", null);
                f90764i = true;
            } else {
                m2.e("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "initTTS() fail!! ", null);
                f90764i = false;
            }
        }
    }

    public final boolean j() {
        boolean z16;
        int iInit;
        String strG;
        String strH;
        String str = f90765j;
        w6.v(str);
        m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", " checkResEnviroment() being ", null);
        this.f90774f.alive();
        ((qw.a) ((rw.r) n0.c(rw.r.class))).aa(60);
        String strF = f();
        m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", " resId is %s", strF);
        String string = r4.H("voice_offline_res_new").getString(strF, "");
        if (x8.K0(string) || !w6.k(string)) {
            Object[] objArr = new Object[2];
            objArr[0] = string != null ? string : "null";
            objArr[1] = Boolean.valueOf(w6.k(string));
            m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "dont have this resID resource,resPath:%s %s", objArr);
            m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "try to get default res", null);
            if (a()) {
                this.f90772d = "woman_putonghua";
                m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", " has Default Res", null);
                z16 = true;
            } else {
                this.f90772d = "";
                m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", " do not have Default Res", null);
                z16 = false;
            }
        } else {
            if (x8.D0(strF, "0")) {
                strG = g("0-1");
                strH = h("0-1");
            } else {
                strG = g(strF);
                strH = h(strF);
            }
            String str2 = strH;
            Object[] objArr2 = new Object[1];
            objArr2[0] = strG != null ? strG : "null";
            m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "checkResEnviroment() resMd5:%s", objArr2);
            if (x8.K0(strG)) {
                m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", " resMd5 is null :%s , resID:%s,version:%s", strG, strF, str2);
                this.f90772d = strF;
            } else {
                m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "checkResEnviroment() resPath: %s md5:%s", string, w6.q(string));
                if (strG.equalsIgnoreCase(w6.q(string))) {
                    m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", " resMd5 check success,resID:%s,version:%s", strF, str2);
                    this.f90772d = strF;
                } else {
                    m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", " resMd5 check failed", null);
                    g0.INSTANCE.idkeyStat(1143L, 31L, 1L, false);
                    w6.h(string);
                    if (x8.D0(strF, "0")) {
                        o("0-1", "");
                    } else {
                        o(strF, "");
                    }
                    if (a()) {
                        this.f90772d = "woman_putonghua";
                        m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", " has Default Res", null);
                        z16 = true;
                    } else {
                        m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", " do not have Default Res", null);
                        this.f90772d = "";
                        z16 = false;
                    }
                }
            }
            z16 = true;
        }
        if (!z16) {
            return false;
        }
        t tVar = this.f90770b;
        if (tVar != null) {
            try {
                tVar.a();
            } catch (Exception e16) {
                m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "synthesizer.destroy() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
                return false;
            }
        }
        t tVar2 = s.f90790a;
        this.f90770b = tVar2;
        p pVar = tVar2.f90791a;
        pVar.f90779a = this.f90771c;
        String str3 = this.f90772d;
        if (pVar.f90784f) {
            iInit = 0;
        } else {
            String str4 = str + str3 + ".pos";
            if (w6.k(str4)) {
                ((kz.a) ((lz.h) n0.c(lz.h.class))).aa();
                try {
                    if (x8.K0(null)) {
                        ((kz.a) ((lz.h) n0.c(lz.h.class))).ga("readMoney");
                        try {
                            iInit = pVar.f90782d.init(str4.getBytes());
                            m2.j("MicroMsg.OfflineVoice.InnerSynthesizer", "init ret\uff1a%s", Integer.valueOf(iInit));
                            if (iInit >= 0) {
                                pVar.f90784f = true;
                                iInit = 0;
                            }
                        } catch (Exception unused) {
                            m2.j("MicroMsg.OfflineVoice.InnerSynthesizer", "init failed:ErrorCode.TTS_INIT_ERROR ", null);
                            iInit = -201;
                        } catch (UnsatisfiedLinkError unused2) {
                            m2.j("MicroMsg.OfflineVoice.InnerSynthesizer", "init failed:ErrorCode.TTS_INIT_SO_ERROR ", null);
                            iInit = -207;
                        }
                    } else {
                        if (w6.k(null)) {
                            CsoLoader csoLoader = CsoLoader.f27464a;
                            kotlin.jvm.internal.o.g(null, ConstantsKinda.INTENT_LITEAPP_PATH);
                            throw null;
                        }
                        m2.j("MicroMsg.OfflineVoice.InnerSynthesizer", "init failed: file not exist - ErrorCode.TTS_SO_ERROR ", null);
                        iInit = -103;
                    }
                } catch (Throwable th6) {
                    m2.j("MicroMsg.OfflineVoice.InnerSynthesizer", "init() Throwable:%s %s", th6.getClass().getSimpleName(), th6.getMessage());
                }
            } else {
                m2.j("MicroMsg.OfflineVoice.InnerSynthesizer", "init failed:ErrorCode.TTS_RESOURCE_ERROR ", null);
                iInit = -101;
            }
        }
        if (iInit >= 0) {
            this.f90773e = 0;
            p pVar2 = this.f90770b.f90791a;
            pVar2.f90787i = 10.0f;
            pVar2.f90788j = 0.9f;
            return true;
        }
        m2.e("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "init failed by ret%s res:%s", Integer.valueOf(iInit), this.f90772d);
        if (!(iInit == -201)) {
            if (iInit == -207) {
                m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "ErrorCode.TTS_INIT_SO_ERROR delete %s", f90766k);
            } else if (iInit <= -2 && iInit >= -9) {
                if (x8.D0(this.f90772d, "woman_putonghua")) {
                    String str5 = f90767l;
                    w6.h(str5);
                    o("0", "");
                    int i16 = this.f90773e;
                    if (i16 < 5) {
                        this.f90773e = i16 + 1;
                        if (b()) {
                            m();
                        }
                    }
                    m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "ret:%s delete %s : %s", Integer.valueOf(iInit), str5, Integer.valueOf(this.f90773e));
                } else {
                    n("0");
                    m();
                }
            }
        } else if (!x8.D0(this.f90772d, "woman_putonghua")) {
            m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "voiceResName:%s fail, setVoiceOfflineLanguageResId(VOICE_DEFAULT_RES_ID)", this.f90772d);
            n("0");
            m();
        }
        if (iInit == -101) {
            g0.INSTANCE.idkeyStat(1143L, 1L, 1L, false);
            return false;
        }
        if (iInit == -102) {
            g0.INSTANCE.idkeyStat(1143L, 2L, 1L, false);
            return false;
        }
        if (iInit == -103) {
            g0.INSTANCE.idkeyStat(1143L, 3L, 1L, false);
            return false;
        }
        if (iInit == -104) {
            g0.INSTANCE.idkeyStat(1143L, 4L, 1L, false);
            return false;
        }
        if (iInit == -201) {
            g0.INSTANCE.idkeyStat(1143L, 5L, 1L, false);
            return false;
        }
        if (iInit == -202) {
            g0.INSTANCE.idkeyStat(1143L, 6L, 1L, false);
            return false;
        }
        if (iInit == -203) {
            g0.INSTANCE.idkeyStat(1143L, 7L, 1L, false);
            return false;
        }
        if (iInit == -204) {
            g0.INSTANCE.idkeyStat(1143L, 8L, 1L, false);
            return false;
        }
        if (iInit == -205) {
            g0.INSTANCE.idkeyStat(1143L, 9L, 1L, false);
            return false;
        }
        if (iInit == -206) {
            g0.INSTANCE.idkeyStat(1143L, 10L, 1L, false);
            return false;
        }
        if (iInit == -207) {
            g0.INSTANCE.idkeyStat(1143L, 11L, 1L, false);
            return false;
        }
        if (iInit > -2 || iInit < -9) {
            g0.INSTANCE.idkeyStat(1143L, 13L, 1L, false);
            return false;
        }
        g0.INSTANCE.idkeyStat(1143L, 12L, 1L, false);
        return false;
    }

    public void k(boolean z16) {
        m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", " begin initTTS()\uff0cdelay\uff1a%s", Boolean.valueOf(z16));
        if (z16) {
            ((t0) t0.f344539d).k(new f(this), 10000L, "initTTS");
        } else {
            ((t0) t0.f344539d).h(new g(this), "initTTS");
        }
    }

    public void l(CollectRcvVoiceEvent collectRcvVoiceEvent) {
        i iVar = new i(this, collectRcvVoiceEvent);
        this.f90771c.f90763b.add(iVar);
        p pVar = this.f90770b.f90791a;
        if (!pVar.f90784f) {
            m2.j("MicroMsg.OfflineVoice.InnerSynthesizer", "start failed:ErrorCode.TTS_START_ERROR ", null);
            return;
        }
        Thread thread = pVar.f90781c;
        if (thread != null && thread.isAlive()) {
            m2.j("MicroMsg.OfflineVoice.InnerSynthesizer", "start failed:ErrorCode.TTS_START_ERROR ", null);
            return;
        }
        String str = iVar.f90761d;
        if (str == null || str.length() > 1024) {
            m2.j("MicroMsg.OfflineVoice.InnerSynthesizer", "start failed:TTS_TEXT_ERROR", null);
            return;
        }
        ((kz.a) ((lz.h) n0.c(lz.h.class))).aa();
        pVar.f90783e = str;
        pVar.f90785g = false;
        Thread thread2 = new Thread(pVar.f90780b);
        pVar.f90781c = thread2;
        thread2.start();
    }

    public final void m() {
        if (j()) {
            f90764i = true;
            m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "reInitSynthesizer() success!!", null);
        } else {
            f90764i = false;
            m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "reInitSynthesizer() fail!!", null);
        }
    }

    public final boolean p(String str) {
        Object[] objArr = new Object[1];
        boolean z16 = x8.f182599a;
        objArr[0] = str == null ? "null" : str;
        m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "verifyDefaultRes() resMd5:%s", objArr);
        if (x8.K0(str)) {
            return true;
        }
        String str2 = f90767l;
        m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "verifyDefaultRes() %s md5:%s", str2, w6.q(str2));
        if (str.equalsIgnoreCase(w6.q(str2))) {
            return true;
        }
        g0.INSTANCE.idkeyStat(1143L, 30L, 1L, false);
        w6.h(str2);
        o("0", "");
        m2.j("MicroMsg.OfflineVoice.F2fRcvVoiceOffLineLogic", "verifyDefaultRes autoDownloadDefaultResNum:%s", Integer.valueOf(this.f90773e));
        int i16 = this.f90773e;
        if (i16 >= 5) {
            return false;
        }
        this.f90773e = i16 + 1;
        return b();
    }
}
