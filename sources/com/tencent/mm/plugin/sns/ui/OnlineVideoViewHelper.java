package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.autogen.mmdata.rpt.SnsOnlineVideoReportStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PInt;
import java.util.HashMap;
import wq4.q84;

/* loaded from: classes4.dex */
public class OnlineVideoViewHelper {
    public boolean A;
    public final VideoConfigs B;
    public final Object C;

    /* renamed from: a */
    public final String f156788a;

    /* renamed from: b */
    public int f156789b;

    /* renamed from: c */
    public int f156790c;

    /* renamed from: d */
    public final HashMap f156791d;

    /* renamed from: e */
    public ez0.k f156792e;

    /* renamed from: f */
    public IVideoUICallback f156793f;

    /* renamed from: g */
    public q84 f156794g;

    /* renamed from: h */
    public int f156795h;

    /* renamed from: i */
    public String f156796i;

    /* renamed from: j */
    public String f156797j;

    /* renamed from: k */
    public String f156798k;

    /* renamed from: l */
    public int f156799l;

    /* renamed from: m */
    public int f156800m;

    /* renamed from: n */
    public int f156801n;

    /* renamed from: o */
    public int f156802o;

    /* renamed from: p */
    public boolean f156803p;

    /* renamed from: q */
    public int f156804q;

    /* renamed from: r */
    public int f156805r;

    /* renamed from: s */
    public boolean f156806s;

    /* renamed from: t */
    public boolean f156807t;

    /* renamed from: u */
    public int f156808u;

    /* renamed from: v */
    public long f156809v;

    /* renamed from: w */
    public long f156810w;

    /* renamed from: x */
    public long f156811x;

    /* renamed from: y */
    public long f156812y;

