package hu0;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mars.smc.IDKey;
import com.tencent.mars.stn.StnLogic;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.analyse.DownloadAnalyse$DownloadIndicator;
import com.tencent.mm.autogen.mmdata.rpt.CdnDetailErrorsStruct;
import com.tencent.mm.platformtools.Test$CDN;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.aq;
import wq4.oh5;
import wq4.zp;

/* loaded from: classes14.dex */
public class h1 implements CdnLogic.AppCallback, CdnLogic.UploadCallback, CdnLogic.SessionCallback, CdnLogic.DownloadCallback, CdnLogic.VideoStreamingCallback {

    /* renamed from: y */
    public static long f264936y;

    /* renamed from: z */
    public static long f264937z;

    /* renamed from: f */
    public dm.e f264940f;

    /* renamed from: m */
    public final String f264944m;

    /* renamed from: n */
    public final e4 f264945n;

    /* renamed from: p */
    public int f264947p;

    /* renamed from: q */
    public final r4 f264948q;

    /* renamed from: r */
    public final List f264949r;

    /* renamed from: s */
    public final k1 f264950s;

    /* renamed from: t */
    public final BroadcastReceiver f264951t;

    /* renamed from: u */
    public xv.v f264952u;

    /* renamed from: v */
    public xv.v f264953v;

    /* renamed from: w */
    public xv.v f264954w;

    /* renamed from: x */
    public dm.e f264955x;

    /* renamed from: d */
    public zp f264938d = null;

    /* renamed from: e */
    public dm.e f264939e = null;

    /* renamed from: g */
    public int f264941g = 0;

    /* renamed from: h */
    public int f264942h = 0;

    /* renamed from: i */
    public String f264943i = "";

    /* renamed from: o */
    public final Object f264946o = new Object();

