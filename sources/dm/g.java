package dm;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public class g {

    /* renamed from: r, reason: collision with root package name */
    public static final char[] f214922r = "0123456789ABCDEF".toCharArray();

    /* renamed from: a, reason: collision with root package name */
    public String f214923a;

    /* renamed from: d, reason: collision with root package name */
    public String f214926d;
    public String field_aesKey;
    public String field_arg;
    public String field_argInfo;
    public String field_fileId;
    public long field_fileLength;
    public int field_filecrc;
    public int field_midimgLength;
    public int field_retCode;
    public byte[] field_sKeyrespbuf;
    public int field_thumbimgLength;
    public String field_toUser;
    public String field_transInfo;
    public boolean field_upload_by_safecdn;
    public String[] field_usedSvrIps;
    public String field_videoFileId;

    /* renamed from: h, reason: collision with root package name */
    public int f214930h;

    /* renamed from: i, reason: collision with root package name */
    public CdnLogic.BatchSnsReqImageData[] f214931i;

    /* renamed from: b, reason: collision with root package name */
    public String f214924b = "";
    public String field_thumbUrl = "";
    public String field_fileUrl = "";
    public String field_filemd5 = "";
    public String field_thumbfilemd5 = "";
    public String field_mp4identifymd5 = "";
    public long field_recvedBytes = 0;
    public long field_recvedTotalBytes = 0;
    public int field_videoFormat = 0;
    public String field_videoFlag = "";
    public String field_videoCdnMsg = "";
    public long field_startTime = 0;
    public long field_endTime = 0;
    public long field_enQueueTime = 0;
    public int field_firstRequestCost = 0;
    public int field_firstRequestSize = 0;
    public int field_firstRequestDownloadSize = 0;
    public boolean field_firstRequestCompleted = false;
    public int field_averageSpeed = 0;
    public int field_averageConnectCost = 0;
    public int field_firstConnectCost = 0;
    public int field_netConnectTimes = 0;
    public int field_moovRequestTimes = 0;
    public int field_moovCost = 0;
    public int field_moovSize = 0;
    public boolean field_moovCompleted = false;
    public int field_moovFailReason = 0;
    public int field_previousCompletedSize = 0;
    public int field_averageRequestSize = 0;
    public int field_averageRequestCost = 0;
    public int field_requestTotalCount = 0;
    public int field_requestCompletedCount = 0;
    public int field_requestTimeoutCount = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f214925c = 0;
    public int field_httpStatusCode = 0;
    public boolean field_isVideoReduced = false;

    /* renamed from: e, reason: collision with root package name */
    public int f214927e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f214928f = -1;
    public String field_httpResponseHeader = "";
    public int field_dnsCostTime = 0;
    public boolean field_isResume = false;
    public int field_delayTime = 0;
    public int field_connectCostTime = 0;
    public int field_waitResponseCostTime = 0;
    public int field_receiveCostTime = 0;
    public String field_serverIP = "";
    public int field_clientHostIP = 0;
    public int field_serverHostIP = 0;
    public String field_xErrorNo = "";
    public int field_cSeqCheck = 0;
    public boolean field_usePrivateProtocol = true;
    public boolean field_isCrossNet = false;
    public String field_clientIP = "";
    public int field_detailErrorType = 0;
    public int field_detailErrorCode = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f214929g = "";

    /* renamed from: j, reason: collision with root package name */
    public int f214932j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f214933k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f214934l = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f214935m = "";

    /* renamed from: n, reason: collision with root package name */
    public CdnLogic.SNSVideoProfile f214936n = null;

    /* renamed from: o, reason: collision with root package name */
    public CdnLogic.VideoInfo f214937o = null;

    /* renamed from: p, reason: collision with root package name */
    public CdnLogic.C2CDownloadResult f214938p = null;

    /* renamed from: q, reason: collision with root package name */
    public CdnLogic.C2CUploadResult f214939q = null;
    public int field_UploadHitCacheType = 0;
    public boolean field_needSendMsgField = true;
    public boolean field_convert2baseline = false;
    public boolean field_exist_whencheck = false;

    public String a() {
        if (this.field_usedSvrIps == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : this.field_usedSvrIps) {
            stringBuffer.append(str);
            stringBuffer.append("|");
        }
        return stringBuffer.toString();
    }

    public boolean b() {
        int i16;
        return this.field_upload_by_safecdn && (2 == (i16 = this.field_UploadHitCacheType) || 3 == i16);
    }

    public String toString() {
        String str = String.format("id:%s file:%s filelen:%d midlen:%d thlen:%d transInfo:%s retCode:%d toUser:%s arg:%s videoFileId:%s argInfo:%s hitcache:%d needsend:%b msgid:%d convert2baseline:%b thumbUrl:%s fileUrl:%s filemd5:%s thumbfilemd5:%s,mp4identifymd5:%s, exist_whencheck[%b], aesKey[%s], crc[%s], safecdn:%b field_recvedBytes:%d field_recvedTotalBytes:%d", this.f214923a, this.field_fileId, Long.valueOf(this.field_fileLength), Integer.valueOf(this.field_midimgLength), Integer.valueOf(this.field_thumbimgLength), this.field_transInfo, Integer.valueOf(this.field_retCode), this.field_toUser, this.field_arg, this.field_videoFileId, this.field_argInfo, Integer.valueOf(this.field_UploadHitCacheType), Boolean.valueOf(this.field_needSendMsgField), 0, Boolean.valueOf(this.field_convert2baseline), this.field_thumbUrl, this.field_fileUrl, this.field_filemd5, this.field_thumbfilemd5, this.field_mp4identifymd5, Boolean.valueOf(this.field_exist_whencheck), x8.G1(this.field_aesKey), Integer.valueOf(this.field_filecrc), Boolean.valueOf(this.field_upload_by_safecdn), Long.valueOf(this.field_recvedBytes), Long.valueOf(this.field_recvedTotalBytes));
        if (this.field_sKeyrespbuf == null) {
            return str;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        Object[] objArr = new Object[1];
        byte[] bArr = this.field_sKeyrespbuf;
        char[] cArr = new char[bArr.length * 2];
        for (int i16 = 0; i16 < bArr.length; i16++) {
            int i17 = bArr[i16] & 255;
            int i18 = i16 * 2;
            char[] cArr2 = f214922r;
            cArr[i18] = cArr2[i17 >>> 4];
            cArr[i18 + 1] = cArr2[i17 & 15];
        }
        objArr[0] = new String(cArr);
        sb6.append(String.format("skeyrespbuf:%s", objArr));
        return sb6.toString();
    }
}
