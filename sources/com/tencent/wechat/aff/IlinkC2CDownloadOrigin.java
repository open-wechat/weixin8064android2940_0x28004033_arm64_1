package com.tencent.wechat.aff;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.jsapi.a9;
import com.tencent.mm.plugin.appbrand.jsapi.pay.s1;
import com.tencent.mm.plugin.appbrand.jsapi.share.h;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes14.dex */
public class IlinkC2CDownloadOrigin extends f {
    private static final IlinkC2CDownloadOrigin DEFAULT_INSTANCE = new IlinkC2CDownloadOrigin();
    private g aeskey;
    private long apptype;
    private g arg_info;
    private g authkey;
    private int backup_length;
    private int backup_offset;
    private g bakup_url;
    private g bigfile_signture;
    private long bizid;
    private int blocksize;
    private int certificate_policy;
    private long chatnum;
    private int chattype;
    private int concurrent_count;
    private String custom_request_header;
    private String debugip;
    private int download_behavior;
    private int expect_image_format;
    private String expected_filemd5;
    private long expected_filesize;
    private g fakeBigfileSignature;
    private g fakeBigfileSignatureAeskey;
    private g feed_id_;
    private int feed_pic_count_;
    private g fileid;
    private String filekey;
    private long filesize_hint;
    private long filesize_max;
    private long filetype;
    private g flowtag;
    private int group_capacity;
    private g group_key;
    private g hls_videoflag;
    private g host;
    private g http_method;
    private g initial_decrypt_iv;
    private long initial_length;
    private long initial_offset;
    private boolean is_cold_snsdata;
    private boolean is_hlsvideo;
    private boolean is_hot_snsvideo;
    private boolean is_silent_task;
    private boolean isautostart;
    private int islargesvide;
    private boolean issmallvideo;
    private boolean isstoragemode;
    private int max_http_redirect_count;
    private int max_pcdn_connections;
    private int max_retry_count;
    private g msg_extra;
    private int msg_type_;
    private boolean needreport;
    private int pcdn_appid;
    private long predownload_minsize;
    private int predownload_ratio;
    private int queue_timeout_seconds;
    private IlinkC2CQuicTaskParams quic_task_params;
    private g referer;
    private int request_video_format;
    private g request_videoflag;
    private String savepath;
    private long sns_decrypt_key;
    private g sns_scene;
    private g snsvideo_extradata;
    private String statefile;
    private long statefile_keep_hours;
    private long task_start_time;
    private int transfor_timeout_seconds;
    private g url;
    private boolean use_cronet;
    private boolean use_multithread;
    private boolean use_newdns;
    private int videoflag_policy;
    private int videomode;
    private LinkedList<IlinkC2CBatchSnsReqImageData> batch_image_req_datas = new LinkedList<>();
    private LinkedList<IlinkC2CCdnKv> verify_headers = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[77];

    public static IlinkC2CDownloadOrigin create() {
        return new IlinkC2CDownloadOrigin();
    }

    public static IlinkC2CDownloadOrigin getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkC2CDownloadOrigin newBuilder() {
        return new IlinkC2CDownloadOrigin();
    }