    public h1(String str, dm.e eVar) {
        this.f264940f = null;
        this.f264944m = "";
        this.f264945n = null;
        this.f264947p = 1;
        r4 r4VarG = r4.G();
        this.f264948q = r4VarG;
        this.f264949r = Arrays.asList(29650, 29982);
        this.f264950s = new k1();
        f1 f1Var = new f1(this);
        this.f264951t = f1Var;
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            this.f264945n = new e4(rg0.j1.e().a(), (d4) new g1(this), true);
        }
        this.f264940f = eVar;
        this.f264944m = str;
        this.f264947p = r4VarG.n("MicroMsg.CdnTransportEngine", 1);
        CdnLogic.Initialize(str, this, "1", "BFEDFFB5EA28509F9C89ED83FA7FDDA8881435D444E984D53A98AD8E9410F1145EDD537890E10456190B22E6E5006455EFC6C12E41FDA985F38FBBC7213ECB810E3053D4B8D74FFBC70B4600ABD728202322AFCE1406046631261BD5EE3D44721082FEAB74340D73645DC0D02A293B962B9D47E4A64100BD7524DE00D9D3B5C1", "010001", "cdnwx2013usrname", !nt0.b2.X());
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(hashCode());
        objArr[1] = str;
        objArr[2] = new c4();
        dm.e eVar2 = this.f264940f;
        objArr[3] = Integer.valueOf(eVar2 != null ? eVar2.hashCode() : -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "summersafecdn CdnTransportEngine init[%s] infoPath[%s], stack[%s], cdnTransCallback[%s]", objArr);
        CdnLogic.setFlowReportParams("ANDROID.MM.CDN.CdnTransportEngine", 5242880L, 60);
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            try {
                com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(f1Var, intentFilter);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CdnTransportEngine", e16, "registerNetworkChangeReceiver: ", new Object[0]);
            }
        }
    }

    public static int keep_callFromJni(int i16, int i17, byte[] bArr) {
        if (i16 == 100) {
            if (x8.M0(bArr)) {
                bArr = new byte[0];
            }
            String str = new String(bArr);
            if (i17 == 4) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnEngine", str, null);
            } else if (i17 == 3) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnEngine", str, null);
            } else if (i17 == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnEngine", str, null);
            }
        }
        return 0;
    }

    public final CdnLogic.C2CDownloadRequest a(dm.l lVar) {
        CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
        c2CDownloadRequest.fileid = lVar.field_fileId;
        c2CDownloadRequest.url = lVar.f214975z;
        c2CDownloadRequest.bakup_url = lVar.I;
        c2CDownloadRequest.aeskey = lVar.field_aesKey;
        c2CDownloadRequest.initialIV = lVar.f214950g;
        c2CDownloadRequest.fileType = lVar.field_fileType;
        c2CDownloadRequest.fileKey = lVar.field_mediaId;
        c2CDownloadRequest.setSavePath(lVar.field_fullpath);
        c2CDownloadRequest.isStorageMode = lVar.field_needStorage;
        boolean z16 = false;
        c2CDownloadRequest.isSmallVideo = lVar.field_smallVideoFlag == 1;
        c2CDownloadRequest.isLargeSVideo = lVar.field_largesvideo > 0;
        c2CDownloadRequest.isAutoStart = lVar.field_autostart;
        c2CDownloadRequest.chatType = lVar.field_chattype;
        c2CDownloadRequest.isSilentTask = lVar.field_isSilentTask;
        c2CDownloadRequest.isColdSnsData = false;
        c2CDownloadRequest.isHotSnsVideo = lVar.f214960q;
        c2CDownloadRequest.signalQuality = lVar.field_signalQuality;
        c2CDownloadRequest.snsScene = lVar.field_snsScene;
        c2CDownloadRequest.snsVideoStragegy = lVar.f214964s;
        c2CDownloadRequest.requestVideoFormat = lVar.field_requestVideoFormat;
        c2CDownloadRequest.isHLSVideo = lVar.f214962r;
        c2CDownloadRequest.hlsVideoFlag = "";
        String str = lVar.field_svr_signature;
        c2CDownloadRequest.bigfileSignature = str;
        if (x8.K0(str)) {
            c2CDownloadRequest.bigfileSignature = "";
        }
        String str2 = lVar.field_fake_bigfile_signature;
        c2CDownloadRequest.fakeBigfileSignature = str2;
        if (x8.K0(str2)) {
            c2CDownloadRequest.fakeBigfileSignature = "";
        }
        String str3 = lVar.field_fake_bigfile_signature_aeskey;
        c2CDownloadRequest.fakeBigfileSignatureAeskey = str3;
        if (x8.K0(str3)) {
            c2CDownloadRequest.fakeBigfileSignatureAeskey = "";
        }
        String str4 = lVar.field_wxmsgparam;
        c2CDownloadRequest.msgExtra = str4;
        if (x8.K0(str4)) {
            c2CDownloadRequest.msgExtra = "";
        }
        c2CDownloadRequest.queueTimeoutSeconds = lVar.A;
        c2CDownloadRequest.transforTimeoutSeconds = lVar.B;
        c2CDownloadRequest.preloadRatio = lVar.field_preloadRatio;
        c2CDownloadRequest.certificateVerifyPolicy = 1;
        c2CDownloadRequest.supportFormats = lVar.field_supportFormats;
        if (lVar.field_fileType == 30002) {
            c2CDownloadRequest.expectFileMD5 = lVar.field_filemd5;
        }
        int i16 = lVar.f214951h;
        c2CDownloadRequest.bizid = i16;
        if (i16 == 0) {
            c2CDownloadRequest.bizid = 1;
            if (lVar.field_bzScene != 0) {
                c2CDownloadRequest.bizid = 3;
            }
        }
        int i17 = lVar.field_appType;
        c2CDownloadRequest.apptype = i17;
        if (i17 == -1 && c2CDownloadRequest.bizid == 1) {
            c2CDownloadRequest.apptype = 1;
        }
        if (lVar.field_bzScene == 0 && lVar.field_needStorage) {
            c2CDownloadRequest.bizid = 2;
            c2CDownloadRequest.apptype = 10;
        }
        int i18 = c2CDownloadRequest.bizid;
        if (i18 == 1) {
            c2CDownloadRequest.debugIP = Test$CDN.cdnC2CDownloadDebugIP;
        } else if (i18 == 2) {
            c2CDownloadRequest.debugIP = Test$CDN.cdnFavoriteDownloadDebugIP;
        } else if (i18 == 3) {
            int i19 = c2CDownloadRequest.apptype;
            if (i19 < 100 || i19 > 117 || c2CDownloadRequest.fileType != 20201) {
                c2CDownloadRequest.debugIP = Test$CDN.cdnSNSDownloadDebugIP;
            } else {
                c2CDownloadRequest.debugIP = Test$CDN.cdnFriendsImageDownloadDebugIP;
            }
        } else if (i18 == 8) {
            c2CDownloadRequest.debugIP = Test$CDN.cdnPreviewDebugIP;
        } else if (!c2CDownloadRequest.url.isEmpty()) {
            c2CDownloadRequest.debugIP = Test$CDN.cdnHttpDownloadDebugIP;
        }
        if (!c2CDownloadRequest.debugIP.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnTransportEngine", "mediaid %s debugip %s", c2CDownloadRequest.fileKey, c2CDownloadRequest.debugIP);
        }
        c2CDownloadRequest.concurrentCount = lVar.Z;
        c2CDownloadRequest.connectionCount = lVar.Y;
        c2CDownloadRequest.downloadBehavior = lVar.f214952i;
        c2CDownloadRequest.netflowTag = "";
        c2CDownloadRequest.statefileKeepHours = lVar.Q;
        c2CDownloadRequest.reportDetailPacketTransInfo = lVar.R;
        c2CDownloadRequest.customHeader = lVar.N;
        c2CDownloadRequest.finderMediaCdnInfo = lVar.S;
        c2CDownloadRequest.clientTag = "";
        c2CDownloadRequest.bizReqPayLoad = lVar.P;
        c2CDownloadRequest.taskGroupKey = lVar.T;
        c2CDownloadRequest.taskGroupCapacity = 8;
        c2CDownloadRequest.treatAsVideoFile = lVar.f214958p0;
        c2CDownloadRequest.preAllocStorage = lVar.f214973y;
        c2CDownloadRequest.resolveHostFlags = lVar.f214974y0;
        c2CDownloadRequest.resolveHostPriority = lVar.f214972x0;
        c2CDownloadRequest.allow_mobile_net_download = lVar.G;
        c2CDownloadRequest.wifiAutoStart = lVar.E;
        c2CDownloadRequest.maxHttpRedirectCount = lVar.D;
        c2CDownloadRequest.is_resume_task = lVar.H;
        c2CDownloadRequest.maxFileSize = lVar.U;
        Map map = lVar.f214946J;
        if (map != null) {
            for (Map.Entry entry : ((HashMap) map).entrySet()) {
                c2CDownloadRequest.serialized_verify_headers += ((String) entry.getKey());
                c2CDownloadRequest.serialized_verify_headers += ":";
                c2CDownloadRequest.serialized_verify_headers += ((String) entry.getValue());
                c2CDownloadRequest.serialized_verify_headers += ";";
            }
        }
        if (lVar.f214959p1 != 0 && lVar.f214953l1 > 0) {
            if (!nt0.b2.X() && (com.tencent.mm.sdk.platformtools.a3.q() || com.tencent.mm.sdk.platformtools.a3.s())) {
                z16 = !c();
            }
            if (z16) {
                c2CDownloadRequest.pcdnAppID = lVar.f214959p1;
                c2CDownloadRequest.maxPCDNConnections = lVar.f214953l1;
            }
        }
        return c2CDownloadRequest;
    }

    public final int b(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "ipFromString %s ->", str);
        int i16 = 0;
        if (!str.contains(".") && !str.contains(":")) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnTransportEngine", "invalid ip str.", null);
            return 0;
        }
        byte[] address = InetAddress.getByName(str).getAddress();
        int length = address.length;
        int i17 = 0;
        while (i16 < length) {
            try {
                i17 = (i17 << 8) | (address[i16] & 255);
                i16++;
            } catch (NullPointerException | UnknownHostException unused) {
                i16 = i17;
                i17 = i16;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "<- ipFromString %s --> %d", str, Integer.valueOf(i17));
                return i17;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "<- ipFromString %s --> %d", str, Integer.valueOf(i17));
        return i17;
    }

    public final boolean c() {
        if (w4.z(com.tencent.mm.sdk.platformtools.a3.f181960a) || !bv4.n0.h(c63.f.class) || !((d63.n) ((c63.f) bv4.n0.c(c63.f.class))).ya()) {
            return false;
        }
        int iFa = ((d63.n) ((c63.f) bv4.n0.c(c63.f.class))).fa();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "wkType=" + iFa, null);
        return iFa != 0;
    }

    @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
    public String[] combineResolveHost(String str, int i16, int i17, int[] iArr) {
        int iI0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "try combine resolve host %s, priority %d flags %d", str, Integer.valueOf(i16), Integer.valueOf(i17));
        ArrayList arrayList = new ArrayList();
        com.tencent.mm.network.l lVar = com.tencent.mm.network.n.f67971a;
        if (lVar == null || lVar.a() == null) {
            iI0 = 0;
        } else {
            try {
                iI0 = com.tencent.mm.network.n.f67971a.a().I0(str, i16, i17, arrayList);
            } catch (Exception e16) {
                boolean z16 = x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GprsSetting", "exception:%s", c4.c(e16));
            }
        }
        iArr[0] = iI0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "resolved dnstype %d iplist %s", Integer.valueOf(iArr[0]), Arrays.toString(strArr));
        return strArr;
    }

    public String d(String str) {
        return CdnLogic.calcFileMD5(w6.i(str, false));
    }

    @Override // com.tencent.mars.cdn.CdnLogic.SessionCallback
    public byte[] decodeSessionResponseBuf(String str, byte[] bArr) {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            return keep_cdnDecodePrepareResponse(str, bArr);
        }
        return null;
    }

    public void e() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "summersafecdn CdnTransportEngine release", null);
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            try {
                com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(this.f264951t);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CdnTransportEngine", e16, "unRegisterNetworkChangeReceiver: ", new Object[0]);
            }
        }
        CdnLogic.UnInitialize();
        this.f264952u = null;
        this.f264953v = null;
        this.f264940f = null;
        f264937z = 0L;
        f264936y = 0L;
        this.f264955x = null;
        this.f264954w = null;
    }

    public final dm.g f(String str, CdnLogic.C2CDownloadResult c2CDownloadResult, dm.g gVar) {
        if (gVar == null) {
            gVar = new dm.g();
        }
        c2CDownloadResult.fileKey = str;
        gVar.field_retCode = c2CDownloadResult.errorCode;
        gVar.field_argInfo = c2CDownloadResult.argInfo;
        gVar.field_fileLength = c2CDownloadResult.fileSize;
        gVar.field_fileId = c2CDownloadResult.fileid;
        gVar.field_transInfo = c2CDownloadResult.transforMsg;
        gVar.field_convert2baseline = false;
        gVar.field_recvedBytes = c2CDownloadResult.recvedBytes;
        gVar.field_videoFormat = c2CDownloadResult.videoFormat;
        gVar.field_videoFlag = c2CDownloadResult.videoFlag;
        gVar.field_videoCdnMsg = c2CDownloadResult.videoCdnMsg;
        gVar.field_enQueueTime = c2CDownloadResult.enQueueTime;
        gVar.field_startTime = c2CDownloadResult.startTime;
        gVar.field_endTime = c2CDownloadResult.endTime;
        gVar.field_firstRequestCost = c2CDownloadResult.firstRequestCost;
        gVar.field_firstRequestSize = c2CDownloadResult.firstRequestSize;
        gVar.field_firstRequestDownloadSize = c2CDownloadResult.firstRequestDownloadSize;
        gVar.field_firstRequestCompleted = c2CDownloadResult.firstRequestCompleted;
        gVar.field_averageSpeed = c2CDownloadResult.averageSpeed;
        gVar.field_averageConnectCost = c2CDownloadResult.averageConnectCost;
        gVar.field_firstConnectCost = c2CDownloadResult.firstConnectCost;
        gVar.field_netConnectTimes = c2CDownloadResult.netConnectTimes;
        gVar.field_moovRequestTimes = c2CDownloadResult.moovRequestTimes;
        gVar.field_moovCost = c2CDownloadResult.moovCost;
        gVar.field_moovSize = c2CDownloadResult.moovSize;
        gVar.field_moovCompleted = c2CDownloadResult.moovCompleted;
        gVar.field_moovFailReason = c2CDownloadResult.moovFailReason;
        gVar.field_previousCompletedSize = c2CDownloadResult.previousCompletedSize;
        gVar.field_averageRequestSize = c2CDownloadResult.averageRequestSize;
        gVar.field_averageRequestCost = c2CDownloadResult.averageRequestCost;
        gVar.field_requestTotalCount = c2CDownloadResult.requestTotalCount;
        gVar.field_requestCompletedCount = c2CDownloadResult.requestCompletedCount;
        gVar.field_requestTimeoutCount = c2CDownloadResult.requestTimeoutCount;
        gVar.f214925c = c2CDownloadResult.svrFallbackCount;
        gVar.field_httpStatusCode = c2CDownloadResult.httpStatusCode;
        gVar.field_httpResponseHeader = c2CDownloadResult.httpResponseHeader;
        gVar.field_delayTime = c2CDownloadResult.delayTime;
        gVar.field_dnsCostTime = c2CDownloadResult.dnsCostTime;
        gVar.field_connectCostTime = c2CDownloadResult.connectCostTime;
        gVar.field_waitResponseCostTime = c2CDownloadResult.waitResponseCostTime;
        gVar.field_receiveCostTime = c2CDownloadResult.receiveCostTime;
        String str2 = c2CDownloadResult.clientIP;
        gVar.field_clientIP = str2;
        gVar.field_serverIP = c2CDownloadResult.serverIP;
        gVar.field_clientHostIP = b(str2);
        gVar.field_serverHostIP = b(c2CDownloadResult.serverIP);
        gVar.field_xErrorNo = c2CDownloadResult.xErrorNo;
        gVar.field_cSeqCheck = c2CDownloadResult.cSeqCheck;
        gVar.field_usePrivateProtocol = c2CDownloadResult.usePrivateProtocol;
        gVar.field_isCrossNet = c2CDownloadResult.crossNet;
        gVar.field_clientIP = c2CDownloadResult.clientIP;
        gVar.field_detailErrorType = c2CDownloadResult.detailErrorType;
        gVar.field_detailErrorCode = c2CDownloadResult.detailErrorCode;
        String[] strArr = c2CDownloadResult.usedSvrIps;
        if (strArr != null && strArr.length > 0) {
            gVar.field_usedSvrIps = (String[]) strArr.clone();
            gVar.f214926d = c2CDownloadResult.usedSvrIps[r6.length - 1];
            gVar.f214927e = c2CDownloadResult.lastSvrPort;
            gVar.f214928f = c2CDownloadResult.lastNetType;
        }
        gVar.field_isResume = c2CDownloadResult.isResume;
        gVar.f214930h = c2CDownloadResult.picIndex;
        gVar.f214931i = c2CDownloadResult.batchImageNeedRetry;
        gVar.f214932j = c2CDownloadResult.transportProtocol;
        gVar.f214933k = c2CDownloadResult.transportProtocolError;
        gVar.f214934l = c2CDownloadResult.traceId;
        gVar.f214935m = c2CDownloadResult.profile;
        CdnLogic.SNSVideoProfile sNSVideoProfile = c2CDownloadResult.snsVideoProfile;
        gVar.f214936n = sNSVideoProfile;
        gVar.f214937o = c2CDownloadResult.snsVideoInfo;
        if (sNSVideoProfile != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "snsvideo mode %d usecold %b useprov %d exptid %d strategy %s", Integer.valueOf(sNSVideoProfile.mode), Boolean.valueOf(gVar.f214936n.useColdRule), Integer.valueOf(gVar.f214936n.usedProvince), Integer.valueOf(gVar.f214936n.experimentalGroupID), gVar.f214936n.strategy);
        }
        CdnLogic.VideoInfo videoInfo = gVar.f214937o;
        if (videoInfo != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "snsvideo flag %s flag %d rawflag %d", videoInfo.svrFlag, Integer.valueOf(videoInfo.videoFormat), Integer.valueOf(gVar.f214937o.oriVideoFormat));
        }
        gVar.f214938p = c2CDownloadResult;
        return gVar;
    }

    public void finalize() {
    }

    public boolean g(zp zpVar, zp zpVar2, zp zpVar3, byte[] bArr, byte[] bArr2, zp zpVar4, String str) {
        zp zpVar5 = this.f264938d;
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "summersafecdn cdntra setCDNDnsInfo old [%s]  new [%s], safecdn [%s], nettype [%s], stack[%s]", zpVar5, zpVar, zpVar4, str, new c4());
        if (zpVar == null && bArr == null) {
            return false;
        }
        this.f264938d = zpVar;
        try {
            CdnLogic.setLegacyCdnInfo(u(zpVar), u(zpVar2), u(zpVar3), u(zpVar4), bArr, bArr2, str);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnTransportEngine", "tocdninfo failed:" + e16.getLocalizedMessage(), null);
            return false;
        }
    }

    @Override // com.tencent.mars.cdn.CdnLogic.SessionCallback
    public byte[] getSessionRequestBuf(String str, byte[] bArr) {
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        keep_cdnGetSkeyBuf(str, byteArrayOutputStream);
        if (byteArrayOutputStream.size() > 0) {
            return byteArrayOutputStream.toByteArray();
        }
        return null;
    }

    public final void h(dm.g gVar) {
        int iIndexOf;
        if (gVar == null || x8.K0(gVar.field_transInfo) || (iIndexOf = gVar.field_transInfo.indexOf("@,")) <= 0) {
            return;
        }
        gVar.f214924b = gVar.field_transInfo.substring(iIndexOf + 2);
        gVar.field_transInfo = gVar.field_transInfo.substring(0, iIndexOf);
    }

    public int i(dm.l lVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "startDownload: biz:%d, mediaid:%s, savepath:%s", Integer.valueOf(lVar.f214951h), lVar.field_mediaId, lVar.field_fullpath);
        CdnLogic.C2CDownloadRequest c2CDownloadRequestA = a(lVar);
        int i16 = c2CDownloadRequestA.bizid;
        if (i16 != -3) {
            if (i16 != 1 && i16 != 2) {
                if (i16 != 3 && i16 != 4) {
                    if (i16 != 5) {
                        return CdnLogic.startURLDownload(c2CDownloadRequestA, this);
                    }
                }
            }
            return CdnLogic.startC2CDownload(c2CDownloadRequestA, this);
        }
        return CdnLogic.startSNSDownload(c2CDownloadRequestA, this, this, 0);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
    public boolean isUsingWangKaService(int i16) {
        boolean zC = c();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "using wangka %b", Boolean.valueOf(zC));
        return zC;
    }

    public int j(dm.n nVar) {
        CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
        c2CDownloadRequest.fileType = CdnLogic.kMediaTypeAppVideo;
        c2CDownloadRequest.fileKey = nVar.field_mediaId;
        c2CDownloadRequest.url = nVar.D1;
        c2CDownloadRequest.referer = nVar.E1;
        c2CDownloadRequest.setSavePath(nVar.field_fullpath);
        c2CDownloadRequest.isColdSnsData = nVar.I1;
        c2CDownloadRequest.isHotSnsVideo = nVar.f214960q;
        c2CDownloadRequest.isHLSVideo = nVar.f214962r;
        c2CDownloadRequest.hlsVideoFlag = "";
        c2CDownloadRequest.signalQuality = nVar.J1;
        c2CDownloadRequest.snsScene = nVar.K1;
        c2CDownloadRequest.preloadRatio = nVar.field_preloadRatio;
        c2CDownloadRequest.preloadMinSize = nVar.f214971x;
        c2CDownloadRequest.requestVideoFormat = nVar.field_requestVideoFormat;
        c2CDownloadRequest.connectionCount = nVar.Y;
        c2CDownloadRequest.snsCipherKey = nVar.P1;
        c2CDownloadRequest.bizid = 3;
        c2CDownloadRequest.apptype = 251;
        boolean z16 = false;
        c2CDownloadRequest.videoflagPolicy = 0;
        c2CDownloadRequest.concurrentCount = nVar.Z;
        c2CDownloadRequest.maxHttpRedirectCount = 15;
        c2CDownloadRequest.downloadBehavior = nVar.f214952i;
        String str = nVar.O1;
        if (str == null || (str.indexOf(120) < 0 && nVar.O1.indexOf(88) < 0)) {
            c2CDownloadRequest.requestVideoFlag = nVar.O1;
        } else {
            c2CDownloadRequest.requestVideoFlag = nVar.O1.substring(1);
        }
        c2CDownloadRequest.maxFileSize = nVar.U;
        c2CDownloadRequest.reportDetailPacketTransInfo = nVar.R;
        c2CDownloadRequest.statefileKeepHours = nVar.Q;
        c2CDownloadRequest.aeskey = nVar.field_aesKey;
        c2CDownloadRequest.initialIV = nVar.f214950g;
        c2CDownloadRequest.customHeader = nVar.N;
        c2CDownloadRequest.feedId = nVar.f214968u;
        c2CDownloadRequest.finderByPass = nVar.f214966t;
        c2CDownloadRequest.finderMediaCdnInfo = nVar.S;
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_disable_finder_pcdn, 0);
        if (iSa != 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnTransportEngine", "finder pcdn disabled by expt %d", Integer.valueOf(iSa));
        }
        if (iSa == 0) {
            if (!nt0.b2.X() && (com.tencent.mm.sdk.platformtools.a3.q() || com.tencent.mm.sdk.platformtools.a3.s())) {
                z16 = !c();
            }
            if (z16) {
                c2CDownloadRequest.pcdnAppID = 30001;
                c2CDownloadRequest.maxPCDNConnections = 4;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "enable pcdn appid %d", 30001);
            }
        }
        if (!Test$CDN.cdnSNSDownloadDebugIP.isEmpty()) {
            String str2 = Test$CDN.cdnSNSDownloadDebugIP;
            c2CDownloadRequest.debugIP = str2;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnTransportEngine", "mediaid %s debugip %s", c2CDownloadRequest.fileKey, str2);
        }
        return CdnLogic.startSNSDownload(c2CDownloadRequest, this, this, nVar.f214980y1);
    }

    public int k(dm.n nVar) {
        CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
        c2CDownloadRequest.fileKey = nVar.field_mediaId;
        c2CDownloadRequest.fileType = 90;
        c2CDownloadRequest.url = nVar.D1;
        c2CDownloadRequest.referer = nVar.E1;
        c2CDownloadRequest.setSavePath(nVar.field_fullpath);
        c2CDownloadRequest.preloadRatio = nVar.field_preloadRatio;
        c2CDownloadRequest.preloadMinSize = nVar.f214971x;
        c2CDownloadRequest.concurrentCount = nVar.Z;
        c2CDownloadRequest.maxHttpRedirectCount = 20;
        c2CDownloadRequest.downloadBehavior = nVar.f214952i;
        if (!Test$CDN.cdnHttpDownloadDebugIP.isEmpty()) {
            String str = Test$CDN.cdnHttpDownloadDebugIP;
            c2CDownloadRequest.debugIP = str;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnTransportEngine", "mediaid %s debugip %s", c2CDownloadRequest.fileKey, str);
        }
        return CdnLogic.startHttpVideoStreamingDownload(c2CDownloadRequest, this, this, nVar.f214980y1);
    }

    public void keep_OnRequestDoGetCdnDnsInfo(int i16) {
        if (rg0.j1.b().n()) {
            c3.Ia().Na(i16);
        }
    }

    public byte[] keep_cdnDecodePrepareResponse(String str, byte[] bArr) {
        dm.e eVar = this.f264940f;
        if (eVar != null) {
            return eVar.w(str, bArr);
        }
        return null;
    }

    public void keep_cdnGetSkeyBuf(String str, ByteArrayOutputStream byteArrayOutputStream) {
        dm.e eVar = this.f264940f;
        if (eVar != null) {
            eVar.N(str, byteArrayOutputStream);
        }
    }

    public void keep_cdnSendAndRecvData(String str, int i16, int i17) {
        e4 e4Var;
        if (i16 < 0 || i17 < 0) {
            return;
        }
        this.f264941g += i16;
        this.f264942h += i17;
        if (!x8.K0(str)) {
            this.f264943i = str;
        }
        if (this.f264941g + this.f264942h <= 51200 || (e4Var = this.f264945n) == null) {
            return;
        }
        e4Var.c(500L, 500L);
    }

    public void keep_onDataAvailable(String str, long j16, long j17) {
        xv.v vVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "keep_onDataAvailable %s, %d, %d", str, Long.valueOf(j16), Long.valueOf(j17));
        xv.v vVar2 = this.f264952u;
        if ((vVar2 != null ? vVar2.b(str, (int) j16, (int) j17) : 0) == 0 && (vVar = this.f264953v) != null) {
            vVar.b(str, (int) j16, (int) j17);
        }
        xv.v vVar3 = this.f264954w;
        if (vVar3 != null) {
            vVar3.b(str, (int) j16, (int) j17);
        }
    }

    public int keep_onDownloadError(String str, dm.g gVar) {
        dm.e eVar;
        xv.v vVar;
        if (!x8.K0(str)) {
            j1 j1Var = new j1(i1.f264965d, str);
            if (gVar != null) {
                j1Var.f264995c = gVar.field_retCode;
            }
            j1Var.f264998f = gVar;
            this.f264950s.notify(j1Var);
        }
        xv.v vVar2 = this.f264952u;
        int iX = vVar2 != null ? vVar2.x(str, null, gVar) : 0;
        if (iX == 0 && (vVar = this.f264953v) != null) {
            iX = vVar.x(str, null, gVar);
        }
        if (iX == 0 && (eVar = this.f264939e) != null) {
            iX = eVar.x(str, null, gVar);
        }
        if (iX == 0 && this.f264940f != null) {
            h(gVar);
            this.f264940f.x(str, null, gVar);
        }
        xv.v vVar3 = this.f264954w;
        if (vVar3 != null) {
            vVar3.x(str, null, gVar);
        }
        dm.e eVar2 = this.f264955x;
        if (eVar2 != null) {
            eVar2.x(str, null, gVar);
        }
        ((ca4.t) ((ab0.q) bv4.n0.c(ab0.q.class))).da(str, null, gVar);
        return 0;
    }

    public int keep_onDownloadProgress(String str, dm.f fVar) {
        dm.e eVar;
        dm.e eVar2;
        xv.v vVar;
        fVar.field_isUploadTask = false;
        if (!x8.K0(str)) {
            j1 j1Var = new j1(i1.f264967f, str);
            j1Var.f264997e = fVar;
            this.f264950s.notify(j1Var);
        }
        xv.v vVar2 = this.f264952u;
        int iX = vVar2 != null ? vVar2.x(str, fVar, null) : 0;
        if (iX == 0 && (vVar = this.f264953v) != null) {
            iX = vVar.x(str, fVar, null);
        }
        if (iX == 0 && (eVar2 = this.f264939e) != null) {
            iX = eVar2.x(str, fVar, null);
        }
        if (iX == 0 && (eVar = this.f264940f) != null) {
            eVar.x(str, fVar, null);
        }
        xv.v vVar3 = this.f264954w;
        if (vVar3 != null) {
            vVar3.x(str, fVar, null);
        }
        dm.e eVar3 = this.f264955x;
        if (eVar3 != null) {
            eVar3.x(str, fVar, null);
        }
        ((ca4.t) ((ab0.q) bv4.n0.c(ab0.q.class))).da(str, fVar, null);
        return 0;
    }

    public int keep_onDownloadSuccessed(String str, dm.g gVar) {
        dm.e eVar;
        xv.v vVar;
        if (!x8.K0(str)) {
            j1 j1Var = new j1(i1.f264966e, str);
            j1Var.f264998f = gVar;
            this.f264950s.notify(j1Var);
        }
        xv.v vVar2 = this.f264952u;
        int iX = vVar2 != null ? vVar2.x(str, null, gVar) : 0;
        if (iX == 0 && (vVar = this.f264953v) != null) {
            iX = vVar.x(str, null, gVar);
        }
        if (iX == 0 && (eVar = this.f264939e) != null) {
            iX = eVar.x(str, null, gVar);
        }
        if (iX == 0 && this.f264940f != null) {
            h(gVar);
            this.f264940f.x(str, null, gVar);
        }
        xv.v vVar3 = this.f264954w;
        if (vVar3 != null) {
            vVar3.x(str, null, gVar);
        }
        dm.e eVar2 = this.f264955x;
        if (eVar2 != null) {
            eVar2.x(str, null, gVar);
        }
        ((ca4.t) ((ab0.q) bv4.n0.c(ab0.q.class))).da(str, null, gVar);
        return 0;
    }

    public void keep_onDownloadToEnd(String str, long j16, long j17) {
        xv.v vVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "keep_onDownloadToEnd %s, %d, %d", str, Long.valueOf(j16), Long.valueOf(j17));
        xv.v vVar2 = this.f264952u;
        if ((vVar2 != null ? vVar2.b(str, (int) j16, (int) j17) : 0) == 0 && (vVar = this.f264953v) != null) {
            vVar.a(str, (int) j16, (int) j17);
        }
        xv.v vVar3 = this.f264954w;
        if (vVar3 != null) {
            vVar3.b(str, (int) j16, (int) j17);
        }
    }

    public void keep_onMoovReady(String str, long j16, long j17, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "keep_onMoovReady %s, %d, %d, %s, hash[%d]", str, Long.valueOf(j16), Long.valueOf(j17), str2, Integer.valueOf(hashCode()));
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnTransportEngine", "cdn call on moov ready but onlineVideoCallback is null.hash[%d]", Integer.valueOf(hashCode()));
        ql3.f.INSTANCE.s(com.tencent.mm.plugin.appbrand.jsapi.nfc.m.CTRL_INDEX, 29);
    }

    public int keep_onUploadError(String str, dm.g gVar) {
        if (!x8.K0(str)) {
            j1 j1Var = new j1(i1.f264968g, str);
            if (gVar != null) {
                j1Var.f264995c = gVar.field_retCode;
            }
            j1Var.f264998f = gVar;
            this.f264950s.notify(j1Var);
        }
        if (this.f264940f != null) {
            h(gVar);
            this.f264940f.x(str, null, gVar);
        }
        ((ca4.t) ((ab0.q) bv4.n0.c(ab0.q.class))).da(str, null, gVar);
        return 0;
    }

    public int keep_onUploadProgress(String str, dm.f fVar) {
        fVar.field_isUploadTask = true;
        if (!x8.K0(str)) {
            j1 j1Var = new j1(i1.f264970i, str);
            j1Var.f264997e = fVar;
            this.f264950s.notify(j1Var);
        }
        if (this.f264940f != null) {
            this.f264940f.x(str, fVar, null);
        }
        ((ca4.t) ((ab0.q) bv4.n0.c(ab0.q.class))).da(str, fVar, null);
        return 0;
    }

    public int keep_onUploadSuccessed(String str, dm.g gVar) {
        if (!x8.K0(str)) {
            j1 j1Var = new j1(i1.f264969h, str);
            j1Var.f264998f = gVar;
            this.f264950s.notify(j1Var);
        }
        if (this.f264940f != null) {
            h(gVar);
            this.f264940f.x(str, null, gVar);
        }
        ((ca4.t) ((ab0.q) bv4.n0.c(ab0.q.class))).da(str, null, gVar);
        return 0;
    }

    public int l(dm.n nVar) {
        CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
        if (nVar.field_fileType <= 0) {
            nVar.field_fileType = 20202;
        }
        c2CDownloadRequest.fileType = nVar.field_fileType;
        c2CDownloadRequest.fileKey = nVar.field_mediaId;
        c2CDownloadRequest.url = nVar.D1;
        c2CDownloadRequest.referer = nVar.E1;
        c2CDownloadRequest.setSavePath(nVar.field_fullpath);
        c2CDownloadRequest.isColdSnsData = nVar.I1;
        c2CDownloadRequest.isHotSnsVideo = nVar.f214960q;
        c2CDownloadRequest.isHLSVideo = nVar.f214962r;
        c2CDownloadRequest.hlsVideoFlag = "";
        c2CDownloadRequest.signalQuality = nVar.J1;
        c2CDownloadRequest.snsScene = nVar.K1;
        c2CDownloadRequest.preloadRatio = nVar.field_preloadRatio;
        c2CDownloadRequest.preloadMinSize = nVar.f214971x;
        c2CDownloadRequest.requestVideoFormat = nVar.field_requestVideoFormat;
        c2CDownloadRequest.connectionCount = nVar.Y;
        c2CDownloadRequest.concurrentCount = nVar.Z;
        c2CDownloadRequest.snsCipherKey = nVar.P1;
        c2CDownloadRequest.snsVideoStragegy = nVar.f214964s;
        c2CDownloadRequest.videoflagPolicy = 0;
        c2CDownloadRequest.maxFileSize = nVar.U;
        c2CDownloadRequest.downloadBehavior = nVar.f214952i;
        c2CDownloadRequest.bizReqPayLoad = nVar.P;
        String str = nVar.O1;
        if (str == null || (str.indexOf(120) < 0 && nVar.O1.indexOf(88) < 0)) {
            c2CDownloadRequest.requestVideoFlag = nVar.O1;
        } else {
            c2CDownloadRequest.requestVideoFlag = nVar.O1.substring(1);
        }
        synchronized (tj.c.f364938a) {
        }
        if (!Test$CDN.cdnSNSDownloadDebugIP.isEmpty()) {
            String str2 = Test$CDN.cdnSNSDownloadDebugIP;
            c2CDownloadRequest.debugIP = str2;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnTransportEngine", "mediaid %s debugip %s", c2CDownloadRequest.fileKey, str2);
        }
        return CdnLogic.startSNSDownload(c2CDownloadRequest, this, this, nVar.f214980y1);
    }

    public int m(dm.h hVar) {
        hVar.field_fileType = hVar.H1;
        synchronized (tj.c.f364938a) {
        }
        CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
        c2CDownloadRequest.fileKey = hVar.field_mediaId;
        c2CDownloadRequest.url = hVar.f214940u1;
        c2CDownloadRequest.referer = hVar.f214942w1;
        c2CDownloadRequest.isColdSnsData = hVar.C1;
        c2CDownloadRequest.signalQuality = hVar.D1;
        c2CDownloadRequest.snsScene = hVar.E1;
        c2CDownloadRequest.concurrentCount = 6;
        c2CDownloadRequest.bizid = hVar.f214951h;
        c2CDownloadRequest.apptype = hVar.G1;
        c2CDownloadRequest.fileType = hVar.H1;
        c2CDownloadRequest.downloadBehavior = hVar.f214952i;
        c2CDownloadRequest.msgType = 2;
        c2CDownloadRequest.feedId = hVar.I1;
        c2CDownloadRequest.feedPicCount = hVar.J1;
        c2CDownloadRequest.batchSnsReqImageDatas = hVar.L1;
        if (!Test$CDN.cdnFriendsImageDownloadDebugIP.isEmpty()) {
            String str = Test$CDN.cdnFriendsImageDownloadDebugIP;
            c2CDownloadRequest.debugIP = str;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnTransportEngine", "mediaid %s debugip %s", c2CDownloadRequest.fileKey, str);
        }
        return CdnLogic.startSNSDownload(c2CDownloadRequest, this, this, 0);
    }

    public int n(dm.i iVar) {
        if (x8.K0(iVar.field_mediaId) || x8.K0(iVar.f214940u1) || x8.K0(iVar.f214943x1)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnTransportEngine", "invalid param.", null);
            return -1;
        }
        synchronized (tj.c.f364938a) {
        }
        CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
        c2CDownloadRequest.fileKey = iVar.field_mediaId;
        c2CDownloadRequest.url = iVar.f214940u1;
        c2CDownloadRequest.referer = iVar.f214942w1;
        c2CDownloadRequest.setSavePath(iVar.f214943x1);
        c2CDownloadRequest.isColdSnsData = iVar.C1;
        c2CDownloadRequest.signalQuality = iVar.D1;
        c2CDownloadRequest.snsScene = iVar.E1;
        c2CDownloadRequest.snsCipherKey = iVar.F1;
        c2CDownloadRequest.concurrentCount = 6;
        c2CDownloadRequest.bizid = iVar.f214951h;
        c2CDownloadRequest.apptype = iVar.G1;
        c2CDownloadRequest.fileType = iVar.H1;
        c2CDownloadRequest.requestVideoFormat = iVar.field_requestVideoFormat;
        c2CDownloadRequest.downloadBehavior = iVar.f214952i;
        c2CDownloadRequest.customHeader = iVar.N;
        if (!Test$CDN.cdnFriendsImageDownloadDebugIP.isEmpty()) {
            String str = Test$CDN.cdnFriendsImageDownloadDebugIP;
            c2CDownloadRequest.debugIP = str;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnTransportEngine", "mediaid %s debugip %s", c2CDownloadRequest.fileKey, str);
        }
        return CdnLogic.startSNSDownload(c2CDownloadRequest, this, this, 0);
    }

    public int o(dm.n nVar) {
        CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
        c2CDownloadRequest.fileType = CdnLogic.kMediaTypeAppVideo;
        c2CDownloadRequest.fileKey = nVar.field_mediaId;
        c2CDownloadRequest.url = nVar.D1;
        c2CDownloadRequest.referer = nVar.E1;
        c2CDownloadRequest.setSavePath(nVar.field_fullpath);
        c2CDownloadRequest.isColdSnsData = nVar.I1;
        c2CDownloadRequest.isHotSnsVideo = nVar.f214960q;
        c2CDownloadRequest.isHLSVideo = nVar.f214962r;
        c2CDownloadRequest.hlsVideoFlag = "";
        c2CDownloadRequest.signalQuality = nVar.J1;
        c2CDownloadRequest.snsScene = nVar.K1;
        c2CDownloadRequest.preloadRatio = nVar.field_preloadRatio;
        c2CDownloadRequest.preloadMinSize = nVar.f214971x;
        c2CDownloadRequest.requestVideoFormat = nVar.field_requestVideoFormat;
        c2CDownloadRequest.connectionCount = nVar.Y;
        c2CDownloadRequest.apptype = 205;
        c2CDownloadRequest.downloadBehavior = nVar.f214952i;
        c2CDownloadRequest.maxFileSize = nVar.U;
        if (!Test$CDN.cdnSNSDownloadDebugIP.isEmpty()) {
            String str = Test$CDN.cdnSNSDownloadDebugIP;
            c2CDownloadRequest.debugIP = str;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnTransportEngine", "mediaid %s debugip %s", c2CDownloadRequest.fileKey, str);
        }
        return CdnLogic.startSNSDownload(c2CDownloadRequest, this, this, nVar.f214980y1);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.UploadCallback
    public void onApplyFileIDReceived(String str, CdnLogic.ApplyFileidResult applyFileidResult) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "onApplyFileIDReceived filekey:" + str + " fileid:" + applyFileidResult.fileId, null);
        if (x8.K0(str)) {
            return;
        }
        j1 j1Var = new j1(i1.f264981w, str);
        j1Var.f264999g = applyFileidResult;
        this.f264950s.notify(j1Var);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
    public void onBadNetworkProbed() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnTransportEngine", "bad network probed by CDN, try analyze STN network.", null);
        StnLogic.startNetworkAnalysis();
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onC2CDownloadCompleted(String str, CdnLogic.C2CDownloadResult c2CDownloadResult) {
        CdnLogic.CronetTaskResult cronetTaskResult;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "onC2CDownloadCompleted filekey %s error %d", str, Integer.valueOf(c2CDownloadResult.errorCode));
        dm.g gVarF = f(str, c2CDownloadResult, new dm.b());
        tj.c.f364938a.a(str, c2CDownloadResult, 1);
        if (c2CDownloadResult.fromCronet && (cronetTaskResult = c2CDownloadResult.cronetTaskResult) != null) {
            Object[] objArr = new Object[3];
            objArr[0] = cronetTaskResult.useHttp2 ? "true" : "false";
            objArr[1] = cronetTaskResult.useQuic ? "true" : "false";
            objArr[2] = Integer.valueOf(cronetTaskResult.statusCode);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "cronet this task is from cronet ,use http2 %s, use quic %s, status code %d ", objArr);
            CdnLogic.WebPageProfile webPageProfile = c2CDownloadResult.cronetTaskResult.performance;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "cronet webperformance ip:%s, protocol:%s", webPageProfile.peerIP, webPageProfile.protocol);
            CdnLogic.CronetTaskResult cronetTaskResult2 = new CdnLogic.CronetTaskResult();
            CdnLogic.CronetTaskResult cronetTaskResult3 = c2CDownloadResult.cronetTaskResult;
            cronetTaskResult2.useQuic = cronetTaskResult3.useQuic;
            cronetTaskResult2.useHttp2 = cronetTaskResult3.useHttp2;
            cronetTaskResult2.statusCode = cronetTaskResult3.statusCode;
            cronetTaskResult2.statusText = cronetTaskResult3.statusText;
            cronetTaskResult2.performance = cronetTaskResult3.performance;
            gVarF.field_httpStatusCode = cronetTaskResult3.statusCode;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - c2CDownloadResult.taskStartTime;
        if (30001 == c2CDownloadResult.fileType) {
            if (c2CDownloadResult.fromCronet) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "cronet task use cronet download time " + jCurrentTimeMillis, null);
                ql3.f fVar = ql3.f.INSTANCE;
                fVar.t(1173L, 97L, 1L);
                fVar.t(1173L, 99L, jCurrentTimeMillis);
                CdnLogic.CronetTaskResult cronetTaskResult4 = c2CDownloadResult.cronetTaskResult;
                if (cronetTaskResult4 != null) {
                    if (cronetTaskResult4.useQuic) {
                        fVar.t(1173L, 94L, 1L);
                        fVar.t(1173L, 95L, jCurrentTimeMillis);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "cronet task use cronet quic download time " + jCurrentTimeMillis, null);
                    } else if (cronetTaskResult4.useHttp2) {
                        fVar.t(1173L, 91L, 1L);
                        fVar.t(1173L, 92L, jCurrentTimeMillis);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "cronet task use cronet http2 download time " + jCurrentTimeMillis, null);
                    } else {
                        fVar.t(1173L, 88L, 1L);
                        fVar.t(1173L, 89L, jCurrentTimeMillis);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "cronet task use cronet http1.x download time " + jCurrentTimeMillis, null);
                    }
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "cronet task use normal download time " + jCurrentTimeMillis, null);
                ql3.f fVar2 = ql3.f.INSTANCE;
                fVar2.t(1173L, 100L, 1L);
                fVar2.t(1173L, 98L, jCurrentTimeMillis);
            }
        }
        if (gVarF.field_retCode == 0) {
            keep_onDownloadSuccessed(str, gVarF);
            return;
        }
        CdnDetailErrorsStruct cdnDetailErrorsStruct = new CdnDetailErrorsStruct();
        cdnDetailErrorsStruct.f52873h = cdnDetailErrorsStruct.b("filekey", str, true);
        cdnDetailErrorsStruct.f52869d = 1;
        cdnDetailErrorsStruct.f52870e = c2CDownloadResult.detailErrorType;
        cdnDetailErrorsStruct.f52871f = c2CDownloadResult.detailErrorCode;
        cdnDetailErrorsStruct.f52872g = c2CDownloadResult.errorCode;
        cdnDetailErrorsStruct.f52874i = c2CDownloadResult.fileType;
        cdnDetailErrorsStruct.f52875j = c2CDownloadResult.tryWritenBytes;
        cdnDetailErrorsStruct.f52876k = c2CDownloadResult.availableBytes;
        cdnDetailErrorsStruct.f52877l = cdnDetailErrorsStruct.b("SystemErrorDescribe", c2CDownloadResult.systemErrorDescribe, true);
        cdnDetailErrorsStruct.f52878m = c2CDownloadResult.currentFileSize;
        cdnDetailErrorsStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "reportstr %s", cdnDetailErrorsStruct.n());
        keep_onDownloadError(str, gVarF);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.UploadCallback
    public void onC2CUploadCompleted(String str, CdnLogic.C2CUploadResult c2CUploadResult) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "onC2CUploadCompleted filekey %s error %d", str, Integer.valueOf(c2CUploadResult.errorCode));
        dm.g gVar = new dm.g();
        gVar.field_retCode = c2CUploadResult.errorCode;
        gVar.field_toUser = c2CUploadResult.touser;
        gVar.field_UploadHitCacheType = c2CUploadResult.hitCache;
        gVar.field_fileId = c2CUploadResult.fileid;
        gVar.field_aesKey = c2CUploadResult.aeskey;
        gVar.field_filemd5 = c2CUploadResult.filemd5;
        gVar.field_thumbfilemd5 = c2CUploadResult.thumbfilemd5;
        gVar.field_mp4identifymd5 = c2CUploadResult.mp4identifymd5;
        gVar.field_transInfo = c2CUploadResult.transforMsg;
        gVar.field_fileLength = c2CUploadResult.fileSize;
        gVar.field_midimgLength = c2CUploadResult.midfileSize;
        gVar.field_thumbimgLength = c2CUploadResult.thumbfileSize;
        gVar.field_needSendMsgField = !c2CUploadResult.sendmsgFromCDN;
        gVar.field_exist_whencheck = c2CUploadResult.existOnSvr;
        byte[] bArr = c2CUploadResult.skeyrespbuf;
        if (bArr != null) {
            gVar.field_sKeyrespbuf = (byte[]) bArr.clone();
        }
        gVar.field_videoFileId = c2CUploadResult.videofileid;
        gVar.field_filecrc = c2CUploadResult.fileCrc32;
        gVar.field_upload_by_safecdn = c2CUploadResult.uploadBySafecdn;
        gVar.field_isVideoReduced = c2CUploadResult.isVideoReduced;
        String[] strArr = c2CUploadResult.usedSvrIps;
        if (strArr != null) {
            gVar.field_usedSvrIps = (String[]) strArr.clone();
        }
        gVar.field_fileUrl = c2CUploadResult.fileUrl;
        gVar.field_thumbUrl = c2CUploadResult.thumbfileUrl;
        gVar.f214929g = c2CUploadResult.emojiMD5;
        gVar.field_isResume = c2CUploadResult.isResume;
        gVar.field_delayTime = c2CUploadResult.delayTime;
        gVar.field_connectCostTime = c2CUploadResult.connectCostTime;
        gVar.field_waitResponseCostTime = c2CUploadResult.waitResponseCostTime;
        gVar.field_receiveCostTime = c2CUploadResult.receiveCostTime;
        String str2 = c2CUploadResult.clientIP;
        gVar.field_clientIP = str2;
        gVar.field_serverIP = c2CUploadResult.serverIP;
        gVar.field_clientHostIP = b(str2);
        gVar.field_serverHostIP = b(c2CUploadResult.serverIP);
        gVar.f214932j = c2CUploadResult.transportProtocol;
        gVar.f214933k = c2CUploadResult.transportProtocolError;
        gVar.field_detailErrorType = c2CUploadResult.detailErrorType;
        gVar.field_detailErrorCode = c2CUploadResult.detailErrorCode;
        gVar.f214939q = c2CUploadResult;
        if (gVar.field_retCode == 0) {
            keep_onUploadSuccessed(str, gVar);
            return;
        }
        CdnDetailErrorsStruct cdnDetailErrorsStruct = new CdnDetailErrorsStruct();
        cdnDetailErrorsStruct.f52873h = cdnDetailErrorsStruct.b("filekey", str, true);
        cdnDetailErrorsStruct.f52869d = 0;
        cdnDetailErrorsStruct.f52870e = c2CUploadResult.detailErrorType;
        cdnDetailErrorsStruct.f52871f = c2CUploadResult.detailErrorCode;
        cdnDetailErrorsStruct.f52872g = c2CUploadResult.errorCode;
        cdnDetailErrorsStruct.f52874i = c2CUploadResult.filetype;
        cdnDetailErrorsStruct.f52875j = 0L;
        cdnDetailErrorsStruct.f52876k = 0L;
        cdnDetailErrorsStruct.f52877l = cdnDetailErrorsStruct.b("SystemErrorDescribe", c2CUploadResult.systemErrorDescribe, true);
        cdnDetailErrorsStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "reportstr %s", cdnDetailErrorsStruct.n());
        keep_onUploadError(str, gVar);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.VideoStreamingCallback
    public void onDataAvailable(String str, long j16, long j17) {
        keep_onDataAvailable(str, j16, j17);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onDownloadNotifyPeerUploadFinish(String str, boolean z16, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "onDownloadNotifyPeerUploadFinish filekey:" + str + " fileid:" + z16, null);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onDownloadProgressChanged(String str, long j16, long j17, boolean z16) {
        dm.f fVar = new dm.f();
        fVar.field_finishedLength = j16;
        fVar.field_toltalLength = j17;
        fVar.field_status = 0;
        fVar.field_mtlnotify = z16;
        keep_onDownloadProgress(str, fVar);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.VideoStreamingCallback
    public void onDownloadToEnd(String str, long j16, long j17) {
        keep_onDownloadToEnd(str, j16, j17);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.VideoStreamingCallback
    public void onM3U8Ready(String str, String str2) {
        xv.v vVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "onM3U8Ready %s, %d, hash[%d]", str, Integer.valueOf(str2.length()), Integer.valueOf(hashCode()));
        xv.v vVar2 = this.f264952u;
        int iOnM3U8Ready = vVar2 != null ? vVar2.onM3U8Ready(str, str2) : 0;
        if (iOnM3U8Ready == 0 && (vVar = this.f264953v) != null) {
            iOnM3U8Ready = vVar.onM3U8Ready(str, str2);
        }
        xv.v vVar3 = this.f264954w;
        if (vVar3 != null) {
            iOnM3U8Ready = vVar3.onM3U8Ready(str, str2);
        }
        if (iOnM3U8Ready == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnTransportEngine", "cdn call on m3u8 ready but onlineVideoCallback is null.hash[%d]", Integer.valueOf(hashCode()));
            ql3.f.INSTANCE.s(com.tencent.mm.plugin.appbrand.jsapi.nfc.m.CTRL_INDEX, 29);
        }
    }

    @Override // com.tencent.mars.cdn.CdnLogic.VideoStreamingCallback
    public void onMoovReady(String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        keep_onMoovReady(str, j16, j17, videoInfo);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.VideoStreamingCallback
    public void onMoovReadyWithFlag(String str, long j16, long j17, String str2) {
    }

    @Override // com.tencent.mars.cdn.CdnLogic.VideoStreamingCallback
    public void onObtainMoovFailed(String str, int i16) {
    }

    @Override // com.tencent.mars.cdn.CdnLogic.VideoStreamingCallback
    public void onPreloadCompletedWithResult(String str, long j16, long j17, CdnLogic.C2CDownloadResult c2CDownloadResult) {
        dm.e eVar;
        tj.c.f364938a.a(str, c2CDownloadResult, 3);
        long j18 = c2CDownloadResult.recvedBytes;
        c2CDownloadResult.recvedBytes = (int) j16;
        dm.g gVarF = f(str, c2CDownloadResult, new dm.c());
        gVarF.field_recvedTotalBytes = j18;
        dm.e eVar2 = this.f264939e;
        if ((eVar2 != null ? eVar2.y(str, gVarF) : 0) == 0 && (eVar = this.f264940f) != null) {
            eVar.y(str, gVarF);
        }
        dm.e eVar3 = this.f264955x;
        if (eVar3 != null) {
            eVar3.y(str, gVarF);
        }
    }

    @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
    public void onTaskTearDown(String str, CdnLogic.DownloadTaskProfile downloadTaskProfile, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "onTaskTearDown %s json %s", str, str2);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.UploadCallback
    public void onUploadProgressChanged(String str, long j16, long j17) {
        dm.f fVar = new dm.f();
        fVar.field_finishedLength = j16;
        fVar.field_toltalLength = j17;
        fVar.field_status = 0;
        fVar.field_mtlnotify = false;
        keep_onUploadProgress(str, fVar);
    }

    public int p(dm.l lVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "startURLDownload info mediaid:%s, savepath:%s", lVar.field_mediaId, lVar.field_fullpath);
        CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
        c2CDownloadRequest.fileKey = lVar.field_mediaId;
        c2CDownloadRequest.url = lVar.f214975z;
        c2CDownloadRequest.setSavePath(lVar.field_fullpath);
        c2CDownloadRequest.aeskey = lVar.field_aesKey;
        c2CDownloadRequest.customHeader = "authkey:" + lVar.field_authKey + APLogFileUtil.SEPARATOR_LINE;
        c2CDownloadRequest.taskGroupKey = lVar.T;
        c2CDownloadRequest.fileType = lVar.field_fileType;
        c2CDownloadRequest.maxFileSize = lVar.U;
        if (!Test$CDN.cdnHttpDownloadDebugIP.isEmpty()) {
            String str = Test$CDN.cdnHttpDownloadDebugIP;
            c2CDownloadRequest.debugIP = str;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnTransportEngine", "mediaid %s debugip %s", c2CDownloadRequest.fileKey, str);
        }
        return CdnLogic.startSNSDownload(c2CDownloadRequest, this, this, 0);
    }

    public int q(String str, String str2, String str3, int i16, String str4, String str5, long j16, String str6) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "startURLDownload: mediaid:%s, savepath:%s", str, str3);
        CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
        c2CDownloadRequest.fileKey = str;
        c2CDownloadRequest.url = str2;
        c2CDownloadRequest.setSavePath(str3);
        c2CDownloadRequest.aeskey = str4;
        c2CDownloadRequest.customHeader = "authkey:" + str5 + APLogFileUtil.SEPARATOR_LINE;
        c2CDownloadRequest.taskGroupKey = str6;
        c2CDownloadRequest.fileType = i16;
        if (!Test$CDN.cdnHttpDownloadDebugIP.isEmpty()) {
            String str7 = Test$CDN.cdnHttpDownloadDebugIP;
            c2CDownloadRequest.debugIP = str7;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnTransportEngine", "mediaid %s debugip %s", c2CDownloadRequest.fileKey, str7);
        }
        return CdnLogic.startSNSDownload(c2CDownloadRequest, this, this, 0);
    }

    public int r(dm.l lVar) {
        CdnLogic.C2CUploadRequest c2CUploadRequest = new CdnLogic.C2CUploadRequest();
        c2CUploadRequest.fileKey = lVar.field_mediaId;
        c2CUploadRequest.setFilePath(lVar.field_fullpath);
        c2CUploadRequest.setMidimgPath(lVar.field_midimgpath);
        c2CUploadRequest.setThumbfilePath(lVar.field_thumbpath);
        c2CUploadRequest.fileFormat = lVar.field_fileFormat;
        c2CUploadRequest.midFormat = lVar.field_midFormat;
        c2CUploadRequest.fileType = lVar.field_fileType;
        c2CUploadRequest.fileBuffer = lVar.f214954m;
        c2CUploadRequest.thumbnailBuffer = lVar.f214956o;
        c2CUploadRequest.thumbFileType = lVar.f214955n;
        CdnLogic.FileInfo[] fileInfoArr = lVar.f214957p;
        c2CUploadRequest.files = fileInfoArr;
        if (fileInfoArr != null) {
            for (CdnLogic.FileInfo fileInfo : fileInfoArr) {
                fileInfo.path = w6.i(fileInfo.path, false);
            }
        }
        c2CUploadRequest.forwardAeskey = lVar.field_aesKey;
        c2CUploadRequest.forwardFileid = lVar.field_fileId;
        c2CUploadRequest.queueTimeoutSeconds = lVar.A;
        c2CUploadRequest.transforTimeoutSeconds = lVar.B;
        c2CUploadRequest.toUser = lVar.field_talker;
        c2CUploadRequest.netflowTag = "";
        c2CUploadRequest.sendmsgFromCDN = lVar.field_sendmsg_viacdn;
        c2CUploadRequest.chatType = lVar.field_chattype;
        int i16 = lVar.f214951h;
        c2CUploadRequest.bizid = i16;
        if (i16 == 0) {
            c2CUploadRequest.bizid = 1;
            if (lVar.field_bzScene != 0) {
                c2CUploadRequest.bizid = 3;
            }
        }
        int i17 = lVar.field_appType;
        c2CUploadRequest.apptype = i17;
        if (i17 == -1 && c2CUploadRequest.bizid == 1) {
            c2CUploadRequest.apptype = 1;
        }
        if (lVar.field_bzScene == 0 && lVar.field_needStorage) {
            c2CUploadRequest.bizid = 2;
            c2CUploadRequest.apptype = 10;
        }
        int i18 = c2CUploadRequest.bizid;
        if (i18 == 1) {
            c2CUploadRequest.debugIP = Test$CDN.cdnC2CUploadDebugIP;
        } else if (i18 == 2) {
            c2CUploadRequest.debugIP = Test$CDN.cdnFavoriteUploadDebugIP;
        } else if (i18 == 3) {
            int i19 = c2CUploadRequest.apptype;
            if (i19 < 100 || i19 > 117 || c2CUploadRequest.fileType != 20201) {
                c2CUploadRequest.debugIP = Test$CDN.cdnSNSUploadDebugIP;
            } else {
                c2CUploadRequest.debugIP = Test$CDN.cdnFriendsImageUploadDebugIP;
            }
        } else if (i18 == 5) {
            c2CUploadRequest.debugIP = Test$CDN.cdnDCUploadDebugIP;
        }
        if (!c2CUploadRequest.debugIP.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnTransportEngine", "mediaid %s debugip %s", c2CUploadRequest.fileKey, c2CUploadRequest.debugIP);
        }
        if (!Test$CDN.cdnSingleSignGroupKey.isEmpty()) {
            String str = Test$CDN.cdnSingleSignGroupKey;
            c2CUploadRequest.serverGroupKey = str;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnTransportEngine", "mediaid %s server group key %s", c2CUploadRequest.fileKey, str);
        }
        c2CUploadRequest.checkExistOnly = lVar.field_onlycheckexist;
        c2CUploadRequest.isSmallVideo = lVar.field_smallVideoFlag == 1;
        c2CUploadRequest.isLargeSVideo = lVar.field_largesvideo;
        c2CUploadRequest.videoSource = lVar.field_videosource;
        c2CUploadRequest.isSnsAdVideo = lVar.field_advideoflag == 1;
        c2CUploadRequest.isStorageMode = lVar.field_needStorage;
        c2CUploadRequest.enableHitCheck = lVar.field_enable_hitcheck;
        c2CUploadRequest.forceNoSafeCdn = lVar.field_force_aeskeycdn;
        c2CUploadRequest.trySafeCdn = lVar.field_trysafecdn;
        String str2 = lVar.field_svr_signature;
        c2CUploadRequest.bigfileSignature = str2;
        if (x8.K0(str2)) {
            c2CUploadRequest.bigfileSignature = "";
        }
        String str3 = lVar.field_fake_bigfile_signature;
        c2CUploadRequest.fakeBigfileSignature = str3;
        if (x8.K0(str3)) {
            c2CUploadRequest.fakeBigfileSignature = "";
        }
        String str4 = lVar.field_fake_bigfile_signature_aeskey;
        c2CUploadRequest.fakeBigfileSignatureAeskey = str4;
        if (x8.K0(str4)) {
            c2CUploadRequest.fakeBigfileSignatureAeskey = "";
        }
        c2CUploadRequest.emojiExtinfo = lVar.L;
        c2CUploadRequest.customHeader = lVar.N;
        c2CUploadRequest.concurrentCount = lVar.Z;
        c2CUploadRequest.clientTag = "";
        c2CUploadRequest.bizReqPayLoad = lVar.P;
        c2CUploadRequest.tryRealtimeTransportProtocol = lVar.f214965s1;
        c2CUploadRequest.bizSnsPreUpload = lVar.f214967t1;
        return c2CUploadRequest.sendmsgFromCDN ? CdnLogic.startSSUpload(c2CUploadRequest, this, this) : CdnLogic.startC2CUpload(c2CUploadRequest, this);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
    public void reportFlow(int i16, int i17, int i18, int i19) {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            int i26 = i17 + i19;
            int i27 = i16 + i18;
            f264936y += i27;
            f264937z += i26;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "ReportFlow, wifi:s:%d, r:%d, mobile:s:%d, r:%d tr:%d, ts:%d", Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(i19), Integer.valueOf(i18), Long.valueOf(f264936y), Long.valueOf(f264937z));
            keep_cdnSendAndRecvData("dummy clientmsgid", i26, i27);
        }
    }

    @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
    public void reportFlowWithTag(String str, int i16, long j16, long j17, long j18, long j19) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "reportFlowWithTag tag %s seconds %d mobile %d wifi %d", str, Integer.valueOf(i16), Long.valueOf(j18 + j19), Long.valueOf(j16 + j17));
        ((ca4.d0) ((ab0.r) bv4.n0.c(ab0.r.class))).getClass();
        ca4.c0.INSTANCE.b(str, j17, j16, j19, j18);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
    public void reportGroupIDKey(int[] iArr, int[] iArr2, int[] iArr3, int i16, boolean z16) {
        ArrayList arrayList = new ArrayList();
        for (int i17 = 0; i17 < i16; i17++) {
            arrayList.add(new IDKey(iArr[i17], iArr2[i17], iArr3[i17]));
        }
        ql3.f.INSTANCE.b(arrayList, z16);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
    public void reportIDKey(long j16, long j17, long j18, boolean z16) {
        ql3.f.INSTANCE.idkeyStat(j16, j17, j18, z16);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
    public void reportKV(long j16, String str, boolean z16, boolean z17, long j17) {
        ql3.f.INSTANCE.n((int) j16, (int) j17, str, z17, z16);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
    public void reportKVNoFreqLimit(long j16, String str) {
        int i16 = (int) j16;
        if (this.f264949r.contains(Integer.valueOf(i16))) {
            ql3.f.INSTANCE.p(i16, str, false, false, true);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnTransportEngine", "not allowed logid %d", Long.valueOf(j16));
        }
    }

    @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
    public void requestGetCDN(int i16) {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "requestgetcdn scene %d", Integer.valueOf(i16));
            keep_OnRequestDoGetCdnDnsInfo(i16);
        }
    }

    @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
    public void requestSnsGetCdnDistance(int i16, int i17, int i18) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "requestSnsGetCdnDistance version %d prov %d city %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        rg0.j1.d().g(new h2(i16, i17, i18));
    }

    @Override // com.tencent.mars.cdn.CdnLogic.AppCallback
    public String[] resolveHost(String str, boolean z16, int[] iArr) {
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "try resolve host %s, isdc %b", str, Boolean.valueOf(z16));
        ArrayList arrayList = new ArrayList();
        iArr[0] = com.tencent.mm.network.n.f(str, z16, arrayList);
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "resolved dnstype %d iplist %s", Integer.valueOf(iArr[0]), Arrays.toString(strArr));
        return strArr;
    }

    public int s(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "stopHttpsDownload: mediaid:" + str, null);
        CdnLogic.cancelTask(str);
        return 0;
    }

    public int t(String str, dm.g gVar) {
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "[stopVideoStreamingDownload] mediaId=%s %s", str, new c4());
        CdnLogic.C2CDownloadResult c2CDownloadResult = new CdnLogic.C2CDownloadResult();
        int iCancelDownloadTaskWithResult = CdnLogic.cancelDownloadTaskWithResult(str, c2CDownloadResult);
        tj.c.f364938a.a(str, c2CDownloadResult, 2);
        f(str, c2CDownloadResult, gVar);
        return iCancelDownloadTaskWithResult;
    }

    public final CdnLogic.CdnInfo u(zp zpVar) {
        int i16;
        NetworkInfo activeNetworkInfo;
        CdnLogic.CdnInfo cdnInfo = new CdnLogic.CdnInfo();
        if (zpVar == null) {
            return cdnInfo;
        }
        cdnInfo.ver = zpVar.f416281d;
        cdnInfo.uin = zpVar.f416282e;
        cdnInfo.frontid = zpVar.f416284g;
        cdnInfo.zoneid = zpVar.f416289o;
        try {
            activeNetworkInfo = ((ConnectivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (NullPointerException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnUtil", "exception:%s", c4.c(e16));
        }
        if (activeNetworkInfo != null) {
            i16 = 3;
            if (activeNetworkInfo.getType() != 1) {
                if (activeNetworkInfo.getSubtype() != 1 && activeNetworkInfo.getSubtype() != 2) {
                    i16 = activeNetworkInfo.getSubtype() >= 3 ? 2 : 1;
                }
            }
        }
        cdnInfo.nettype = i16;
        cdnInfo.authkey = yy0.j1.d(zpVar.f416288n);
        if (zpVar.f416285h >= 2) {
            LinkedList linkedList = zpVar.f416286i;
            cdnInfo.frontip1 = yy0.j1.g((oh5) linkedList.get(0));
            String strG = yy0.j1.g((oh5) linkedList.get(1));
            cdnInfo.frontip2 = strG;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "frontip %s, %s", cdnInfo.frontip1, strG);
        }
        if (zpVar.f416290p >= 2) {
            LinkedList linkedList2 = zpVar.f416291q;
            cdnInfo.zoneip1 = yy0.j1.g((oh5) linkedList2.get(0));
            cdnInfo.zoneip2 = yy0.j1.g((oh5) linkedList2.get(1));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "zoneip %s, %s", cdnInfo.frontip1, cdnInfo.frontip2);
        }
        if (zpVar.f416294t > 0) {
            LinkedList linkedList3 = zpVar.f416292r;
            int i17 = ((aq) linkedList3.get(0)).f394993d;
            cdnInfo.frontports = new int[i17];
            for (int i18 = 0; i18 < i17; i18++) {
                cdnInfo.frontports[i18] = ((Integer) ((aq) linkedList3.get(0)).f394994e.get(i18)).intValue();
            }
        }
        if (zpVar.f416295u > 0) {
            LinkedList linkedList4 = zpVar.f416293s;
            int i19 = ((aq) linkedList4.get(0)).f394993d;
            cdnInfo.zoneports = new int[i19];
            for (int i26 = 0; i26 < i19; i26++) {
                cdnInfo.zoneports[i26] = ((Integer) ((aq) linkedList4.get(0)).f394994e.get(i26)).intValue();
            }
        }
        return cdnInfo;
    }

    public void keep_onMoovReady(String mediaID, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        xv.v vVar;
        xv.v vVar2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "onMoovReady filekey:%s off:%d len:%d flag:%s videoFormat:%d oriVideoFormat:%d", mediaID, Long.valueOf(j16), Long.valueOf(j17), videoInfo.svrFlag, Integer.valueOf(videoInfo.videoFormat), Integer.valueOf(videoInfo.oriVideoFormat));
        tj.c cVar = tj.c.f364938a;
        kotlin.jvm.internal.o.g(mediaID, "mediaID");
        Object obj = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadAnalyse", "onMoovReady mediaID:" + mediaID + " offset:" + j16 + " length:" + j17, null);
        Iterator it = tj.c.f364940c.f50540d.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (kotlin.jvm.internal.o.b(((DownloadAnalyse$DownloadIndicator) next).f50542e, mediaID)) {
                obj = next;
                break;
            }
        }
        DownloadAnalyse$DownloadIndicator downloadAnalyse$DownloadIndicator = (DownloadAnalyse$DownloadIndicator) obj;
        if (downloadAnalyse$DownloadIndicator != null) {
            String str = "rsp-" + videoInfo.svrFlag;
            kotlin.jvm.internal.o.g(str, "<set-?>");
            downloadAnalyse$DownloadIndicator.f50545h = str;
        }
        xv.v vVar3 = this.f264952u;
        int iC = vVar3 != null ? vVar3.c(mediaID, (int) j16, (int) j17, videoInfo) : 0;
        if (iC == 0 && (vVar2 = this.f264953v) != null) {
            iC = vVar2.c(mediaID, (int) j16, (int) j17, videoInfo);
        }
        if (iC == 0 && (vVar = this.f264954w) != null) {
            iC = vVar.c(mediaID, (int) j16, (int) j17, videoInfo);
        }
        if (iC == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnTransportEngine", "cdn call on moov ready but onlineVideoCallback is null.hash[%d]", Integer.valueOf(hashCode()));
            ql3.f.INSTANCE.s(com.tencent.mm.plugin.appbrand.jsapi.nfc.m.CTRL_INDEX, 29);
        }
    }
}