    /* renamed from: z */
    public int f156813z;

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper$1 */
    class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper$1");
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
            OnlineVideoViewHelper onlineVideoViewHelper = OnlineVideoViewHelper.this;
            IVideoUICallback iVideoUICallback = onlineVideoViewHelper.f156793f;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
            if (iVideoUICallback != null && onlineVideoViewHelper.c(0)) {
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                IVideoUICallback iVideoUICallback2 = onlineVideoViewHelper.f156793f;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                if (iVideoUICallback2 != null) {
                    SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                    boolean zJ = onlineVideoViewHelper.j();
                    SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                    if (zJ) {
                        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                        onlineVideoViewHelper.k();
                        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                        onlineVideoViewHelper.q(true);
                        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                        SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                        onlineVideoViewHelper.f156806s = true;
                        SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper$1");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper$2 */
    class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper$2");
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
            OnlineVideoViewHelper onlineVideoViewHelper = OnlineVideoViewHelper.this;
            boolean zJ = onlineVideoViewHelper.j();
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
            if (zJ) {
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                IVideoUICallback iVideoUICallback = onlineVideoViewHelper.f156793f;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                if (iVideoUICallback != null) {
                    SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                    onlineVideoViewHelper.q(false);
                    SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                }
            }
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper$2");
        }
    }

    public interface IVideoUICallback {
        int getPlayErrorCode();

        int getPlayVideoDuration();

        int getPlayVideoDurationByResume();

        VideoRptStruct getRptStruct();

        int getUiStayTime();
    }

    public static class VideoConfigs {

        /* renamed from: a */
        public int f156816a;

        /* renamed from: b */
        public int f156817b;

        /* renamed from: c */
        public int f156818c;

        private VideoConfigs() {
        }

        public /* synthetic */ VideoConfigs(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public static class VideoRptStruct {

        /* renamed from: a */
        public long f156819a = 0;

        /* renamed from: b */
        public String f156820b = "";

        /* renamed from: c */
        public int f156821c = 0;

        /* renamed from: d */
        public String f156822d = "";

        /* renamed from: e */
        public final String f156823e = "";

        /* renamed from: f */
        public String f156824f = "";

        /* renamed from: g */
        public String f156825g = "";

        /* renamed from: h */
        public String f156826h = "";

        /* renamed from: i */
        public String f156827i = "";

        /* renamed from: j */
        public String f156828j = "";

        /* renamed from: k */
        public int f156829k = 0;

        /* renamed from: l */
        public String f156830l = "";
    }

    public OnlineVideoViewHelper(IVideoUICallback iVideoUICallback) {
        String str = "MicroMsg.OnlineVideoViewHelper[" + hashCode() + ']';
        this.f156788a = str;
        this.f156789b = 0;
        this.f156790c = 0;
        this.f156791d = null;
        this.f156804q = 0;
        this.f156806s = false;
        this.f156807t = false;
        this.f156808u = 0;
        this.A = false;
        this.C = new Object();
        this.f156793f = iVideoUICallback;
        this.f156792e = new ez0.k();
        this.f156791d = new HashMap();
        VideoConfigs videoConfigs = new VideoConfigs();
        this.B = videoConfigs;
        SnsMethodCalculate.markStartTimeMs("parseConfig", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        videoConfigs.f156816a = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("SnsVideoPreloadSec", 5);
        videoConfigs.f156817b = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("SnsVideoDownloadSec", 1);
        videoConfigs.f156818c = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("SnsVideoFullDownloadPercent", 101);
        com.tencent.mm.sdk.platformtools.m2.j(str, "parseConfig preload[%d] downloadSec[%d], needFinish[%d]", Integer.valueOf(videoConfigs.f156816a), Integer.valueOf(videoConfigs.f156817b), Integer.valueOf(videoConfigs.f156818c));
        SnsMethodCalculate.markEndTimeMs("parseConfig", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        o();
        this.A = false;
    }

    public final boolean a(int i16, PInt pInt, PInt pInt2) {
        SnsMethodCalculate.markStartTimeMs("calcDownloadRange", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        pInt.value = Math.max(i16, this.f156804q);
        int i17 = this.f156790c;
        if (i17 == 1) {
            pInt.value = i16;
            pInt2.value = this.f156805r + i16;
        }
        if (i17 == 2) {
            int i18 = i16 - 8;
            pInt.value = i18;
            if (i18 < 0) {
                pInt.value = 0;
            }
            pInt2.value = pInt.value + this.f156805r + 8;
        }
        VideoConfigs videoConfigs = this.B;
        if (i17 == 3 || i17 == 4) {
            pInt.value = this.f156804q;
            pInt2.value = this.f156805r + i16 + 1 + videoConfigs.f156817b;
        }
        int i19 = pInt2.value;
        int i26 = this.f156799l;
        if (i19 >= i26 + 1) {
            pInt2.value = i26 + 1;
        }
        int i27 = pInt2.value;
        int i28 = pInt.value;
        if (i27 < i28) {
            pInt2.value = i28 + videoConfigs.f156817b;
            SnsMethodCalculate.markEndTimeMs("calcDownloadRange", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f156788a, "calcDownloadRange range[%d, %d] playTime[%d] playStatus[%d] cache[%d, %d]", Integer.valueOf(i28), Integer.valueOf(pInt2.value), Integer.valueOf(i16), Integer.valueOf(this.f156790c), Integer.valueOf(this.f156804q), Integer.valueOf(this.f156805r));
        SnsMethodCalculate.markEndTimeMs("calcDownloadRange", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        return true;
    }

    public boolean b(String str) {
        SnsMethodCalculate.markStartTimeMs("checkCallbackMediaId", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        boolean zD0 = com.tencent.mm.sdk.platformtools.x8.D0(this.f156798k, str);
        SnsMethodCalculate.markEndTimeMs("checkCallbackMediaId", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        return zD0;
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x025a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(int r18) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper.c(int):boolean");
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        com.tencent.mm.sdk.platformtools.m2.j(this.f156788a, "clear", null);
        this.A = true;
        o();
        synchronized (this.C) {
            try {
                this.f156793f = null;
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                throw th6;
            }
        }
        this.f156792e = null;
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
    }

    public final Object[] e() {
        String str;
        String str2;
        String str3;
        String str4;
        int uiStayTime;
        int playErrorCode;
        int i16;
        int playVideoDurationByResume;
        int i17;
        long j16;
        String str5;
        int playVideoDuration;
        int i18;
        SnsMethodCalculate.markStartTimeMs("createPlayVideoRpt", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        Object[] objArr = new Object[15];
        synchronized (this.C) {
            try {
                IVideoUICallback iVideoUICallback = this.f156793f;
                if (iVideoUICallback != null) {
                    playVideoDuration = iVideoUICallback.getPlayVideoDuration();
                    uiStayTime = this.f156793f.getUiStayTime();
                    playErrorCode = this.f156793f.getPlayErrorCode();
                    i16 = this.f156793f.getRptStruct().f156821c;
                    str5 = this.f156793f.getRptStruct().f156820b;
                    j16 = this.f156793f.getRptStruct().f156819a;
                    str = this.f156793f.getRptStruct().f156822d;
                    str2 = this.f156793f.getRptStruct().f156823e;
                    str3 = this.f156793f.getRptStruct().f156824f;
                    playVideoDurationByResume = this.f156793f.getPlayVideoDurationByResume();
                    i17 = this.f156793f.getRptStruct().f156829k;
                    str4 = this.f156793f.getRptStruct().f156830l;
                } else {
                    str = "";
                    str2 = "";
                    str3 = "";
                    str4 = "";
                    uiStayTime = 0;
                    playErrorCode = 0;
                    i16 = 0;
                    playVideoDurationByResume = 0;
                    i17 = 0;
                    j16 = 0;
                    str5 = "";
                    playVideoDuration = 0;
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("createPlayVideoRpt", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                throw th6;
            }
        }
        objArr[0] = Integer.valueOf(playVideoDuration);
        String str6 = str4;
        int i19 = playVideoDurationByResume;
        if (this.f156811x <= 0) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            this.f156811x = System.currentTimeMillis();
        }
        long j17 = this.f156809v;
        String str7 = str;
        if (j17 <= 0 || (i18 = (int) (this.f156811x - j17)) <= 0) {
            i18 = 0;
        }
        objArr[1] = Integer.valueOf(i18);
        if (this.f156810w <= 0) {
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            this.f156810w = System.currentTimeMillis();
        }
        int i26 = (int) (this.f156810w - this.f156809v);
        if (i26 <= 0) {
            i26 = 0;
        }
        objArr[2] = Integer.valueOf(i26);
        objArr[3] = Integer.valueOf(this.f156808u);
        if (this.f156808u > 0) {
            int i27 = this.f156813z;
            if (i27 == 0) {
                long j18 = this.f156812y;
                boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                this.f156813z = (int) (i27 + (System.currentTimeMillis() - j18));
            }
            objArr[4] = Integer.valueOf(this.f156813z / this.f156808u);
        } else {
            objArr[4] = 0;
        }
        objArr[5] = Integer.valueOf(uiStayTime);
        objArr[6] = Integer.valueOf(playErrorCode);
        objArr[7] = Integer.valueOf(i16);
        objArr[8] = str5;
        objArr[9] = Long.valueOf(j16);
        objArr[10] = str7;
        objArr[11] = str2;
        objArr[12] = str3;
        objArr[13] = Integer.valueOf(i19);
        objArr[14] = Integer.valueOf(i17);
        objArr[15] = str6;
        SnsMethodCalculate.markEndTimeMs("createPlayVideoRpt", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        return objArr;
    }

    public void f(String str, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("dealDataAvailable", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        this.f156807t = false;
        String str2 = this.f156788a;
        if (i16 <= -1 || i17 <= -1) {
            com.tencent.mm.sdk.platformtools.m2.s(str2, "deal data available error offset[%d], length[%d]", Integer.valueOf(i16), Integer.valueOf(i17));
            SnsMethodCalculate.markEndTimeMs("dealDataAvailable", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
            return;
        }
        if (b(str)) {
            Integer num = (Integer) this.f156791d.get(this.f156798k + i16 + "_" + i17);
            if (num == null || num.intValue() <= 0) {
                try {
                    this.f156804q = this.f156792e.d(i16, i17);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e(str2, "deal data available file pos to video time error: " + e16.toString(), null);
                }
            } else {
                this.f156804q = num.intValue();
            }
            com.tencent.mm.sdk.platformtools.m2.j(str2, "deal data available. offset[%d] length[%d] cachePlayTime[%d]", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(this.f156804q));
        }
        SnsMethodCalculate.markEndTimeMs("dealDataAvailable", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
    }

    public void g(long j16, long j17, boolean z16) {
        ez0.k kVar;
        SnsMethodCalculate.markStartTimeMs("dealMoovReady", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        Object[] objArr = {Long.valueOf(j16), Integer.valueOf(this.f156799l), this.f156798k, Long.valueOf(j17), Long.valueOf(this.f156809v)};
        String str = this.f156788a;
        com.tencent.mm.sdk.platformtools.m2.j(str, "deal moov ready moovPos %d, timeDuration %d, cdnMediaId %s startDownload[%d %d]", objArr);
        if (this.f156799l != 0) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "moov had callback, do nothing.", null);
            SnsMethodCalculate.markEndTimeMs("dealMoovReady", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
            return;
        }
        long j18 = this.f156809v;
        if (j17 > j18) {
            j18 = j17;
        }
        this.f156809v = j18;
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.f156810w = System.currentTimeMillis();
        try {
            kVar = this.f156792e;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "deal moov ready error: " + e16.toString(), null);
        }
        if (kVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "parser is null, thread is error.", null);
            SnsMethodCalculate.markEndTimeMs("dealMoovReady", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
            return;
        }
        if (kVar.a(this.f156797j, j16)) {
            int i16 = this.f156792e.f224669f;
            this.f156799l = i16;
            com.tencent.mm.sdk.platformtools.m2.j(str, "mp4 parse moov success. duration %d cdnMediaId %s isFastStart %b", Integer.valueOf(i16), this.f156798k, Boolean.valueOf(z16));
            if (!z16) {
                SnsMethodCalculate.markStartTimeMs("prepareVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper$1");
                        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                        OnlineVideoViewHelper onlineVideoViewHelper = OnlineVideoViewHelper.this;
                        IVideoUICallback iVideoUICallback = onlineVideoViewHelper.f156793f;
                        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                        if (iVideoUICallback != null && onlineVideoViewHelper.c(0)) {
                            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                            IVideoUICallback iVideoUICallback2 = onlineVideoViewHelper.f156793f;
                            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                            if (iVideoUICallback2 != null) {
                                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                                boolean zJ = onlineVideoViewHelper.j();
                                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                                if (zJ) {
                                    SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                                    onlineVideoViewHelper.k();
                                    SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                                    SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                                    onlineVideoViewHelper.q(true);
                                    SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                                    SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                                    onlineVideoViewHelper.f156806s = true;
                                    SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                                }
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper$1");
                    }
                });
                SnsMethodCalculate.markEndTimeMs("prepareVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
            }
            if (this.f156802o == -1) {
                this.f156790c = 1;
            } else {
                this.f156790c = 2;
            }
            SnsMethodCalculate.markStartTimeMs("rptMoovSuc", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 204L, 1L, false);
            SnsMethodCalculate.markEndTimeMs("rptMoovSuc", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        } else {
            com.tencent.mm.sdk.platformtools.m2.s(str, "mp4 parse moov error. cdnMediaId %s", this.f156798k);
            aw0.m2.ga().n(this.f156798k, 0, -1, 0);
            SnsMethodCalculate.markStartTimeMs("rptMoovFail", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(354L, 205L, 1L, false);
            g0Var.c(13836, 402, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()), "");
            SnsMethodCalculate.markEndTimeMs("rptMoovFail", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        }
        SnsMethodCalculate.markEndTimeMs("dealMoovReady", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
    }

    public void h(String str, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("dealProgressCallback", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        if (b(str)) {
            this.f156800m = i17;
            this.f156801n = (i16 * 100) / i17;
            com.tencent.mm.sdk.platformtools.m2.j(this.f156788a, "deal video[%s] progress callback[%d, %d]. downloadedPercent[%d]", this.f156798k, Integer.valueOf(i16), Integer.valueOf(this.f156800m), Integer.valueOf(this.f156801n));
        }
        if (this.f156801n >= 100) {
            this.f156789b = 3;
        }
        SnsMethodCalculate.markEndTimeMs("dealProgressCallback", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
    }

    public void i() {
        SnsMethodCalculate.markStartTimeMs("dealStreamFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        Object[] objArr = {Integer.valueOf(this.f156790c), this.f156798k};
        String str = this.f156788a;
        com.tencent.mm.sdk.platformtools.m2.j(str, "deal stream finish. playStatus %d cdnMediaId %s", objArr);
        this.f156807t = false;
        this.f156789b = 3;
        SnsMethodCalculate.markStartTimeMs("rptDownloadFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 206L, 1L, false);
        SnsMethodCalculate.markEndTimeMs("rptDownloadFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        int i16 = this.f156790c;
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "it had not moov callback and download finish start to play video.", null);
            l();
        } else if (i16 == 5) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "it had play error, it request all video data finish, start to play." + this.f156798k, null);
            l();
        }
        SnsMethodCalculate.markEndTimeMs("dealStreamFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
    }

    public final boolean j() {
        SnsMethodCalculate.markStartTimeMs("isPlayAllowed", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        synchronized (this.C) {
            try {
                IVideoUICallback iVideoUICallback = this.f156793f;
                if (iVideoUICallback == null) {
                    SnsMethodCalculate.markEndTimeMs("isPlayAllowed", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                    return false;
                }
                SnsMethodCalculate.markStartTimeMs("isPlayAllowed", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                boolean z16 = ((OnlineVideoView) iVideoUICallback).f156710q1;
                SnsMethodCalculate.markEndTimeMs("isPlayAllowed", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                com.tencent.mm.sdk.platformtools.m2.j(this.f156788a, "isPlayAllowed: %s", Boolean.toString(z16));
                OnlineVideoView onlineVideoView = (OnlineVideoView) this.f156793f;
                onlineVideoView.getClass();
                SnsMethodCalculate.markStartTimeMs("isPlayAllowed", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                boolean z17 = onlineVideoView.f156710q1;
                SnsMethodCalculate.markEndTimeMs("isPlayAllowed", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                SnsMethodCalculate.markEndTimeMs("isPlayAllowed", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                return z17;
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("isPlayAllowed", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                throw th6;
            }
        }
    }

    public final void k() {
        SnsMethodCalculate.markStartTimeMs("noteStartTimeStamp", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        if (this.f156811x == 0) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            this.f156811x = System.currentTimeMillis();
        }
        SnsMethodCalculate.markEndTimeMs("noteStartTimeStamp", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
    }

    public final void l() {
        SnsMethodCalculate.markStartTimeMs("playOfflineVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        com.tencent.mm.sdk.platformtools.m2.j(this.f156788a, "play offline video %s ", this.f156798k);
        k();
        com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper.2
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper$2");
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                OnlineVideoViewHelper onlineVideoViewHelper = OnlineVideoViewHelper.this;
                boolean zJ = onlineVideoViewHelper.j();
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                if (zJ) {
                    SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                    IVideoUICallback iVideoUICallback = onlineVideoViewHelper.f156793f;
                    SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                    if (iVideoUICallback != null) {
                        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                        onlineVideoViewHelper.q(false);
                        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper$2");
            }
        });
        SnsMethodCalculate.markEndTimeMs("playOfflineVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
    }

    public void m() {
        SnsMethodCalculate.markStartTimeMs("requestAllData", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        String str = this.f156798k + "0_-1";
        HashMap map = this.f156791d;
        if (!map.containsKey(str)) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f156788a, "request all data. [%s]", this.f156798k);
            aw0.m2.ga().n(this.f156798k, 0, -1, 0);
            map.put(str, 0);
            SnsMethodCalculate.markStartTimeMs("rptRequestAllData", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(354L, 207L, 1L, false);
            g0Var.c(13836, 403, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()), "");
            SnsMethodCalculate.markEndTimeMs("rptRequestAllData", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        }
        this.f156790c = 5;
        this.f156803p = true;
        this.f156806s = false;
        SnsMethodCalculate.markEndTimeMs("requestAllData", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean n(int r17, int r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper.n(int, int, boolean):boolean");
    }

    public void o() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        this.f156798k = "";
        this.f156802o = -1;
        this.f156804q = 0;
        this.f156799l = 0;
        this.f156808u = 0;
        this.f156790c = 0;
        this.f156789b = 0;
        this.f156803p = false;
        this.f156806s = false;
        this.f156807t = false;
        this.f156791d.clear();
        this.f156794g = null;
        this.f156795h = 0;
        this.f156796i = null;
        VideoConfigs videoConfigs = this.B;
        if (videoConfigs != null) {
            this.f156805r = videoConfigs.f156816a;
        }
        this.f156810w = 0L;
        this.f156809v = 0L;
        this.f156813z = 0;
        long j16 = 0;
        this.f156812y = j16;
        this.f156811x = j16;
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
    }

    public boolean p() {
        boolean z16;
        String str;
        String str2 = "stopStreamDownload";
        SnsMethodCalculate.markStartTimeMs("stopStreamDownload", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f156798k)) {
            SnsMethodCalculate.markStartTimeMs("rptVideoPause", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
            Object[] objArrE = e();
            long j16 = 0;
            PInt pInt = new PInt();
            new PInt().value = 0;
            pInt.value = 0;
            int iD = com.tencent.mm.sdk.platformtools.w4.d(com.tencent.mm.sdk.platformtools.a3.f181960a);
            int iMax = Math.max(((Integer) objArrE[1]).intValue(), 0);
            int iIntValue = ((Integer) objArrE[2]).intValue();
            int iIntValue2 = ((Integer) objArrE[3]).intValue();
            int iMax2 = Math.max(((Integer) objArrE[4]).intValue(), 0);
            int iIntValue3 = ((Integer) objArrE[5]).intValue();
            int iIntValue4 = ((Integer) objArrE[6]).intValue();
            int iIntValue5 = ((Integer) objArrE[7]).intValue();
            String str3 = (String) objArrE[8];
            int iIntValue6 = ((Long) objArrE[9]).intValue();
            String str4 = (String) objArrE[10];
            String str5 = (String) objArrE[11];
            String str6 = (String) objArrE[12];
            long jIntValue = ((Integer) objArrE[13]).intValue() * 1000;
            int iIntValue7 = ((Integer) objArrE[14]).intValue();
            long jL = com.tencent.mm.vfs.w6.l(str6);
            SnsOnlineVideoReportStruct snsOnlineVideoReportStruct = new SnsOnlineVideoReportStruct();
            snsOnlineVideoReportStruct.f57742n = iD;
            snsOnlineVideoReportStruct.f57728g = j16;
            snsOnlineVideoReportStruct.K = j16;
            snsOnlineVideoReportStruct.f57726f = jL;
            snsOnlineVideoReportStruct.N = snsOnlineVideoReportStruct.b("SnsPublishid", str4, true);
            snsOnlineVideoReportStruct.f57722d = snsOnlineVideoReportStruct.b("SnsVideoUrl", str5, true);
            snsOnlineVideoReportStruct.f57732i = jIntValue;
            snsOnlineVideoReportStruct.f57734j = iMax;
            snsOnlineVideoReportStruct.f57736k = iIntValue;
            snsOnlineVideoReportStruct.f57738l = iIntValue2;
            snsOnlineVideoReportStruct.f57740m = iMax2;
            snsOnlineVideoReportStruct.I = iIntValue3;
            snsOnlineVideoReportStruct.f57718J = iIntValue4;
            snsOnlineVideoReportStruct.V = iIntValue5;
            z16 = true;
            snsOnlineVideoReportStruct.W = snsOnlineVideoReportStruct.b("AutoPlaySessionID", str3, true);
            snsOnlineVideoReportStruct.X = iIntValue6;
            snsOnlineVideoReportStruct.f57759v0 = iIntValue7;
            snsOnlineVideoReportStruct.k();
            str = "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper";
            SnsMethodCalculate.markEndTimeMs("rptVideoPause", str);
            str2 = "stopStreamDownload";
        } else {
            boolean z17 = this.f156789b == 3;
            com.tencent.mm.sdk.platformtools.m2.j(this.f156788a, "stop online download video %s isFinish %b percent %d", this.f156798k, Boolean.valueOf(z17), Integer.valueOf(this.f156801n));
            com.tencent.mm.plugin.sns.model.l4.dd().w(this.f156798k, e());
            if (this.f156801n >= this.B.f156818c && !z17) {
                com.tencent.mm.plugin.sns.model.l4.dd().m(this.f156794g, this.f156795h, this.f156796i, false, false, 36, this.f156798k);
            }
            SnsMethodCalculate.markStartTimeMs("rptStopDownload", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 203L, 1L, false);
            SnsMethodCalculate.markEndTimeMs("rptStopDownload", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
            str = "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper";
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs(str2, str);
        return z16;
    }

    public final void q(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("uiPrepareVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        synchronized (this.C) {
            try {
                IVideoUICallback iVideoUICallback = this.f156793f;
                if (iVideoUICallback != null) {
                    ((OnlineVideoView) iVideoUICallback).D(this.f156797j, z16);
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("uiPrepareVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("uiPrepareVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
    }

    public final boolean r() {
        SnsMethodCalculate.markStartTimeMs("uiResumeByDataGain", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        synchronized (this.C) {
            try {
                IVideoUICallback iVideoUICallback = this.f156793f;
                if (iVideoUICallback == null) {
                    SnsMethodCalculate.markEndTimeMs("uiResumeByDataGain", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                    return true;
                }
                boolean zG = ((OnlineVideoView) iVideoUICallback).G();
                SnsMethodCalculate.markEndTimeMs("uiResumeByDataGain", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                return zG;
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("uiResumeByDataGain", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                throw th6;
            }
        }
    }

    public final void s(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("uiSeek", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        synchronized (this.C) {
            try {
                IVideoUICallback iVideoUICallback = this.f156793f;
                if (iVideoUICallback != null) {
                    ((OnlineVideoView) iVideoUICallback).J(i16, z16);
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("uiSeek", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("uiSeek", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
    }

    public final void t(int i16) {
        SnsMethodCalculate.markStartTimeMs("uiUpdateVideoUI", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
        synchronized (this.C) {
            try {
                IVideoUICallback iVideoUICallback = this.f156793f;
                if (iVideoUICallback != null) {
                    ((OnlineVideoView) iVideoUICallback).X(i16 * 1000);
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("uiUpdateVideoUI", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("uiUpdateVideoUI", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
    }
}
