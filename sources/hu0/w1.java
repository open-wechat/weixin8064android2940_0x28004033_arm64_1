package hu0;

import android.os.Looper;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.autogen.mmdata.rpt.ErrorMsgInfoStruct;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class w1 implements dm.e, com.tencent.mm.modelbase.u0 {

    /* renamed from: v */
    public static final long[] f265143v = {0, 2, 5, 7, 10, 15, 20, 30, 50, 70, 100, 200, 400, 600, 800, 1000, 3000, 5000, 10000, 20000, 30000, 40000, 50000, 60000, 120000};

    /* renamed from: w */
    public static final int[] f265144w = {10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34};

    /* renamed from: x */
    public static int f265145x = -1;

    /* renamed from: d */
    public int f265146d = -1;

    /* renamed from: e */
    public final ConcurrentHashMap f265147e = new ConcurrentHashMap();

    /* renamed from: f */
    public final ConcurrentHashMap f265148f;

    /* renamed from: g */
    public final e4 f265149g;

    /* renamed from: h */
    public final com.tencent.mm.app.k2 f265150h;

    /* renamed from: i */
    public de5.c f265151i;

    /* renamed from: m */
    public Thread f265152m;

    /* renamed from: n */
    public final Runnable f265153n;

    /* renamed from: o */
    public final ConcurrentHashMap f265154o;

    /* renamed from: p */
    public boolean f265155p;

    /* renamed from: q */
    public final Queue f265156q;

    /* renamed from: r */
    public final Map f265157r;

    /* renamed from: s */
    public final Map f265158s;

    /* renamed from: t */
    public final Map f265159t;

    /* renamed from: u */
    public final HashSet f265160u;

    public w1() {
        new ConcurrentHashMap();
        this.f265148f = new ConcurrentHashMap();
        e4 e4Var = new e4(Looper.getMainLooper(), (d4) new l1(this), true);
        this.f265149g = e4Var;
        n1 n1Var = new n1(this);
        this.f265150h = n1Var;
        this.f265151i = null;
        this.f265152m = null;
        this.f265153n = new o1(this);
        this.f265154o = new ConcurrentHashMap();
        this.f265155p = nu0.b.f314681a;
        this.f265156q = new LinkedList();
        this.f265157r = new HashMap();
        this.f265158s = new ConcurrentHashMap();
        this.f265159t = new HashMap();
        this.f265160u = new HashSet();
        rg0.j1.d().a(379, this);
        if (d()) {
            n1Var.alive();
            e4Var.c(60000L, 60000L);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "summersafecdn CdnTransportService init[%s] stack[%s]", Integer.valueOf(hashCode()), new c4());
    }

    public static void b(w1 w1Var) {
        ConcurrentHashMap concurrentHashMap;
        Iterator it;
        int i16;
        w1Var.getClass();
        if (d()) {
            ArrayList arrayList = new ArrayList();
            ConcurrentHashMap concurrentHashMap2 = w1Var.f265147e;
            Iterator it5 = concurrentHashMap2.entrySet().iterator();
            while (it5.hasNext()) {
                Map.Entry entry = (Map.Entry) it5.next();
                v1 v1Var = (v1) entry.getValue();
                long j16 = v1Var.f265117e;
                String str = v1Var.f265113a;
                String str2 = v1Var.f265114b;
                long j17 = v1Var.f265118f;
                String str3 = str;
                long j18 = v1Var.f265116d;
                if (j16 > 0) {
                    long j19 = j16 - j18;
                    ArrayList arrayList2 = new ArrayList();
                    it = it5;
                    arrayList2.add(g(5, j19));
                    int i17 = 24;
                    while (true) {
                        if (i17 < 0) {
                            i16 = 10;
                            break;
                        } else {
                            if (j19 >= f265143v[i17]) {
                                i16 = f265144w[i17];
                                break;
                            }
                            i17--;
                        }
                    }
                    concurrentHashMap = concurrentHashMap2;
                    arrayList2.add(g(i16, 1L));
                    arrayList2.add(g(0, 1L));
                    ql3.f.INSTANCE.b(arrayList2, false);
                    Object[] objArr = new Object[7];
                    objArr[0] = Long.valueOf(j17);
                    objArr[1] = str2;
                    boolean z16 = x8.f182599a;
                    if (str3 == null) {
                        str3 = "";
                    }
                    objArr[2] = str3;
                    String str4 = v1Var.field_mediaId;
                    if (str4 == null) {
                        str4 = "";
                    }
                    objArr[3] = str4;
                    objArr[4] = Long.valueOf(j19);
                    objArr[5] = Long.valueOf(j18);
                    objArr[6] = Long.valueOf(v1Var.f265117e);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "reportCDNCallbackTime(%s) taskName:%s cdnCallbackReportId:%s mediaId:%s duration:%s(%s-%s)", objArr);
                    if (i16 == 34) {
                        w1Var.h(str2);
                    }
                    arrayList.add((String) entry.getKey());
                } else {
                    concurrentHashMap = concurrentHashMap2;
                    it = it5;
                    if (System.currentTimeMillis() - j18 > 120000) {
                        Object[] objArr2 = new Object[4];
                        objArr2[0] = Long.valueOf(j17);
                        objArr2[1] = str2;
                        boolean z17 = x8.f182599a;
                        objArr2[2] = str3 == null ? "" : str3;
                        String str5 = v1Var.field_mediaId;
                        objArr2[3] = str5 == null ? "" : str5;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "reportCDNCallbackTime(%s) taskName:%s cdnCallbackReportId:%s id:%s", objArr2);
                        ql3.f.INSTANCE.idkeyStat(1452L, 34L, 1L, false);
                        w1Var.h("no_end_" + str2);
                        arrayList.add((String) entry.getKey());
                    }
                }
                it5 = it;
                concurrentHashMap2 = concurrentHashMap;
            }
            ConcurrentHashMap concurrentHashMap3 = concurrentHashMap2;
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                concurrentHashMap3.remove((String) it6.next());
            }
        }
    }

    public static boolean d() {
        return x8.D0(qy1.d.g().j("clicfg_cdn_callback_consume_time_statistics_switch", "1", false, true), "1");
    }

    public static IDKey g(int i16, long j16) {
        IDKey iDKey = new IDKey();
        iDKey.SetID(1452);
        iDKey.SetKey(i16);
        iDKey.SetValue(j16);
        return iDKey;
    }

    @Override // dm.e
    public void N(String mediaId, ByteArrayOutputStream buff) {
        dm.l lVar;
        dm.j jVar;
        if (x8.K0(mediaId)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnTransportService", "cdn callback getauthbuf mediaid is null", null);
            return;
        }
        v vVarCa = c3.Ca();
        if (vVarCa != null) {
            kotlin.jvm.internal.o.g(mediaId, "mediaId");
            kotlin.jvm.internal.o.g(buff, "buff");
            b bVar = (b) vVarCa.O3().get(mediaId);
            if (bVar != null && (lVar = bVar.f264860a) != null && (jVar = lVar.f214949f) != null) {
                jVar.N(mediaId, buff);
            }
            if (buff.size() > 0) {
                return;
            }
        }
        dm.l lVar2 = (dm.l) ((ConcurrentHashMap) this.f265158s).get(mediaId);
        if (lVar2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnTransportService", " getauthbuf task in jni get info failed mediaid:%s", mediaId);
            return;
        }
        dm.j jVar2 = lVar2.f214949f;
        if (jVar2 != null) {
            jVar2.N(mediaId, buff);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnTransportService", "getCdnAuthInfo fail, null taskcallback.", null);
        }
    }

    public void a() {
        String str;
        if (!rg0.j1.b().n()) {
            return;
        }
        CdnLogic.Config config = new CdnLogic.Config();
        try {
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("EnableSnsStreamDownload");
            String strD2 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("EnableSnsImageDownload");
            if (!x8.K0(strD)) {
                config.EnableSnsStreamDownload = Integer.valueOf(strD).intValue();
            }
            if (!x8.K0(strD2)) {
                config.EnableSnsImageDownload = Integer.valueOf(strD2).intValue();
            }
            config.EnableSafeCDN = 1;
            config.ApprovedVideoHosts = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_approved_videohosts, "weixinf.tc.qq.com,szwbwxsns.video.qq.com,szxzwxsns.video.qq.com,szzjwxsns.video.qq.com,shwbwxsns.video.qq.com,shxzwxsns.video.qq.com,shzjwxsns.video.qq.com,wxsnsdy.wxs.qq.com,vweixinthumb.tc.qq.com,wxsnsdythumb.wxs.qq.com,wxappthumb.tc.qq.com,wxapp.tc.qq.com,wxsnsdysvp.wxs.qq.com,finder.video.qq.com,findermp.video.qq.com,weixinf.tc.qq.com.cn,szwbwxsns.video.qq.com.cn,szxzwxsns.video.qq.com.cn,szzjwxsns.video.qq.com.cn,shwbwxsns.video.qq.com.cn,shxzwxsns.video.qq.com.cn,shzjwxsns.video.qq.com.cn,wxsnsdy.wxs.qq.com.cn,vweixinthumb.tc.qq.com.cn,wxsnsdythumb.wxs.qq.com.cn,wxappthumb.tc.qq.com.cn,wxapp.tc.qq.com.cn,wxsnsdysvp.wxs.qq.com.cn,finder.video.qq.com.cn,findermp.video.qq.com.cn,snsvideo.c2c.qq.com.cn,wxsnsdy.video.qq.com.cn,snsvideo.hk.wechat.com,snsvideo.c2c.wechat.com,findera4.video.qq.com", true);
            config.MiscellaneousExptValues = "clicfg_bigfile_hutong_download=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_bigfile_hutong_download, "0", true) + ";clicfg_finder_mars_base_reversal_2023q2=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_finder_mars_base_reversal_2023q2, "0", true) + ";clicfg_finder_cdn_redirect_slowspeed_threshold=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_finder_cdn_redirect_slowspeed_threshold, "300", true) + ";clicfg_enable_snsimage_route=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_enable_snsimage_route, "0", true) + ";clicfg_finder_cdn_reserve_safetime_ms=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_finder_cdn_reserve_safetime_ms, "2000", true) + ";clicfg_finder_cdn_cacheforpcdn_ms=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_finder_cdn_cacheforpcdn_ms, "6000", true) + ";clicfg_finder_cdn_redirect_connect_timeout_ms=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_finder_cdn_redirect_connect_timeout_ms, "2000", true) + ";clicfg_finder_cdn_ugc_blocksize_kbytes=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_finder_cdn_ugc_blocksize_kbytes, "256", true) + ";clicfg_finder_cdn_use_fastredirect=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_finder_cdn_use_fastredirect, "1", true) + ";clicfg_finder_cdn_use_fastpcdn=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_finder_cdn_use_fastpcdn, "1", true) + ";clicfg_finder_cdn_redirect_rwtimeoutms=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_finder_cdn_redirect_rwtimeoutms, "2000", true) + ";clicfg_finder_cdn_pcdn_rwtimeoutms=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_finder_cdn_pcdn_rwtimeoutms, "2000", true) + ";clicfg_finder_cdn_ugc_rwtimeoutms=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_finder_cdn_ugc_rwtimeoutms, "2000", true) + ";clicfg_finder_cdn_ugc_slowspeed_threshold=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_finder_cdn_ugc_slowspeed_threshold, "75", true) + ";clicfg_android_channelvideo_quic=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_android_channelvideo_quic, "324", true) + ";clicfg_android_snsimage_quic=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_android_snsimage_quic, "111", true) + ";clicfg_hutong_approved_hostlist=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_hutong_approved_hostlist, "wwfile.work.weixin.qq.com,", true) + ";clicfg_android_snsimage_maxretry=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_android_snsimage_maxretry, "9", true) + ";clicfg_android_snsimage_maxtimeout_seconds=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_android_snsimage_maxtimeout_seconds, "20", true) + ";clicfg_enable_snsimage_tls_over_newdns=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_enable_snsimage_tls_over_newdns, "1", true) + ";clicfg_approved_friendsimage_hosts=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_approved_friendsimage_hosts, "", true) + ";clicfg_approved_headimage_hosts=cwx.qlogo.cn,wx.qlogo.cn,thirdwx.qlogo.cn,cwxlive.qlogo.cn,mmhead.c2c.wechat.com,mmhead.hk.wechat.com,;clicfg_cdn_open_quic_certverify=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_cdn_open_quic_certverify, "0", true) + ";clicfg_cdn_open_c2cvoice_quic=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_cdn_open_c2cvoice_quic, "0", true) + ";clicfg_cdn_friends_sni_hostname=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_cdn_friends_sni_hostname, "cmmsns.qpic.cn", true) + ";clicfg_cdn_c2c_sni_hostname=" + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_cdn_c2c_sni_hostname, "wxapp.tc.qq.com", true) + ";";
            str = "MicroMsg.CdnTransportService";
            try {
                com.tencent.mm.sdk.platformtools.m2.j(str, "[miscell.config] expt %s", config.MiscellaneousExptValues);
            } catch (NumberFormatException e16) {
                e = e16;
            }
            try {
                int i16 = this.f265146d;
                if (i16 != -1) {
                    com.tencent.mm.sdk.platformtools.m2.s(str, "cmd set snsimage flag: %d", Integer.valueOf(i16));
                    config.EnableSnsImageDownload = this.f265146d;
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "summersafecdn streamcdn config[SVR]:%s", config);
                CdnLogic.setConfig(config);
            } catch (NumberFormatException e17) {
                e = e17;
                com.tencent.mm.sdk.platformtools.m2.e(str, e.toString(), null);
            }
        } catch (NumberFormatException e18) {
            e = e18;
            str = "MicroMsg.CdnTransportService";
        }
    }

    public boolean c(dm.l lVar) {
        if (lVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnTransportService", "summersafecdn addSendTask task info is null", null);
            return false;
        }
        if (x8.K0(lVar.field_mediaId)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnTransportService", "summersafecdn addSendTask mediaId is null", null);
            return false;
        }
        if (lVar.field_fileId == null) {
            lVar.field_fileId = "";
        }
        if (lVar.field_aesKey == null) {
            lVar.field_aesKey = "";
        }
        lVar.f214948e = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "addSendTask id:%s appType:%s fileType:%s", lVar.field_mediaId, Integer.valueOf(lVar.field_appType), Integer.valueOf(lVar.field_appType));
        ((rd5.t0) rd5.t0.f344539d).h(new r1(this, lVar), "MicroMsg.Cdn.ThreadName");
        return true;
    }

    public boolean e(String str) {
        dm.l lVar = (dm.l) ((ConcurrentHashMap) this.f265158s).remove(str);
        if (lVar != null) {
            c3.Ka().getClass();
            CdnLogic.cancelTask(str);
            ql3.f fVar = ql3.f.INSTANCE;
            Integer numValueOf = Integer.valueOf(lVar.field_fileType);
            boolean z16 = x8.f182599a;
            fVar.c(10769, -10003, numValueOf, Long.valueOf(System.currentTimeMillis() - lVar.field_startTime));
        }
        ((HashMap) this.f265157r).remove(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "summersafecdn cdntra cancelSendTask mediaid:%s mapremove:%s engine ret:%d", str, lVar, 0);
        return true;
    }

    public String f(dm.l lVar) {
        if (lVar == null || x8.K0(lVar.f214947d)) {
            return "MicroMsg.CdnTransportService";
        }
        ConcurrentHashMap concurrentHashMap = this.f265154o;
        if (concurrentHashMap.containsKey(lVar.f214947d)) {
            return (String) concurrentHashMap.get(lVar.f214947d);
        }
        StringBuilder sb6 = new StringBuilder("MicroMsg.CdnTransportService_");
        int size = concurrentHashMap.size() + 1;
        if (f265145x == -1) {
            f265145x = x8.O(qy1.d.g().j("clicfg_cdn_callback_tag_max_num", "1", false, true), 1);
        }
        sb6.append(size % f265145x);
        String string = sb6.toString();
        concurrentHashMap.put(lVar.f214947d, string);
        Object[] objArr = new Object[2];
        String str = lVar.f214947d;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        objArr[1] = string != null ? string : "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "taskName:%s tag:%s", objArr);
        return string;
    }

    public final void h(String str) {
        String strReplace;
        if (this.f265152m != null) {
            StringBuilder sb6 = new StringBuilder();
            for (StackTraceElement stackTraceElement : this.f265152m.getStackTrace()) {
                sb6.append(stackTraceElement.toString());
                sb6.append("\n");
            }
            strReplace = sb6.toString().replace(",", ";");
        } else {
            strReplace = "";
        }
        ErrorMsgInfoStruct errorMsgInfoStruct = new ErrorMsgInfoStruct();
        errorMsgInfoStruct.f53339e = 1041L;
        errorMsgInfoStruct.p(str);
        errorMsgInfoStruct.q(strReplace);
        errorMsgInfoStruct.o();
        errorMsgInfoStruct.k();
    }

    public void i(int i16) {
        this.f265146d = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:355:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0460  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(boolean r29) {
        /*
            Method dump skipped, instructions count: 1205
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hu0.w1.j(boolean):void");
    }

    public boolean k(int i16) {
        if (!rg0.j1.b().n()) {
            return true;
        }
        int iJ1 = x8.j1((Integer) rg0.j1.u().d().l(144385, null), 0);
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("CDNGrayscaleBitMask", 0);
        int iB2 = i16 & ((iJ1 & (~iB)) | (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("CDNGrayscaleBitVal", 0) & iB));
        boolean z16 = yy0.o1.f440449a;
        int i17 = yy0.o1.f440462l;
        if (i17 == 1) {
            return true;
        }
        return i17 != 2 && iB2 > 0;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var.getType() != 379) {
            return;
        }
        n1Var.getType();
        if (rg0.j1.b().m()) {
            ((rd5.t0) rd5.t0.f344539d).h(new p1(this), "MicroMsg.Cdn.ThreadName");
        }
    }

    @Override // dm.e
    public byte[] w(String str, byte[] bArr) {
        dm.l lVar;
        dm.j jVar;
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnTransportService", "cdn callback decodePrepareResponse mediaid is null", null);
            return null;
        }
        v vVarCa = c3.Ca();
        if (vVarCa != null) {
            b bVar = (b) vVarCa.O3().get(str);
            byte[] bArrW = (bVar == null || (lVar = bVar.f264860a) == null || (jVar = lVar.f214949f) == null) ? null : jVar.w(str, bArr);
            if (bArrW != null) {
                return bArrW;
            }
        }
        dm.l lVar2 = (dm.l) ((ConcurrentHashMap) this.f265158s).get(str);
        if (lVar2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnTransportService", " decodePrepareResponse task in jni get info failed mediaid:%s", str);
            return null;
        }
        dm.j jVar2 = lVar2.f214949f;
        if (jVar2 != null) {
            return jVar2.w(str, bArr);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnTransportService", "decodePrepareResponse fail, null taskcallback.", null);
        return null;
    }

    @Override // dm.e
    public int x(String str, dm.f fVar, dm.g gVar) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnTransportService", "cdn callback mediaid is null", null);
            return -1;
        }
        if (fVar == null && gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnTransportService", "cdn callback info all null", null);
            return -2;
        }
        System.currentTimeMillis();
        ((rd5.t0) rd5.t0.f344539d).h(new s1(this, str, fVar, gVar), f((dm.l) ((ConcurrentHashMap) this.f265158s).get(str)));
        return 0;
    }

    @Override // dm.e
    public int y(String str, dm.g gVar) {
        if (x8.K0(str)) {
            return 0;
        }
        ((rd5.t0) rd5.t0.f344539d).h(new t1(this, str, gVar), f((dm.l) ((ConcurrentHashMap) this.f265158s).get(str)));
        return 0;
    }
}