    public IlinkC2CDownloadOrigin addAllElementBatchImageReqDatas(Collection<IlinkC2CBatchSnsReqImageData> collection) {
        this.batch_image_req_datas.addAll(collection);
        this.hasSetFields[57] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin addAllElementVerifyHeaders(Collection<IlinkC2CCdnKv> collection) {
        this.verify_headers.addAll(collection);
        this.hasSetFields[68] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin addElementBatchImageReqDatas(IlinkC2CBatchSnsReqImageData ilinkC2CBatchSnsReqImageData) {
        this.batch_image_req_datas.add(ilinkC2CBatchSnsReqImageData);
        this.hasSetFields[57] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin addElementVerifyHeaders(IlinkC2CCdnKv ilinkC2CCdnKv) {
        this.verify_headers.add(ilinkC2CCdnKv);
        this.hasSetFields[68] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkC2CDownloadOrigin)) {
            return false;
        }
        IlinkC2CDownloadOrigin ilinkC2CDownloadOrigin = (IlinkC2CDownloadOrigin) fVar;
        return oy0.f.a(this.filekey, ilinkC2CDownloadOrigin.filekey) && oy0.f.a(this.debugip, ilinkC2CDownloadOrigin.debugip) && oy0.f.a(this.authkey, ilinkC2CDownloadOrigin.authkey) && oy0.f.a(this.arg_info, ilinkC2CDownloadOrigin.arg_info) && oy0.f.a(Boolean.valueOf(this.needreport), Boolean.valueOf(ilinkC2CDownloadOrigin.needreport)) && oy0.f.a(Integer.valueOf(this.queue_timeout_seconds), Integer.valueOf(ilinkC2CDownloadOrigin.queue_timeout_seconds)) && oy0.f.a(Integer.valueOf(this.transfor_timeout_seconds), Integer.valueOf(ilinkC2CDownloadOrigin.transfor_timeout_seconds)) && oy0.f.a(Long.valueOf(this.statefile_keep_hours), Long.valueOf(ilinkC2CDownloadOrigin.statefile_keep_hours)) && oy0.f.a(this.statefile, ilinkC2CDownloadOrigin.statefile) && oy0.f.a(this.expected_filemd5, ilinkC2CDownloadOrigin.expected_filemd5) && oy0.f.a(Long.valueOf(this.expected_filesize), Long.valueOf(ilinkC2CDownloadOrigin.expected_filesize)) && oy0.f.a(this.savepath, ilinkC2CDownloadOrigin.savepath) && oy0.f.a(Long.valueOf(this.filesize_max), Long.valueOf(ilinkC2CDownloadOrigin.filesize_max)) && oy0.f.a(this.aeskey, ilinkC2CDownloadOrigin.aeskey) && oy0.f.a(Long.valueOf(this.filetype), Long.valueOf(ilinkC2CDownloadOrigin.filetype)) && oy0.f.a(Long.valueOf(this.apptype), Long.valueOf(ilinkC2CDownloadOrigin.apptype)) && oy0.f.a(Long.valueOf(this.bizid), Long.valueOf(ilinkC2CDownloadOrigin.bizid)) && oy0.f.a(Integer.valueOf(this.concurrent_count), Integer.valueOf(ilinkC2CDownloadOrigin.concurrent_count)) && oy0.f.a(Boolean.valueOf(this.use_multithread), Boolean.valueOf(ilinkC2CDownloadOrigin.use_multithread)) && oy0.f.a(this.custom_request_header, ilinkC2CDownloadOrigin.custom_request_header) && oy0.f.a(Long.valueOf(this.filesize_hint), Long.valueOf(ilinkC2CDownloadOrigin.filesize_hint)) && oy0.f.a(Integer.valueOf(this.download_behavior), Integer.valueOf(ilinkC2CDownloadOrigin.download_behavior)) && oy0.f.a(this.flowtag, ilinkC2CDownloadOrigin.flowtag) && oy0.f.a(Long.valueOf(this.chatnum), Long.valueOf(ilinkC2CDownloadOrigin.chatnum)) && oy0.f.a(Boolean.valueOf(this.issmallvideo), Boolean.valueOf(ilinkC2CDownloadOrigin.issmallvideo)) && oy0.f.a(Integer.valueOf(this.islargesvide), Integer.valueOf(ilinkC2CDownloadOrigin.islargesvide)) && oy0.f.a(Integer.valueOf(this.request_video_format), Integer.valueOf(ilinkC2CDownloadOrigin.request_video_format)) && oy0.f.a(Integer.valueOf(this.videoflag_policy), Integer.valueOf(ilinkC2CDownloadOrigin.videoflag_policy)) && oy0.f.a(this.request_videoflag, ilinkC2CDownloadOrigin.request_videoflag) && oy0.f.a(Integer.valueOf(this.predownload_ratio), Integer.valueOf(ilinkC2CDownloadOrigin.predownload_ratio)) && oy0.f.a(Long.valueOf(this.predownload_minsize), Long.valueOf(ilinkC2CDownloadOrigin.predownload_minsize)) && oy0.f.a(Boolean.valueOf(this.is_hot_snsvideo), Boolean.valueOf(ilinkC2CDownloadOrigin.is_hot_snsvideo)) && oy0.f.a(Integer.valueOf(this.videomode), Integer.valueOf(ilinkC2CDownloadOrigin.videomode)) && oy0.f.a(this.msg_extra, ilinkC2CDownloadOrigin.msg_extra) && oy0.f.a(Boolean.valueOf(this.is_hlsvideo), Boolean.valueOf(ilinkC2CDownloadOrigin.is_hlsvideo)) && oy0.f.a(this.hls_videoflag, ilinkC2CDownloadOrigin.hls_videoflag) && oy0.f.a(this.initial_decrypt_iv, ilinkC2CDownloadOrigin.initial_decrypt_iv) && oy0.f.a(this.fileid, ilinkC2CDownloadOrigin.fileid) && oy0.f.a(this.bigfile_signture, ilinkC2CDownloadOrigin.bigfile_signture) && oy0.f.a(this.fakeBigfileSignature, ilinkC2CDownloadOrigin.fakeBigfileSignature) && oy0.f.a(this.fakeBigfileSignatureAeskey, ilinkC2CDownloadOrigin.fakeBigfileSignatureAeskey) && oy0.f.a(Boolean.valueOf(this.isstoragemode), Boolean.valueOf(ilinkC2CDownloadOrigin.isstoragemode)) && oy0.f.a(Boolean.valueOf(this.isautostart), Boolean.valueOf(ilinkC2CDownloadOrigin.isautostart)) && oy0.f.a(Boolean.valueOf(this.is_silent_task), Boolean.valueOf(ilinkC2CDownloadOrigin.is_silent_task)) && oy0.f.a(Integer.valueOf(this.chattype), Integer.valueOf(ilinkC2CDownloadOrigin.chattype)) && oy0.f.a(Integer.valueOf(this.blocksize), Integer.valueOf(ilinkC2CDownloadOrigin.blocksize)) && oy0.f.a(Integer.valueOf(this.expect_image_format), Integer.valueOf(ilinkC2CDownloadOrigin.expect_image_format)) && oy0.f.a(Integer.valueOf(this.max_retry_count), Integer.valueOf(ilinkC2CDownloadOrigin.max_retry_count)) && oy0.f.a(Boolean.valueOf(this.is_cold_snsdata), Boolean.valueOf(ilinkC2CDownloadOrigin.is_cold_snsdata)) && oy0.f.a(this.url, ilinkC2CDownloadOrigin.url) && oy0.f.a(this.sns_scene, ilinkC2CDownloadOrigin.sns_scene) && oy0.f.a(Long.valueOf(this.sns_decrypt_key), Long.valueOf(ilinkC2CDownloadOrigin.sns_decrypt_key)) && oy0.f.a(this.snsvideo_extradata, ilinkC2CDownloadOrigin.snsvideo_extradata) && oy0.f.a(Integer.valueOf(this.msg_type_), Integer.valueOf(ilinkC2CDownloadOrigin.msg_type_)) && oy0.f.a(this.feed_id_, ilinkC2CDownloadOrigin.feed_id_) && oy0.f.a(Integer.valueOf(this.feed_pic_count_), Integer.valueOf(ilinkC2CDownloadOrigin.feed_pic_count_)) && oy0.f.a(this.batch_image_req_datas, ilinkC2CDownloadOrigin.batch_image_req_datas) && oy0.f.a(this.referer, ilinkC2CDownloadOrigin.referer) && oy0.f.a(this.quic_task_params, ilinkC2CDownloadOrigin.quic_task_params) && oy0.f.a(Long.valueOf(this.task_start_time), Long.valueOf(ilinkC2CDownloadOrigin.task_start_time)) && oy0.f.a(this.http_method, ilinkC2CDownloadOrigin.http_method) && oy0.f.a(Boolean.valueOf(this.use_newdns), Boolean.valueOf(ilinkC2CDownloadOrigin.use_newdns)) && oy0.f.a(Boolean.valueOf(this.use_cronet), Boolean.valueOf(ilinkC2CDownloadOrigin.use_cronet)) && oy0.f.a(Integer.valueOf(this.certificate_policy), Integer.valueOf(ilinkC2CDownloadOrigin.certificate_policy)) && oy0.f.a(this.host, ilinkC2CDownloadOrigin.host) && oy0.f.a(Integer.valueOf(this.max_http_redirect_count), Integer.valueOf(ilinkC2CDownloadOrigin.max_http_redirect_count)) && oy0.f.a(this.bakup_url, ilinkC2CDownloadOrigin.bakup_url) && oy0.f.a(this.verify_headers, ilinkC2CDownloadOrigin.verify_headers) && oy0.f.a(Integer.valueOf(this.pcdn_appid), Integer.valueOf(ilinkC2CDownloadOrigin.pcdn_appid)) && oy0.f.a(Integer.valueOf(this.max_pcdn_connections), Integer.valueOf(ilinkC2CDownloadOrigin.max_pcdn_connections)) && oy0.f.a(Integer.valueOf(this.backup_offset), Integer.valueOf(ilinkC2CDownloadOrigin.backup_offset)) && oy0.f.a(Integer.valueOf(this.backup_length), Integer.valueOf(ilinkC2CDownloadOrigin.backup_length)) && oy0.f.a(Long.valueOf(this.initial_offset), Long.valueOf(ilinkC2CDownloadOrigin.initial_offset)) && oy0.f.a(Long.valueOf(this.initial_length), Long.valueOf(ilinkC2CDownloadOrigin.initial_length)) && oy0.f.a(this.group_key, ilinkC2CDownloadOrigin.group_key) && oy0.f.a(Integer.valueOf(this.group_capacity), Integer.valueOf(ilinkC2CDownloadOrigin.group_capacity));
    }

    public g getAeskey() {
        return this.hasSetFields[14] ? this.aeskey : g.f181695b;
    }

    public long getApptype() {
        return this.apptype;
    }

    public g getArgInfo() {
        return this.hasSetFields[4] ? this.arg_info : g.f181695b;
    }

    public g getAuthkey() {
        return this.hasSetFields[3] ? this.authkey : g.f181695b;
    }

    public int getBackupLength() {
        return this.backup_length;
    }

    public int getBackupOffset() {
        return this.backup_offset;
    }

    public g getBakupUrl() {
        return this.hasSetFields[67] ? this.bakup_url : g.f181695b;
    }

    public LinkedList<IlinkC2CBatchSnsReqImageData> getBatchImageReqDatas() {
        return this.batch_image_req_datas;
    }

    public g getBigfileSignture() {
        return this.hasSetFields[39] ? this.bigfile_signture : g.f181695b;
    }

    public long getBizid() {
        return this.bizid;
    }

    public int getBlocksize() {
        return this.blocksize;
    }

    public int getCertificatePolicy() {
        return this.certificate_policy;
    }

    public long getChatnum() {
        return this.chatnum;
    }

    public int getChattype() {
        return this.chattype;
    }

    public int getConcurrentCount() {
        return this.concurrent_count;
    }

    public String getCustomRequestHeader() {
        return this.hasSetFields[20] ? this.custom_request_header : "";
    }

    public String getDebugip() {
        return this.hasSetFields[2] ? this.debugip : "";
    }

    public int getDownloadBehavior() {
        return this.download_behavior;
    }

    public int getExpectImageFormat() {
        return this.expect_image_format;
    }

    public String getExpectedFilemd5() {
        return this.hasSetFields[10] ? this.expected_filemd5 : "";
    }

    public long getExpectedFilesize() {
        return this.expected_filesize;
    }

    public g getFakeBigfileSignature() {
        return this.hasSetFields[40] ? this.fakeBigfileSignature : g.f181695b;
    }

    public g getFakeBigfileSignatureAeskey() {
        return this.hasSetFields[41] ? this.fakeBigfileSignatureAeskey : g.f181695b;
    }

    public g getFeedId_() {
        return this.hasSetFields[55] ? this.feed_id_ : g.f181695b;
    }

    public int getFeedPicCount_() {
        return this.feed_pic_count_;
    }

    public g getFileid() {
        return this.hasSetFields[38] ? this.fileid : g.f181695b;
    }

    public String getFilekey() {
        return this.hasSetFields[1] ? this.filekey : "";
    }

    public long getFilesizeHint() {
        return this.filesize_hint;
    }

    public long getFilesizeMax() {
        return this.filesize_max;
    }

    public long getFiletype() {
        return this.filetype;
    }

    public g getFlowtag() {
        return this.hasSetFields[23] ? this.flowtag : g.f181695b;
    }

    public int getGroupCapacity() {
        return this.group_capacity;
    }

    public g getGroupKey() {
        return this.hasSetFields[75] ? this.group_key : g.f181695b;
    }

    public g getHlsVideoflag() {
        return this.hasSetFields[36] ? this.hls_videoflag : g.f181695b;
    }

    public g getHost() {
        return this.hasSetFields[65] ? this.host : g.f181695b;
    }

    public g getHttpMethod() {
        return this.hasSetFields[61] ? this.http_method : g.f181695b;
    }

    public g getInitialDecryptIv() {
        return this.hasSetFields[37] ? this.initial_decrypt_iv : g.f181695b;
    }

    public long getInitialLength() {
        return this.initial_length;
    }

    public long getInitialOffset() {
        return this.initial_offset;
    }

    public boolean getIsColdSnsdata() {
        return this.is_cold_snsdata;
    }

    public boolean getIsHlsvideo() {
        return this.is_hlsvideo;
    }

    public boolean getIsHotSnsvideo() {
        return this.is_hot_snsvideo;
    }

    public boolean getIsSilentTask() {
        return this.is_silent_task;
    }

    public boolean getIsautostart() {
        return this.isautostart;
    }

    public int getIslargesvide() {
        return this.islargesvide;
    }

    public boolean getIssmallvideo() {
        return this.issmallvideo;
    }

    public boolean getIsstoragemode() {
        return this.isstoragemode;
    }

    public int getMaxHttpRedirectCount() {
        return this.max_http_redirect_count;
    }

    public int getMaxPcdnConnections() {
        return this.max_pcdn_connections;
    }

    public int getMaxRetryCount() {
        return this.max_retry_count;
    }

    public g getMsgExtra() {
        return this.hasSetFields[34] ? this.msg_extra : g.f181695b;
    }

    public int getMsgType_() {
        return this.msg_type_;
    }

    public boolean getNeedreport() {
        return this.needreport;
    }

    public int getPcdnAppid() {
        return this.pcdn_appid;
    }

    public long getPredownloadMinsize() {
        return this.predownload_minsize;
    }

    public int getPredownloadRatio() {
        return this.predownload_ratio;
    }

    public int getQueueTimeoutSeconds() {
        return this.queue_timeout_seconds;
    }

    public IlinkC2CQuicTaskParams getQuicTaskParams() {
        return this.hasSetFields[59] ? this.quic_task_params : IlinkC2CQuicTaskParams.create();
    }

    public g getReferer() {
        return this.hasSetFields[58] ? this.referer : g.f181695b;
    }

    public int getRequestVideoFormat() {
        return this.request_video_format;
    }

    public g getRequestVideoflag() {
        return this.hasSetFields[29] ? this.request_videoflag : g.f181695b;
    }

    public String getSavepath() {
        return this.hasSetFields[12] ? this.savepath : "";
    }

    public long getSnsDecryptKey() {
        return this.sns_decrypt_key;
    }

    public g getSnsScene() {
        return this.hasSetFields[51] ? this.sns_scene : g.f181695b;
    }

    public g getSnsvideoExtradata() {
        return this.hasSetFields[53] ? this.snsvideo_extradata : g.f181695b;
    }

    public String getStatefile() {
        return this.hasSetFields[9] ? this.statefile : "";
    }

    public long getStatefileKeepHours() {
        return this.statefile_keep_hours;
    }

    public long getTaskStartTime() {
        return this.task_start_time;
    }

    public int getTransforTimeoutSeconds() {
        return this.transfor_timeout_seconds;
    }

    public g getUrl() {
        return this.hasSetFields[50] ? this.url : g.f181695b;
    }

    public boolean getUseCronet() {
        return this.use_cronet;
    }

    public boolean getUseMultithread() {
        return this.use_multithread;
    }

    public boolean getUseNewdns() {
        return this.use_newdns;
    }

    public LinkedList<IlinkC2CCdnKv> getVerifyHeaders() {
        return this.verify_headers;
    }

    public int getVideoflagPolicy() {
        return this.videoflag_policy;
    }

    public int getVideomode() {
        return this.videomode;
    }

    public boolean hasAeskey() {
        return hasFieldNumber(14);
    }

    public boolean hasApptype() {
        return hasFieldNumber(16);
    }

    public boolean hasArgInfo() {
        return hasFieldNumber(4);
    }

    public boolean hasAuthkey() {
        return hasFieldNumber(3);
    }

    public boolean hasBackupLength() {
        return hasFieldNumber(72);
    }

    public boolean hasBackupOffset() {
        return hasFieldNumber(71);
    }

    public boolean hasBakupUrl() {
        return hasFieldNumber(67);
    }

    public boolean hasBatchImageReqDatas() {
        return hasFieldNumber(57);
    }

    public boolean hasBigfileSignture() {
        return hasFieldNumber(39);
    }

    public boolean hasBizid() {
        return hasFieldNumber(17);
    }

    public boolean hasBlocksize() {
        return hasFieldNumber(46);
    }

    public boolean hasCertificatePolicy() {
        return hasFieldNumber(64);
    }

    public boolean hasChatnum() {
        return hasFieldNumber(24);
    }

    public boolean hasChattype() {
        return hasFieldNumber(45);
    }

    public boolean hasConcurrentCount() {
        return hasFieldNumber(18);
    }

    public boolean hasCustomRequestHeader() {
        return hasFieldNumber(20);
    }

    public boolean hasDebugip() {
        return hasFieldNumber(2);
    }

    public boolean hasDownloadBehavior() {
        return hasFieldNumber(22);
    }

    public boolean hasExpectImageFormat() {
        return hasFieldNumber(47);
    }

    public boolean hasExpectedFilemd5() {
        return hasFieldNumber(10);
    }

    public boolean hasExpectedFilesize() {
        return hasFieldNumber(11);
    }

    public boolean hasFakeBigfileSignature() {
        return hasFieldNumber(40);
    }

    public boolean hasFakeBigfileSignatureAeskey() {
        return hasFieldNumber(41);
    }

    public boolean hasFeedId_() {
        return hasFieldNumber(55);
    }

    public boolean hasFeedPicCount_() {
        return hasFieldNumber(56);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasFileid() {
        return hasFieldNumber(38);
    }

    public boolean hasFilekey() {
        return hasFieldNumber(1);
    }

    public boolean hasFilesizeHint() {
        return hasFieldNumber(21);
    }

    public boolean hasFilesizeMax() {
        return hasFieldNumber(13);
    }

    public boolean hasFiletype() {
        return hasFieldNumber(15);
    }

    public boolean hasFlowtag() {
        return hasFieldNumber(23);
    }

    public boolean hasGroupCapacity() {
        return hasFieldNumber(76);
    }

    public boolean hasGroupKey() {
        return hasFieldNumber(75);
    }

    public boolean hasHlsVideoflag() {
        return hasFieldNumber(36);
    }

    public boolean hasHost() {
        return hasFieldNumber(65);
    }

    public boolean hasHttpMethod() {
        return hasFieldNumber(61);
    }

    public boolean hasInitialDecryptIv() {
        return hasFieldNumber(37);
    }

    public boolean hasInitialLength() {
        return hasFieldNumber(74);
    }

    public boolean hasInitialOffset() {
        return hasFieldNumber(73);
    }

    public boolean hasIsColdSnsdata() {
        return hasFieldNumber(49);
    }

    public boolean hasIsHlsvideo() {
        return hasFieldNumber(35);
    }

    public boolean hasIsHotSnsvideo() {
        return hasFieldNumber(32);
    }

    public boolean hasIsSilentTask() {
        return hasFieldNumber(44);
    }

    public boolean hasIsautostart() {
        return hasFieldNumber(43);
    }

    public boolean hasIslargesvide() {
        return hasFieldNumber(26);
    }

    public boolean hasIssmallvideo() {
        return hasFieldNumber(25);
    }

    public boolean hasIsstoragemode() {
        return hasFieldNumber(42);
    }

    public boolean hasMaxHttpRedirectCount() {
        return hasFieldNumber(66);
    }

    public boolean hasMaxPcdnConnections() {
        return hasFieldNumber(70);
    }

    public boolean hasMaxRetryCount() {
        return hasFieldNumber(48);
    }

    public boolean hasMsgExtra() {
        return hasFieldNumber(34);
    }

    public boolean hasMsgType_() {
        return hasFieldNumber(54);
    }

    public boolean hasNeedreport() {
        return hasFieldNumber(5);
    }

    public boolean hasPcdnAppid() {
        return hasFieldNumber(69);
    }

    public boolean hasPredownloadMinsize() {
        return hasFieldNumber(31);
    }

    public boolean hasPredownloadRatio() {
        return hasFieldNumber(30);
    }

    public boolean hasQueueTimeoutSeconds() {
        return hasFieldNumber(6);
    }

    public boolean hasQuicTaskParams() {
        return hasFieldNumber(59);
    }

    public boolean hasReferer() {
        return hasFieldNumber(58);
    }

    public boolean hasRequestVideoFormat() {
        return hasFieldNumber(27);
    }

    public boolean hasRequestVideoflag() {
        return hasFieldNumber(29);
    }

    public boolean hasSavepath() {
        return hasFieldNumber(12);
    }

    public boolean hasSnsDecryptKey() {
        return hasFieldNumber(52);
    }

    public boolean hasSnsScene() {
        return hasFieldNumber(51);
    }

    public boolean hasSnsvideoExtradata() {
        return hasFieldNumber(53);
    }

    public boolean hasStatefile() {
        return hasFieldNumber(9);
    }

    public boolean hasStatefileKeepHours() {
        return hasFieldNumber(8);
    }

    public boolean hasTaskStartTime() {
        return hasFieldNumber(60);
    }

    public boolean hasTransforTimeoutSeconds() {
        return hasFieldNumber(7);
    }

    public boolean hasUrl() {
        return hasFieldNumber(50);
    }

    public boolean hasUseCronet() {
        return hasFieldNumber(63);
    }

    public boolean hasUseMultithread() {
        return hasFieldNumber(19);
    }

    public boolean hasUseNewdns() {
        return hasFieldNumber(62);
    }

    public boolean hasVerifyHeaders() {
        return hasFieldNumber(68);
    }

    public boolean hasVideoflagPolicy() {
        return hasFieldNumber(28);
    }

    public boolean hasVideomode() {
        return hasFieldNumber(33);
    }

    public IlinkC2CDownloadOrigin mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkC2CDownloadOrigin();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iF = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.filekey;
            if (str != null && this.hasSetFields[1]) {
                aVar.j(1, str);
            }
            String str2 = this.debugip;
            if (str2 != null && this.hasSetFields[2]) {
                aVar.j(2, str2);
            }
            g gVar = this.authkey;
            if (gVar != null && this.hasSetFields[3]) {
                aVar.b(3, gVar);
            }
            g gVar2 = this.arg_info;
            if (gVar2 != null && this.hasSetFields[4]) {
                aVar.b(4, gVar2);
            }
            if (this.hasSetFields[5]) {
                aVar.a(5, this.needreport);
            }
            if (this.hasSetFields[6]) {
                aVar.f(6, this.queue_timeout_seconds);
            }
            if (this.hasSetFields[7]) {
                aVar.f(7, this.transfor_timeout_seconds);
            }
            if (this.hasSetFields[8]) {
                aVar.h(8, this.statefile_keep_hours);
            }
            String str3 = this.statefile;
            if (str3 != null && this.hasSetFields[9]) {
                aVar.j(9, str3);
            }
            String str4 = this.expected_filemd5;
            if (str4 != null && this.hasSetFields[10]) {
                aVar.j(10, str4);
            }
            if (this.hasSetFields[11]) {
                aVar.h(11, this.expected_filesize);
            }
            String str5 = this.savepath;
            if (str5 != null && this.hasSetFields[12]) {
                aVar.j(12, str5);
            }
            if (this.hasSetFields[13]) {
                aVar.h(13, this.filesize_max);
            }
            g gVar3 = this.aeskey;
            if (gVar3 != null && this.hasSetFields[14]) {
                aVar.b(14, gVar3);
            }
            if (this.hasSetFields[15]) {
                aVar.h(15, this.filetype);
            }
            if (this.hasSetFields[16]) {
                aVar.h(16, this.apptype);
            }
            if (this.hasSetFields[17]) {
                aVar.h(17, this.bizid);
            }
            if (this.hasSetFields[18]) {
                aVar.f(18, this.concurrent_count);
            }
            if (this.hasSetFields[19]) {
                aVar.a(19, this.use_multithread);
            }
            String str6 = this.custom_request_header;
            if (str6 != null && this.hasSetFields[20]) {
                aVar.j(20, str6);
            }
            if (this.hasSetFields[21]) {
                aVar.h(21, this.filesize_hint);
            }
            if (this.hasSetFields[22]) {
                aVar.f(22, this.download_behavior);
            }
            g gVar4 = this.flowtag;
            if (gVar4 != null && this.hasSetFields[23]) {
                aVar.b(23, gVar4);
            }
            if (this.hasSetFields[24]) {
                aVar.h(24, this.chatnum);
            }
            if (this.hasSetFields[25]) {
                aVar.a(25, this.issmallvideo);
            }
            if (this.hasSetFields[26]) {
                aVar.f(26, this.islargesvide);
            }
            if (this.hasSetFields[27]) {
                aVar.f(27, this.request_video_format);
            }
            if (this.hasSetFields[28]) {
                aVar.f(28, this.videoflag_policy);
            }
            g gVar5 = this.request_videoflag;
            if (gVar5 != null && this.hasSetFields[29]) {
                aVar.b(29, gVar5);
            }
            if (this.hasSetFields[30]) {
                aVar.f(30, this.predownload_ratio);
            }
            if (this.hasSetFields[31]) {
                aVar.h(31, this.predownload_minsize);
            }
            if (this.hasSetFields[32]) {
                aVar.a(32, this.is_hot_snsvideo);
            }
            if (this.hasSetFields[33]) {
                aVar.f(33, this.videomode);
            }
            g gVar6 = this.msg_extra;
            if (gVar6 != null && this.hasSetFields[34]) {
                aVar.b(34, gVar6);
            }
            if (this.hasSetFields[35]) {
                aVar.a(35, this.is_hlsvideo);
            }
            g gVar7 = this.hls_videoflag;
            if (gVar7 != null && this.hasSetFields[36]) {
                aVar.b(36, gVar7);
            }
            g gVar8 = this.initial_decrypt_iv;
            if (gVar8 != null && this.hasSetFields[37]) {
                aVar.b(37, gVar8);
            }
            g gVar9 = this.fileid;
            if (gVar9 != null && this.hasSetFields[38]) {
                aVar.b(38, gVar9);
            }
            g gVar10 = this.bigfile_signture;
            if (gVar10 != null && this.hasSetFields[39]) {
                aVar.b(39, gVar10);
            }
            g gVar11 = this.fakeBigfileSignature;
            if (gVar11 != null && this.hasSetFields[40]) {
                aVar.b(40, gVar11);
            }
            g gVar12 = this.fakeBigfileSignatureAeskey;
            if (gVar12 != null && this.hasSetFields[41]) {
                aVar.b(41, gVar12);
            }
            if (this.hasSetFields[42]) {
                aVar.a(42, this.isstoragemode);
            }
            if (this.hasSetFields[43]) {
                aVar.a(43, this.isautostart);
            }
            if (this.hasSetFields[44]) {
                aVar.a(44, this.is_silent_task);
            }
            if (this.hasSetFields[45]) {
                aVar.f(45, this.chattype);
            }
            if (this.hasSetFields[46]) {
                aVar.f(46, this.blocksize);
            }
            if (this.hasSetFields[47]) {
                aVar.f(47, this.expect_image_format);
            }
            if (this.hasSetFields[48]) {
                aVar.f(48, this.max_retry_count);
            }
            if (this.hasSetFields[49]) {
                aVar.a(49, this.is_cold_snsdata);
            }
            g gVar13 = this.url;
            if (gVar13 != null && this.hasSetFields[50]) {
                aVar.b(50, gVar13);
            }
            g gVar14 = this.sns_scene;
            if (gVar14 != null && this.hasSetFields[51]) {
                aVar.b(51, gVar14);
            }
            if (this.hasSetFields[52]) {
                aVar.h(52, this.sns_decrypt_key);
            }
            g gVar15 = this.snsvideo_extradata;
            if (gVar15 != null && this.hasSetFields[53]) {
                aVar.b(53, gVar15);
            }
            if (this.hasSetFields[54]) {
                aVar.f(54, this.msg_type_);
            }
            g gVar16 = this.feed_id_;
            if (gVar16 != null && this.hasSetFields[55]) {
                aVar.b(55, gVar16);
            }
            if (this.hasSetFields[56]) {
                aVar.f(56, this.feed_pic_count_);
            }
            aVar.g(57, 8, this.batch_image_req_datas);
            g gVar17 = this.referer;
            if (gVar17 != null && this.hasSetFields[58]) {
                aVar.b(58, gVar17);
            }
            IlinkC2CQuicTaskParams ilinkC2CQuicTaskParams = this.quic_task_params;
            if (ilinkC2CQuicTaskParams != null && this.hasSetFields[59]) {
                aVar.i(59, ilinkC2CQuicTaskParams.computeSize());
                this.quic_task_params.writeFields(aVar);
            }
            if (this.hasSetFields[60]) {
                aVar.h(60, this.task_start_time);
            }
            g gVar18 = this.http_method;
            if (gVar18 != null && this.hasSetFields[61]) {
                aVar.b(61, gVar18);
            }
            if (this.hasSetFields[62]) {
                aVar.a(62, this.use_newdns);
            }
            if (this.hasSetFields[63]) {
                aVar.a(63, this.use_cronet);
            }
            if (this.hasSetFields[64]) {
                aVar.f(64, this.certificate_policy);
            }
            g gVar19 = this.host;
            if (gVar19 != null && this.hasSetFields[65]) {
                aVar.b(65, gVar19);
            }
            if (this.hasSetFields[66]) {
                aVar.f(66, this.max_http_redirect_count);
            }
            g gVar20 = this.bakup_url;
            if (gVar20 != null && this.hasSetFields[67]) {
                aVar.b(67, gVar20);
            }
            aVar.g(68, 8, this.verify_headers);
            if (this.hasSetFields[69]) {
                aVar.f(69, this.pcdn_appid);
            }
            if (this.hasSetFields[70]) {
                aVar.f(70, this.max_pcdn_connections);
            }
            if (this.hasSetFields[71]) {
                aVar.f(71, this.backup_offset);
            }
            if (this.hasSetFields[72]) {
                aVar.f(72, this.backup_length);
            }
            if (this.hasSetFields[73]) {
                aVar.h(73, this.initial_offset);
            }
            if (this.hasSetFields[74]) {
                aVar.h(74, this.initial_length);
            }
            g gVar21 = this.group_key;
            if (gVar21 != null && this.hasSetFields[75]) {
                aVar.b(75, gVar21);
            }
            if (this.hasSetFields[76]) {
                aVar.f(76, this.group_capacity);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.filekey;
            if (str7 != null && this.hasSetFields[1]) {
                iF = gl5.a.j(1, str7) + 0;
            }
            String str8 = this.debugip;
            if (str8 != null && this.hasSetFields[2]) {
                iF += gl5.a.j(2, str8);
            }
            g gVar22 = this.authkey;
            if (gVar22 != null && this.hasSetFields[3]) {
                iF += gl5.a.b(3, gVar22);
            }
            g gVar23 = this.arg_info;
            if (gVar23 != null && this.hasSetFields[4]) {
                iF += gl5.a.b(4, gVar23);
            }
            if (this.hasSetFields[5]) {
                iF += gl5.a.a(5, this.needreport);
            }
            if (this.hasSetFields[6]) {
                iF += gl5.a.f(6, this.queue_timeout_seconds);
            }
            if (this.hasSetFields[7]) {
                iF += gl5.a.f(7, this.transfor_timeout_seconds);
            }
            if (this.hasSetFields[8]) {
                iF += gl5.a.h(8, this.statefile_keep_hours);
            }
            String str9 = this.statefile;
            if (str9 != null && this.hasSetFields[9]) {
                iF += gl5.a.j(9, str9);
            }
            String str10 = this.expected_filemd5;
            if (str10 != null && this.hasSetFields[10]) {
                iF += gl5.a.j(10, str10);
            }
            if (this.hasSetFields[11]) {
                iF += gl5.a.h(11, this.expected_filesize);
            }
            String str11 = this.savepath;
            if (str11 != null && this.hasSetFields[12]) {
                iF += gl5.a.j(12, str11);
            }
            if (this.hasSetFields[13]) {
                iF += gl5.a.h(13, this.filesize_max);
            }
            g gVar24 = this.aeskey;
            if (gVar24 != null && this.hasSetFields[14]) {
                iF += gl5.a.b(14, gVar24);
            }
            if (this.hasSetFields[15]) {
                iF += gl5.a.h(15, this.filetype);
            }
            if (this.hasSetFields[16]) {
                iF += gl5.a.h(16, this.apptype);
            }
            if (this.hasSetFields[17]) {
                iF += gl5.a.h(17, this.bizid);
            }
            if (this.hasSetFields[18]) {
                iF += gl5.a.f(18, this.concurrent_count);
            }
            if (this.hasSetFields[19]) {
                iF += gl5.a.a(19, this.use_multithread);
            }
            String str12 = this.custom_request_header;
            if (str12 != null && this.hasSetFields[20]) {
                iF += gl5.a.j(20, str12);
            }
            if (this.hasSetFields[21]) {
                iF += gl5.a.h(21, this.filesize_hint);
            }
            if (this.hasSetFields[22]) {
                iF += gl5.a.f(22, this.download_behavior);
            }
            g gVar25 = this.flowtag;
            if (gVar25 != null && this.hasSetFields[23]) {
                iF += gl5.a.b(23, gVar25);
            }
            if (this.hasSetFields[24]) {
                iF += gl5.a.h(24, this.chatnum);
            }
            if (this.hasSetFields[25]) {
                iF += gl5.a.a(25, this.issmallvideo);
            }
            if (this.hasSetFields[26]) {
                iF += gl5.a.f(26, this.islargesvide);
            }
            if (this.hasSetFields[27]) {
                iF += gl5.a.f(27, this.request_video_format);
            }
            if (this.hasSetFields[28]) {
                iF += gl5.a.f(28, this.videoflag_policy);
            }
            g gVar26 = this.request_videoflag;
            if (gVar26 != null && this.hasSetFields[29]) {
                iF += gl5.a.b(29, gVar26);
            }
            if (this.hasSetFields[30]) {
                iF += gl5.a.f(30, this.predownload_ratio);
            }
            if (this.hasSetFields[31]) {
                iF += gl5.a.h(31, this.predownload_minsize);
            }
            if (this.hasSetFields[32]) {
                iF += gl5.a.a(32, this.is_hot_snsvideo);
            }
            if (this.hasSetFields[33]) {
                iF += gl5.a.f(33, this.videomode);
            }
            g gVar27 = this.msg_extra;
            if (gVar27 != null && this.hasSetFields[34]) {
                iF += gl5.a.b(34, gVar27);
            }
            if (this.hasSetFields[35]) {
                iF += gl5.a.a(35, this.is_hlsvideo);
            }
            g gVar28 = this.hls_videoflag;
            if (gVar28 != null && this.hasSetFields[36]) {
                iF += gl5.a.b(36, gVar28);
            }
            g gVar29 = this.initial_decrypt_iv;
            if (gVar29 != null && this.hasSetFields[37]) {
                iF += gl5.a.b(37, gVar29);
            }
            g gVar30 = this.fileid;
            if (gVar30 != null && this.hasSetFields[38]) {
                iF += gl5.a.b(38, gVar30);
            }
            g gVar31 = this.bigfile_signture;
            if (gVar31 != null && this.hasSetFields[39]) {
                iF += gl5.a.b(39, gVar31);
            }
            g gVar32 = this.fakeBigfileSignature;
            if (gVar32 != null && this.hasSetFields[40]) {
                iF += gl5.a.b(40, gVar32);
            }
            g gVar33 = this.fakeBigfileSignatureAeskey;
            if (gVar33 != null && this.hasSetFields[41]) {
                iF += gl5.a.b(41, gVar33);
            }
            if (this.hasSetFields[42]) {
                iF += gl5.a.a(42, this.isstoragemode);
            }
            if (this.hasSetFields[43]) {
                iF += gl5.a.a(43, this.isautostart);
            }
            if (this.hasSetFields[44]) {
                iF += gl5.a.a(44, this.is_silent_task);
            }
            if (this.hasSetFields[45]) {
                iF += gl5.a.f(45, this.chattype);
            }
            if (this.hasSetFields[46]) {
                iF += gl5.a.f(46, this.blocksize);
            }
            if (this.hasSetFields[47]) {
                iF += gl5.a.f(47, this.expect_image_format);
            }
            if (this.hasSetFields[48]) {
                iF += gl5.a.f(48, this.max_retry_count);
            }
            if (this.hasSetFields[49]) {
                iF += gl5.a.a(49, this.is_cold_snsdata);
            }
            g gVar34 = this.url;
            if (gVar34 != null && this.hasSetFields[50]) {
                iF += gl5.a.b(50, gVar34);
            }
            g gVar35 = this.sns_scene;
            if (gVar35 != null && this.hasSetFields[51]) {
                iF += gl5.a.b(51, gVar35);
            }
            if (this.hasSetFields[52]) {
                iF += gl5.a.h(52, this.sns_decrypt_key);
            }
            g gVar36 = this.snsvideo_extradata;
            if (gVar36 != null && this.hasSetFields[53]) {
                iF += gl5.a.b(53, gVar36);
            }
            if (this.hasSetFields[54]) {
                iF += gl5.a.f(54, this.msg_type_);
            }
            g gVar37 = this.feed_id_;
            if (gVar37 != null && this.hasSetFields[55]) {
                iF += gl5.a.b(55, gVar37);
            }
            if (this.hasSetFields[56]) {
                iF += gl5.a.f(56, this.feed_pic_count_);
            }
            int iG = iF + gl5.a.g(57, 8, this.batch_image_req_datas);
            g gVar38 = this.referer;
            if (gVar38 != null && this.hasSetFields[58]) {
                iG += gl5.a.b(58, gVar38);
            }
            IlinkC2CQuicTaskParams ilinkC2CQuicTaskParams2 = this.quic_task_params;
            if (ilinkC2CQuicTaskParams2 != null && this.hasSetFields[59]) {
                iG += gl5.a.i(59, ilinkC2CQuicTaskParams2.computeSize());
            }
            if (this.hasSetFields[60]) {
                iG += gl5.a.h(60, this.task_start_time);
            }
            g gVar39 = this.http_method;
            if (gVar39 != null && this.hasSetFields[61]) {
                iG += gl5.a.b(61, gVar39);
            }
            if (this.hasSetFields[62]) {
                iG += gl5.a.a(62, this.use_newdns);
            }
            if (this.hasSetFields[63]) {
                iG += gl5.a.a(63, this.use_cronet);
            }
            if (this.hasSetFields[64]) {
                iG += gl5.a.f(64, this.certificate_policy);
            }
            g gVar40 = this.host;
            if (gVar40 != null && this.hasSetFields[65]) {
                iG += gl5.a.b(65, gVar40);
            }
            if (this.hasSetFields[66]) {
                iG += gl5.a.f(66, this.max_http_redirect_count);
            }
            g gVar41 = this.bakup_url;
            if (gVar41 != null && this.hasSetFields[67]) {
                iG += gl5.a.b(67, gVar41);
            }
            int iG2 = iG + gl5.a.g(68, 8, this.verify_headers);
            if (this.hasSetFields[69]) {
                iG2 += gl5.a.f(69, this.pcdn_appid);
            }
            if (this.hasSetFields[70]) {
                iG2 += gl5.a.f(70, this.max_pcdn_connections);
            }
            if (this.hasSetFields[71]) {
                iG2 += gl5.a.f(71, this.backup_offset);
            }
            if (this.hasSetFields[72]) {
                iG2 += gl5.a.f(72, this.backup_length);
            }
            if (this.hasSetFields[73]) {
                iG2 += gl5.a.h(73, this.initial_offset);
            }
            if (this.hasSetFields[74]) {
                iG2 += gl5.a.h(74, this.initial_length);
            }
            g gVar42 = this.group_key;
            if (gVar42 != null && this.hasSetFields[75]) {
                iG2 += gl5.a.b(75, gVar42);
            }
            return this.hasSetFields[76] ? iG2 + gl5.a.f(76, this.group_capacity) : iG2;
        }
        if (i16 == 2) {
            this.batch_image_req_datas.clear();
            this.verify_headers.clear();
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.filekey = aVar3.k(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.debugip = aVar3.k(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.authkey = aVar3.d(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.arg_info = aVar3.d(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.needreport = aVar3.c(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.queue_timeout_seconds = aVar3.h(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.transfor_timeout_seconds = aVar3.h(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            case 8:
                this.statefile_keep_hours = aVar3.i(iIntValue);
                this.hasSetFields[8] = true;
                return 0;
            case 9:
                this.statefile = aVar3.k(iIntValue);
                this.hasSetFields[9] = true;
                return 0;
            case 10:
                this.expected_filemd5 = aVar3.k(iIntValue);
                this.hasSetFields[10] = true;
                return 0;
            case 11:
                this.expected_filesize = aVar3.i(iIntValue);
                this.hasSetFields[11] = true;
                return 0;
            case 12:
                this.savepath = aVar3.k(iIntValue);
                this.hasSetFields[12] = true;
                return 0;
            case 13:
                this.filesize_max = aVar3.i(iIntValue);
                this.hasSetFields[13] = true;
                return 0;
            case 14:
                this.aeskey = aVar3.d(iIntValue);
                this.hasSetFields[14] = true;
                return 0;
            case 15:
                this.filetype = aVar3.i(iIntValue);
                this.hasSetFields[15] = true;
                return 0;
            case 16:
                this.apptype = aVar3.i(iIntValue);
                this.hasSetFields[16] = true;
                return 0;
            case 17:
                this.bizid = aVar3.i(iIntValue);
                this.hasSetFields[17] = true;
                return 0;
            case 18:
                this.concurrent_count = aVar3.h(iIntValue);
                this.hasSetFields[18] = true;
                return 0;
            case 19:
                this.use_multithread = aVar3.c(iIntValue);
                this.hasSetFields[19] = true;
                return 0;
            case 20:
                this.custom_request_header = aVar3.k(iIntValue);
                this.hasSetFields[20] = true;
                return 0;
            case 21:
                this.filesize_hint = aVar3.i(iIntValue);
                this.hasSetFields[21] = true;
                return 0;
            case 22:
                this.download_behavior = aVar3.h(iIntValue);
                this.hasSetFields[22] = true;
                return 0;
            case 23:
                this.flowtag = aVar3.d(iIntValue);
                this.hasSetFields[23] = true;
                return 0;
            case 24:
                this.chatnum = aVar3.i(iIntValue);
                this.hasSetFields[24] = true;
                return 0;
            case 25:
                this.issmallvideo = aVar3.c(iIntValue);
                this.hasSetFields[25] = true;
                return 0;
            case 26:
                this.islargesvide = aVar3.h(iIntValue);
                this.hasSetFields[26] = true;
                return 0;
            case 27:
                this.request_video_format = aVar3.h(iIntValue);
                this.hasSetFields[27] = true;
                return 0;
            case 28:
                this.videoflag_policy = aVar3.h(iIntValue);
                this.hasSetFields[28] = true;
                return 0;
            case 29:
                this.request_videoflag = aVar3.d(iIntValue);
                this.hasSetFields[29] = true;
                return 0;
            case 30:
                this.predownload_ratio = aVar3.h(iIntValue);
                this.hasSetFields[30] = true;
                return 0;
            case 31:
                this.predownload_minsize = aVar3.i(iIntValue);
                this.hasSetFields[31] = true;
                return 0;
            case 32:
                this.is_hot_snsvideo = aVar3.c(iIntValue);
                this.hasSetFields[32] = true;
                return 0;
            case 33:
                this.videomode = aVar3.h(iIntValue);
                this.hasSetFields[33] = true;
                return 0;
            case 34:
                this.msg_extra = aVar3.d(iIntValue);
                this.hasSetFields[34] = true;
                return 0;
            case 35:
                this.is_hlsvideo = aVar3.c(iIntValue);
                this.hasSetFields[35] = true;
                return 0;
            case 36:
                this.hls_videoflag = aVar3.d(iIntValue);
                this.hasSetFields[36] = true;
                return 0;
            case 37:
                this.initial_decrypt_iv = aVar3.d(iIntValue);
                this.hasSetFields[37] = true;
                return 0;
            case 38:
                this.fileid = aVar3.d(iIntValue);
                this.hasSetFields[38] = true;
                return 0;
            case 39:
                this.bigfile_signture = aVar3.d(iIntValue);
                this.hasSetFields[39] = true;
                return 0;
            case 40:
                this.fakeBigfileSignature = aVar3.d(iIntValue);
                this.hasSetFields[40] = true;
                return 0;
            case 41:
                this.fakeBigfileSignatureAeskey = aVar3.d(iIntValue);
                this.hasSetFields[41] = true;
                return 0;
            case 42:
                this.isstoragemode = aVar3.c(iIntValue);
                this.hasSetFields[42] = true;
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                this.isautostart = aVar3.c(iIntValue);
                this.hasSetFields[43] = true;
                return 0;
            case 44:
                this.is_silent_task = aVar3.c(iIntValue);
                this.hasSetFields[44] = true;
                return 0;
            case 45:
                this.chattype = aVar3.h(iIntValue);
                this.hasSetFields[45] = true;
                return 0;
            case 46:
                this.blocksize = aVar3.h(iIntValue);
                this.hasSetFields[46] = true;
                return 0;
            case 47:
                this.expect_image_format = aVar3.h(iIntValue);
                this.hasSetFields[47] = true;
                return 0;
            case 48:
                this.max_retry_count = aVar3.h(iIntValue);
                this.hasSetFields[48] = true;
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                this.is_cold_snsdata = aVar3.c(iIntValue);
                this.hasSetFields[49] = true;
                return 0;
            case 50:
                this.url = aVar3.d(iIntValue);
                this.hasSetFields[50] = true;
                return 0;
            case 51:
                this.sns_scene = aVar3.d(iIntValue);
                this.hasSetFields[51] = true;
                return 0;
            case 52:
                this.sns_decrypt_key = aVar3.i(iIntValue);
                this.hasSetFields[52] = true;
                return 0;
            case 53:
                this.snsvideo_extradata = aVar3.d(iIntValue);
                this.hasSetFields[53] = true;
                return 0;
            case 54:
                this.msg_type_ = aVar3.h(iIntValue);
                this.hasSetFields[54] = true;
                return 0;
            case 55:
                this.feed_id_ = aVar3.d(iIntValue);
                this.hasSetFields[55] = true;
                return 0;
            case 56:
                this.feed_pic_count_ = aVar3.h(iIntValue);
                this.hasSetFields[56] = true;
                return 0;
            case s1.CTRL_INDEX /* 57 */:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    IlinkC2CBatchSnsReqImageData ilinkC2CBatchSnsReqImageData = new IlinkC2CBatchSnsReqImageData();
                    if (bArr != null && bArr.length > 0) {
                        ilinkC2CBatchSnsReqImageData.parseFrom(bArr);
                    }
                    this.batch_image_req_datas.add(ilinkC2CBatchSnsReqImageData);
                }
                this.hasSetFields[57] = true;
                return 0;
            case 58:
                this.referer = aVar3.d(iIntValue);
                this.hasSetFields[58] = true;
                return 0;
            case a9.CTRL_INDEX /* 59 */:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    IlinkC2CQuicTaskParams ilinkC2CQuicTaskParams3 = new IlinkC2CQuicTaskParams();
                    if (bArr2 != null && bArr2.length > 0) {
                        ilinkC2CQuicTaskParams3.parseFrom(bArr2);
                    }
                    this.quic_task_params = ilinkC2CQuicTaskParams3;
                }
                this.hasSetFields[59] = true;
                return 0;
            case 60:
                this.task_start_time = aVar3.i(iIntValue);
                this.hasSetFields[60] = true;
                return 0;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                this.http_method = aVar3.d(iIntValue);
                this.hasSetFields[61] = true;
                return 0;
            case 62:
                this.use_newdns = aVar3.c(iIntValue);
                this.hasSetFields[62] = true;
                return 0;
            case 63:
                this.use_cronet = aVar3.c(iIntValue);
                this.hasSetFields[63] = true;
                return 0;
            case 64:
                this.certificate_policy = aVar3.h(iIntValue);
                this.hasSetFields[64] = true;
                return 0;
            case 65:
                this.host = aVar3.d(iIntValue);
                this.hasSetFields[65] = true;
                return 0;
            case 66:
                this.max_http_redirect_count = aVar3.h(iIntValue);
                this.hasSetFields[66] = true;
                return 0;
            case 67:
                this.bakup_url = aVar3.d(iIntValue);
                this.hasSetFields[67] = true;
                return 0;
            case 68:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    IlinkC2CCdnKv ilinkC2CCdnKv = new IlinkC2CCdnKv();
                    if (bArr3 != null && bArr3.length > 0) {
                        ilinkC2CCdnKv.parseFrom(bArr3);
                    }
                    this.verify_headers.add(ilinkC2CCdnKv);
                }
                this.hasSetFields[68] = true;
                return 0;
            case 69:
                this.pcdn_appid = aVar3.h(iIntValue);
                this.hasSetFields[69] = true;
                return 0;
            case 70:
                this.max_pcdn_connections = aVar3.h(iIntValue);
                this.hasSetFields[70] = true;
                return 0;
            case 71:
                this.backup_offset = aVar3.h(iIntValue);
                this.hasSetFields[71] = true;
                return 0;
            case 72:
                this.backup_length = aVar3.h(iIntValue);
                this.hasSetFields[72] = true;
                return 0;
            case h.CTRL_INDEX /* 73 */:
                this.initial_offset = aVar3.i(iIntValue);
                this.hasSetFields[73] = true;
                return 0;
            case 74:
                this.initial_length = aVar3.i(iIntValue);
                this.hasSetFields[74] = true;
                return 0;
            case 75:
                this.group_key = aVar3.d(iIntValue);
                this.hasSetFields[75] = true;
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
                this.group_capacity = aVar3.h(iIntValue);
                this.hasSetFields[76] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkC2CDownloadOrigin setAeskey(g gVar) {
        this.aeskey = gVar;
        this.hasSetFields[14] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setApptype(long j16) {
        this.apptype = j16;
        this.hasSetFields[16] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setArgInfo(g gVar) {
        this.arg_info = gVar;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setAuthkey(g gVar) {
        this.authkey = gVar;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setBackupLength(int i16) {
        this.backup_length = i16;
        this.hasSetFields[72] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setBackupOffset(int i16) {
        this.backup_offset = i16;
        this.hasSetFields[71] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setBakupUrl(g gVar) {
        this.bakup_url = gVar;
        this.hasSetFields[67] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setBatchImageReqDatas(LinkedList<IlinkC2CBatchSnsReqImageData> linkedList) {
        this.batch_image_req_datas = linkedList;
        this.hasSetFields[57] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setBigfileSignture(g gVar) {
        this.bigfile_signture = gVar;
        this.hasSetFields[39] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setBizid(long j16) {
        this.bizid = j16;
        this.hasSetFields[17] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setBlocksize(int i16) {
        this.blocksize = i16;
        this.hasSetFields[46] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setCertificatePolicy(int i16) {
        this.certificate_policy = i16;
        this.hasSetFields[64] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setChatnum(long j16) {
        this.chatnum = j16;
        this.hasSetFields[24] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setChattype(int i16) {
        this.chattype = i16;
        this.hasSetFields[45] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setConcurrentCount(int i16) {
        this.concurrent_count = i16;
        this.hasSetFields[18] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setCustomRequestHeader(String str) {
        this.custom_request_header = str;
        this.hasSetFields[20] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setDebugip(String str) {
        this.debugip = str;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setDownloadBehavior(int i16) {
        this.download_behavior = i16;
        this.hasSetFields[22] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setExpectImageFormat(int i16) {
        this.expect_image_format = i16;
        this.hasSetFields[47] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setExpectedFilemd5(String str) {
        this.expected_filemd5 = str;
        this.hasSetFields[10] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setExpectedFilesize(long j16) {
        this.expected_filesize = j16;
        this.hasSetFields[11] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setFakeBigfileSignature(g gVar) {
        this.fakeBigfileSignature = gVar;
        this.hasSetFields[40] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setFakeBigfileSignatureAeskey(g gVar) {
        this.fakeBigfileSignatureAeskey = gVar;
        this.hasSetFields[41] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setFeedId_(g gVar) {
        this.feed_id_ = gVar;
        this.hasSetFields[55] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setFeedPicCount_(int i16) {
        this.feed_pic_count_ = i16;
        this.hasSetFields[56] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setFileid(g gVar) {
        this.fileid = gVar;
        this.hasSetFields[38] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setFilekey(String str) {
        this.filekey = str;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setFilesizeHint(long j16) {
        this.filesize_hint = j16;
        this.hasSetFields[21] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setFilesizeMax(long j16) {
        this.filesize_max = j16;
        this.hasSetFields[13] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setFiletype(long j16) {
        this.filetype = j16;
        this.hasSetFields[15] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setFlowtag(g gVar) {
        this.flowtag = gVar;
        this.hasSetFields[23] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setGroupCapacity(int i16) {
        this.group_capacity = i16;
        this.hasSetFields[76] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setGroupKey(g gVar) {
        this.group_key = gVar;
        this.hasSetFields[75] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setHlsVideoflag(g gVar) {
        this.hls_videoflag = gVar;
        this.hasSetFields[36] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setHost(g gVar) {
        this.host = gVar;
        this.hasSetFields[65] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setHttpMethod(g gVar) {
        this.http_method = gVar;
        this.hasSetFields[61] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setInitialDecryptIv(g gVar) {
        this.initial_decrypt_iv = gVar;
        this.hasSetFields[37] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setInitialLength(long j16) {
        this.initial_length = j16;
        this.hasSetFields[74] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setInitialOffset(long j16) {
        this.initial_offset = j16;
        this.hasSetFields[73] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setIsColdSnsdata(boolean z16) {
        this.is_cold_snsdata = z16;
        this.hasSetFields[49] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setIsHlsvideo(boolean z16) {
        this.is_hlsvideo = z16;
        this.hasSetFields[35] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setIsHotSnsvideo(boolean z16) {
        this.is_hot_snsvideo = z16;
        this.hasSetFields[32] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setIsSilentTask(boolean z16) {
        this.is_silent_task = z16;
        this.hasSetFields[44] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setIsautostart(boolean z16) {
        this.isautostart = z16;
        this.hasSetFields[43] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setIslargesvide(int i16) {
        this.islargesvide = i16;
        this.hasSetFields[26] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setIssmallvideo(boolean z16) {
        this.issmallvideo = z16;
        this.hasSetFields[25] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setIsstoragemode(boolean z16) {
        this.isstoragemode = z16;
        this.hasSetFields[42] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setMaxHttpRedirectCount(int i16) {
        this.max_http_redirect_count = i16;
        this.hasSetFields[66] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setMaxPcdnConnections(int i16) {
        this.max_pcdn_connections = i16;
        this.hasSetFields[70] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setMaxRetryCount(int i16) {
        this.max_retry_count = i16;
        this.hasSetFields[48] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setMsgExtra(g gVar) {
        this.msg_extra = gVar;
        this.hasSetFields[34] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setMsgType_(int i16) {
        this.msg_type_ = i16;
        this.hasSetFields[54] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setNeedreport(boolean z16) {
        this.needreport = z16;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setPcdnAppid(int i16) {
        this.pcdn_appid = i16;
        this.hasSetFields[69] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setPredownloadMinsize(long j16) {
        this.predownload_minsize = j16;
        this.hasSetFields[31] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setPredownloadRatio(int i16) {
        this.predownload_ratio = i16;
        this.hasSetFields[30] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setQueueTimeoutSeconds(int i16) {
        this.queue_timeout_seconds = i16;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setQuicTaskParams(IlinkC2CQuicTaskParams ilinkC2CQuicTaskParams) {
        this.quic_task_params = ilinkC2CQuicTaskParams;
        this.hasSetFields[59] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setReferer(g gVar) {
        this.referer = gVar;
        this.hasSetFields[58] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setRequestVideoFormat(int i16) {
        this.request_video_format = i16;
        this.hasSetFields[27] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setRequestVideoflag(g gVar) {
        this.request_videoflag = gVar;
        this.hasSetFields[29] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setSavepath(String str) {
        this.savepath = str;
        this.hasSetFields[12] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setSnsDecryptKey(long j16) {
        this.sns_decrypt_key = j16;
        this.hasSetFields[52] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setSnsScene(g gVar) {
        this.sns_scene = gVar;
        this.hasSetFields[51] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setSnsvideoExtradata(g gVar) {
        this.snsvideo_extradata = gVar;
        this.hasSetFields[53] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setStatefile(String str) {
        this.statefile = str;
        this.hasSetFields[9] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setStatefileKeepHours(long j16) {
        this.statefile_keep_hours = j16;
        this.hasSetFields[8] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setTaskStartTime(long j16) {
        this.task_start_time = j16;
        this.hasSetFields[60] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setTransforTimeoutSeconds(int i16) {
        this.transfor_timeout_seconds = i16;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setUrl(g gVar) {
        this.url = gVar;
        this.hasSetFields[50] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setUseCronet(boolean z16) {
        this.use_cronet = z16;
        this.hasSetFields[63] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setUseMultithread(boolean z16) {
        this.use_multithread = z16;
        this.hasSetFields[19] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setUseNewdns(boolean z16) {
        this.use_newdns = z16;
        this.hasSetFields[62] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setVerifyHeaders(LinkedList<IlinkC2CCdnKv> linkedList) {
        this.verify_headers = linkedList;
        this.hasSetFields[68] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setVideoflagPolicy(int i16) {
        this.videoflag_policy = i16;
        this.hasSetFields[28] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin setVideomode(int i16) {
        this.videomode = i16;
        this.hasSetFields[33] = true;
        return this;
    }

    public IlinkC2CDownloadOrigin mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkC2CDownloadOrigin parseFrom(byte[] bArr) {
        return (IlinkC2CDownloadOrigin) super.parseFrom(bArr);
    }
}
