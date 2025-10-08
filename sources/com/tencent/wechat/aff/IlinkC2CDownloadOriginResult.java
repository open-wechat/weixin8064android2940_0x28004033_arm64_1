package com.tencent.wechat.aff;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.jsapi.a9;
import com.tencent.mm.plugin.appbrand.jsapi.pay.s1;
import com.tencent.mm.plugin.appbrand.jsapi.share.h;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;
import m51.u;

/* loaded from: classes14.dex */
public class IlinkC2CDownloadOriginResult extends f {
    private static final IlinkC2CDownloadOriginResult DEFAULT_INSTANCE = new IlinkC2CDownloadOriginResult();
    private g arg_info;
    private long available_bytes;
    private long averageConnectCost;
    private long averageRequestCost;
    private long averageRequestSize;
    private int averageRtt;
    private long averageSpeed;
    private int backup_length;
    private int backup_offset;
    private g batch_image_file_key;
    private g batch_pic_feedid;
    private g client_ip;
    private long connect_cost_ms;
    private IlinkC2CCronetTaskResult cronet_task_result;
    private boolean crossNet;
    private int cseq_result;
    private long current_filesize;
    private int detail_error_code;
    private g detail_error_msg;
    private int detail_error_type;
    private long dns_cost_ms;
    private long enQueueTime;
    private long endTime;
    private int error_code;
    private long file_size;
    private g fileid;
    private String filekey;
    private g filemd5;
    private int filetype;
    private long firstConnectCost;
    private boolean firstRequestCompleted;
    private long firstRequestCost;
    private long firstRequestDownloadSize;
    private long firstRequestSize;
    private boolean from_cronet;
    private g httpResponseHeader;
    private int httpStatusCode;
    private boolean is_resumed;
    private boolean is_sns_image_protocol_available;
    private int last_nettype;
    private int last_svrport;
    private boolean moovCompleted;
    private long moovCost;
    private int moovFailReason;
    private int moovRequestTimes;
    private long moovSize;
    private int netConnectTimes;
    private int ori_video_format;
    private g pic_cache_path;
    private int pic_index;
    private long previousCompletedSize;
    private boolean private_protocol;
    private g profile;
    private long queue_wait_cost_ms;
    private g real_used_url;
    private long recvedBytes;
    private g recved_video_format;
    private int requestCompletedCount;
    private int requestTimeoutCount;
    private int requestTotalCount;
    private long response_all_cost_ms;
    private long response_wait_cost_ms;
    private g server_ip;
    private IlinkC2CSNSVideoProfile snsvideo_profile;
    private IlinkC2CVideoInfo sp_videoinfo;
    private long startTime;
    private int svrFallbackCount;
    private long task_start_time;
    private long trace_id;
    private g trace_msg;
    private g transfor_msg;
    private int transport_protocol;
    private int transport_protocol_error;
    private long trywrite_bytes;
    private g video_cdn_msg;
    private int video_format;
    private g xerrno;
    private LinkedList<g> vUsedIp = new LinkedList<>();
    private LinkedList<IlinkC2CBatchSnsReqImageData> batch_image_need_retry = new LinkedList<>();
    private LinkedList<g> backup_listdata = new LinkedList<>();
    private LinkedList<IlinkC2CTlvMeta> backup_listmeta = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[82];

    public static IlinkC2CDownloadOriginResult create() {
        return new IlinkC2CDownloadOriginResult();
    }

    public static IlinkC2CDownloadOriginResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkC2CDownloadOriginResult newBuilder() {
        return new IlinkC2CDownloadOriginResult();
    }

    public IlinkC2CDownloadOriginResult addAllElementBackupListdata(Collection<g> collection) {
        this.backup_listdata.addAll(collection);
        this.hasSetFields[76] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult addAllElementBackupListmeta(Collection<IlinkC2CTlvMeta> collection) {
        this.backup_listmeta.addAll(collection);
        this.hasSetFields[77] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult addAllElementBatchImageNeedRetry(Collection<IlinkC2CBatchSnsReqImageData> collection) {
        this.batch_image_need_retry.addAll(collection);
        this.hasSetFields[62] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult addAllElementVUsedIp(Collection<g> collection) {
        this.vUsedIp.addAll(collection);
        this.hasSetFields[53] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult addElementBackupListdata(g gVar) {
        this.backup_listdata.add(gVar);
        this.hasSetFields[76] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult addElementBackupListmeta(IlinkC2CTlvMeta ilinkC2CTlvMeta) {
        this.backup_listmeta.add(ilinkC2CTlvMeta);
        this.hasSetFields[77] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult addElementBatchImageNeedRetry(IlinkC2CBatchSnsReqImageData ilinkC2CBatchSnsReqImageData) {
        this.batch_image_need_retry.add(ilinkC2CBatchSnsReqImageData);
        this.hasSetFields[62] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult addElementVUsedIp(g gVar) {
        this.vUsedIp.add(gVar);
        this.hasSetFields[53] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkC2CDownloadOriginResult)) {
            return false;
        }
        IlinkC2CDownloadOriginResult ilinkC2CDownloadOriginResult = (IlinkC2CDownloadOriginResult) fVar;
        return oy0.f.a(Integer.valueOf(this.error_code), Integer.valueOf(ilinkC2CDownloadOriginResult.error_code)) && oy0.f.a(Integer.valueOf(this.filetype), Integer.valueOf(ilinkC2CDownloadOriginResult.filetype)) && oy0.f.a(this.filekey, ilinkC2CDownloadOriginResult.filekey) && oy0.f.a(this.arg_info, ilinkC2CDownloadOriginResult.arg_info) && oy0.f.a(Long.valueOf(this.file_size), Long.valueOf(ilinkC2CDownloadOriginResult.file_size)) && oy0.f.a(this.fileid, ilinkC2CDownloadOriginResult.fileid) && oy0.f.a(this.transfor_msg, ilinkC2CDownloadOriginResult.transfor_msg) && oy0.f.a(this.trace_msg, ilinkC2CDownloadOriginResult.trace_msg) && oy0.f.a(this.filemd5, ilinkC2CDownloadOriginResult.filemd5) && oy0.f.a(Integer.valueOf(this.video_format), Integer.valueOf(ilinkC2CDownloadOriginResult.video_format)) && oy0.f.a(Integer.valueOf(this.ori_video_format), Integer.valueOf(ilinkC2CDownloadOriginResult.ori_video_format)) && oy0.f.a(this.recved_video_format, ilinkC2CDownloadOriginResult.recved_video_format) && oy0.f.a(this.video_cdn_msg, ilinkC2CDownloadOriginResult.video_cdn_msg) && oy0.f.a(Long.valueOf(this.recvedBytes), Long.valueOf(ilinkC2CDownloadOriginResult.recvedBytes)) && oy0.f.a(Long.valueOf(this.enQueueTime), Long.valueOf(ilinkC2CDownloadOriginResult.enQueueTime)) && oy0.f.a(Long.valueOf(this.startTime), Long.valueOf(ilinkC2CDownloadOriginResult.startTime)) && oy0.f.a(Long.valueOf(this.endTime), Long.valueOf(ilinkC2CDownloadOriginResult.endTime)) && oy0.f.a(Long.valueOf(this.firstRequestCost), Long.valueOf(ilinkC2CDownloadOriginResult.firstRequestCost)) && oy0.f.a(Long.valueOf(this.firstRequestSize), Long.valueOf(ilinkC2CDownloadOriginResult.firstRequestSize)) && oy0.f.a(Long.valueOf(this.firstRequestDownloadSize), Long.valueOf(ilinkC2CDownloadOriginResult.firstRequestDownloadSize)) && oy0.f.a(Boolean.valueOf(this.firstRequestCompleted), Boolean.valueOf(ilinkC2CDownloadOriginResult.firstRequestCompleted)) && oy0.f.a(Long.valueOf(this.averageSpeed), Long.valueOf(ilinkC2CDownloadOriginResult.averageSpeed)) && oy0.f.a(Long.valueOf(this.averageConnectCost), Long.valueOf(ilinkC2CDownloadOriginResult.averageConnectCost)) && oy0.f.a(Long.valueOf(this.firstConnectCost), Long.valueOf(ilinkC2CDownloadOriginResult.firstConnectCost)) && oy0.f.a(Integer.valueOf(this.netConnectTimes), Integer.valueOf(ilinkC2CDownloadOriginResult.netConnectTimes)) && oy0.f.a(Integer.valueOf(this.averageRtt), Integer.valueOf(ilinkC2CDownloadOriginResult.averageRtt)) && oy0.f.a(Integer.valueOf(this.moovRequestTimes), Integer.valueOf(ilinkC2CDownloadOriginResult.moovRequestTimes)) && oy0.f.a(Long.valueOf(this.moovCost), Long.valueOf(ilinkC2CDownloadOriginResult.moovCost)) && oy0.f.a(Long.valueOf(this.moovSize), Long.valueOf(ilinkC2CDownloadOriginResult.moovSize)) && oy0.f.a(Boolean.valueOf(this.moovCompleted), Boolean.valueOf(ilinkC2CDownloadOriginResult.moovCompleted)) && oy0.f.a(Integer.valueOf(this.moovFailReason), Integer.valueOf(ilinkC2CDownloadOriginResult.moovFailReason)) && oy0.f.a(Long.valueOf(this.previousCompletedSize), Long.valueOf(ilinkC2CDownloadOriginResult.previousCompletedSize)) && oy0.f.a(Long.valueOf(this.averageRequestSize), Long.valueOf(ilinkC2CDownloadOriginResult.averageRequestSize)) && oy0.f.a(Long.valueOf(this.averageRequestCost), Long.valueOf(ilinkC2CDownloadOriginResult.averageRequestCost)) && oy0.f.a(Integer.valueOf(this.requestTotalCount), Integer.valueOf(ilinkC2CDownloadOriginResult.requestTotalCount)) && oy0.f.a(Integer.valueOf(this.requestCompletedCount), Integer.valueOf(ilinkC2CDownloadOriginResult.requestCompletedCount)) && oy0.f.a(Integer.valueOf(this.requestTimeoutCount), Integer.valueOf(ilinkC2CDownloadOriginResult.requestTimeoutCount)) && oy0.f.a(Integer.valueOf(this.svrFallbackCount), Integer.valueOf(ilinkC2CDownloadOriginResult.svrFallbackCount)) && oy0.f.a(Integer.valueOf(this.httpStatusCode), Integer.valueOf(ilinkC2CDownloadOriginResult.httpStatusCode)) && oy0.f.a(this.httpResponseHeader, ilinkC2CDownloadOriginResult.httpResponseHeader) && oy0.f.a(this.real_used_url, ilinkC2CDownloadOriginResult.real_used_url) && oy0.f.a(Long.valueOf(this.dns_cost_ms), Long.valueOf(ilinkC2CDownloadOriginResult.dns_cost_ms)) && oy0.f.a(Long.valueOf(this.queue_wait_cost_ms), Long.valueOf(ilinkC2CDownloadOriginResult.queue_wait_cost_ms)) && oy0.f.a(Long.valueOf(this.connect_cost_ms), Long.valueOf(ilinkC2CDownloadOriginResult.connect_cost_ms)) && oy0.f.a(Long.valueOf(this.response_wait_cost_ms), Long.valueOf(ilinkC2CDownloadOriginResult.response_wait_cost_ms)) && oy0.f.a(Long.valueOf(this.response_all_cost_ms), Long.valueOf(ilinkC2CDownloadOriginResult.response_all_cost_ms)) && oy0.f.a(this.client_ip, ilinkC2CDownloadOriginResult.client_ip) && oy0.f.a(this.server_ip, ilinkC2CDownloadOriginResult.server_ip) && oy0.f.a(this.xerrno, ilinkC2CDownloadOriginResult.xerrno) && oy0.f.a(Integer.valueOf(this.cseq_result), Integer.valueOf(ilinkC2CDownloadOriginResult.cseq_result)) && oy0.f.a(Boolean.valueOf(this.crossNet), Boolean.valueOf(ilinkC2CDownloadOriginResult.crossNet)) && oy0.f.a(Boolean.valueOf(this.private_protocol), Boolean.valueOf(ilinkC2CDownloadOriginResult.private_protocol)) && oy0.f.a(this.vUsedIp, ilinkC2CDownloadOriginResult.vUsedIp) && oy0.f.a(Integer.valueOf(this.last_svrport), Integer.valueOf(ilinkC2CDownloadOriginResult.last_svrport)) && oy0.f.a(Integer.valueOf(this.last_nettype), Integer.valueOf(ilinkC2CDownloadOriginResult.last_nettype)) && oy0.f.a(Boolean.valueOf(this.is_resumed), Boolean.valueOf(ilinkC2CDownloadOriginResult.is_resumed)) && oy0.f.a(Boolean.valueOf(this.is_sns_image_protocol_available), Boolean.valueOf(ilinkC2CDownloadOriginResult.is_sns_image_protocol_available)) && oy0.f.a(Integer.valueOf(this.pic_index), Integer.valueOf(ilinkC2CDownloadOriginResult.pic_index)) && oy0.f.a(this.pic_cache_path, ilinkC2CDownloadOriginResult.pic_cache_path) && oy0.f.a(this.batch_pic_feedid, ilinkC2CDownloadOriginResult.batch_pic_feedid) && oy0.f.a(this.batch_image_file_key, ilinkC2CDownloadOriginResult.batch_image_file_key) && oy0.f.a(this.batch_image_need_retry, ilinkC2CDownloadOriginResult.batch_image_need_retry) && oy0.f.a(Integer.valueOf(this.detail_error_type), Integer.valueOf(ilinkC2CDownloadOriginResult.detail_error_type)) && oy0.f.a(Integer.valueOf(this.detail_error_code), Integer.valueOf(ilinkC2CDownloadOriginResult.detail_error_code)) && oy0.f.a(Long.valueOf(this.trywrite_bytes), Long.valueOf(ilinkC2CDownloadOriginResult.trywrite_bytes)) && oy0.f.a(Long.valueOf(this.available_bytes), Long.valueOf(ilinkC2CDownloadOriginResult.available_bytes)) && oy0.f.a(Long.valueOf(this.current_filesize), Long.valueOf(ilinkC2CDownloadOriginResult.current_filesize)) && oy0.f.a(this.detail_error_msg, ilinkC2CDownloadOriginResult.detail_error_msg) && oy0.f.a(Integer.valueOf(this.transport_protocol), Integer.valueOf(ilinkC2CDownloadOriginResult.transport_protocol)) && oy0.f.a(Integer.valueOf(this.transport_protocol_error), Integer.valueOf(ilinkC2CDownloadOriginResult.transport_protocol_error)) && oy0.f.a(Boolean.valueOf(this.from_cronet), Boolean.valueOf(ilinkC2CDownloadOriginResult.from_cronet)) && oy0.f.a(this.cronet_task_result, ilinkC2CDownloadOriginResult.cronet_task_result) && oy0.f.a(Long.valueOf(this.task_start_time), Long.valueOf(ilinkC2CDownloadOriginResult.task_start_time)) && oy0.f.a(Integer.valueOf(this.backup_offset), Integer.valueOf(ilinkC2CDownloadOriginResult.backup_offset)) && oy0.f.a(Integer.valueOf(this.backup_length), Integer.valueOf(ilinkC2CDownloadOriginResult.backup_length)) && oy0.f.a(this.backup_listdata, ilinkC2CDownloadOriginResult.backup_listdata) && oy0.f.a(this.backup_listmeta, ilinkC2CDownloadOriginResult.backup_listmeta) && oy0.f.a(this.snsvideo_profile, ilinkC2CDownloadOriginResult.snsvideo_profile) && oy0.f.a(this.sp_videoinfo, ilinkC2CDownloadOriginResult.sp_videoinfo) && oy0.f.a(Long.valueOf(this.trace_id), Long.valueOf(ilinkC2CDownloadOriginResult.trace_id)) && oy0.f.a(this.profile, ilinkC2CDownloadOriginResult.profile);
    }

    public g getArgInfo() {
        return this.hasSetFields[4] ? this.arg_info : g.f181695b;
    }

    public long getAvailableBytes() {
        return this.available_bytes;
    }

    public long getAverageConnectCost() {
        return this.averageConnectCost;
    }

    public long getAverageRequestCost() {
        return this.averageRequestCost;
    }

    public long getAverageRequestSize() {
        return this.averageRequestSize;
    }

    public int getAverageRtt() {
        return this.averageRtt;
    }

    public long getAverageSpeed() {
        return this.averageSpeed;
    }

    public int getBackupLength() {
        return this.backup_length;
    }

    public LinkedList<g> getBackupListdata() {
        return this.backup_listdata;
    }

    public LinkedList<IlinkC2CTlvMeta> getBackupListmeta() {
        return this.backup_listmeta;
    }

    public int getBackupOffset() {
        return this.backup_offset;
    }

    public g getBatchImageFileKey() {
        return this.hasSetFields[61] ? this.batch_image_file_key : g.f181695b;
    }

    public LinkedList<IlinkC2CBatchSnsReqImageData> getBatchImageNeedRetry() {
        return this.batch_image_need_retry;
    }

    public g getBatchPicFeedid() {
        return this.hasSetFields[60] ? this.batch_pic_feedid : g.f181695b;
    }

    public g getClientIp() {
        return this.hasSetFields[47] ? this.client_ip : g.f181695b;
    }

    public long getConnectCostMs() {
        return this.connect_cost_ms;
    }

    public IlinkC2CCronetTaskResult getCronetTaskResult() {
        return this.hasSetFields[72] ? this.cronet_task_result : IlinkC2CCronetTaskResult.create();
    }

    public boolean getCrossNet() {
        return this.crossNet;
    }

    public int getCseqResult() {
        return this.cseq_result;
    }

    public long getCurrentFilesize() {
        return this.current_filesize;
    }

    public int getDetailErrorCode() {
        return this.detail_error_code;
    }

    public g getDetailErrorMsg() {
        return this.hasSetFields[68] ? this.detail_error_msg : g.f181695b;
    }

    public int getDetailErrorType() {
        return this.detail_error_type;
    }

    public long getDnsCostMs() {
        return this.dns_cost_ms;
    }

    public long getEnQueueTime() {
        return this.enQueueTime;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public int getErrorCode() {
        return this.error_code;
    }

    public long getFileSize() {
        return this.file_size;
    }

    public g getFileid() {
        return this.hasSetFields[6] ? this.fileid : g.f181695b;
    }

    public String getFilekey() {
        return this.hasSetFields[3] ? this.filekey : "";
    }

    public g getFilemd5() {
        return this.hasSetFields[9] ? this.filemd5 : g.f181695b;
    }

    public int getFiletype() {
        return this.filetype;
    }

    public long getFirstConnectCost() {
        return this.firstConnectCost;
    }

    public boolean getFirstRequestCompleted() {
        return this.firstRequestCompleted;
    }

    public long getFirstRequestCost() {
        return this.firstRequestCost;
    }

    public long getFirstRequestDownloadSize() {
        return this.firstRequestDownloadSize;
    }

    public long getFirstRequestSize() {
        return this.firstRequestSize;
    }

    public boolean getFromCronet() {
        return this.from_cronet;
    }

    public g getHttpResponseHeader() {
        return this.hasSetFields[40] ? this.httpResponseHeader : g.f181695b;
    }

    public int getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public boolean getIsResumed() {
        return this.is_resumed;
    }

    public boolean getIsSnsImageProtocolAvailable() {
        return this.is_sns_image_protocol_available;
    }

    public int getLastNettype() {
        return this.last_nettype;
    }

    public int getLastSvrport() {
        return this.last_svrport;
    }

    public boolean getMoovCompleted() {
        return this.moovCompleted;
    }

    public long getMoovCost() {
        return this.moovCost;
    }

    public int getMoovFailReason() {
        return this.moovFailReason;
    }

    public int getMoovRequestTimes() {
        return this.moovRequestTimes;
    }

    public long getMoovSize() {
        return this.moovSize;
    }

    public int getNetConnectTimes() {
        return this.netConnectTimes;
    }

    public int getOriVideoFormat() {
        return this.ori_video_format;
    }

    public g getPicCachePath() {
        return this.hasSetFields[59] ? this.pic_cache_path : g.f181695b;
    }

    public int getPicIndex() {
        return this.pic_index;
    }

    public long getPreviousCompletedSize() {
        return this.previousCompletedSize;
    }

    public boolean getPrivateProtocol() {
        return this.private_protocol;
    }

    public g getProfile() {
        return this.hasSetFields[81] ? this.profile : g.f181695b;
    }

    public long getQueueWaitCostMs() {
        return this.queue_wait_cost_ms;
    }

    public g getRealUsedUrl() {
        return this.hasSetFields[41] ? this.real_used_url : g.f181695b;
    }

    public long getRecvedBytes() {
        return this.recvedBytes;
    }

    public g getRecvedVideoFormat() {
        return this.hasSetFields[12] ? this.recved_video_format : g.f181695b;
    }

    public int getRequestCompletedCount() {
        return this.requestCompletedCount;
    }

    public int getRequestTimeoutCount() {
        return this.requestTimeoutCount;
    }

    public int getRequestTotalCount() {
        return this.requestTotalCount;
    }

    public long getResponseAllCostMs() {
        return this.response_all_cost_ms;
    }

    public long getResponseWaitCostMs() {
        return this.response_wait_cost_ms;
    }

    public g getServerIp() {
        return this.hasSetFields[48] ? this.server_ip : g.f181695b;
    }

    public IlinkC2CSNSVideoProfile getSnsvideoProfile() {
        return this.hasSetFields[78] ? this.snsvideo_profile : IlinkC2CSNSVideoProfile.create();
    }

    public IlinkC2CVideoInfo getSpVideoinfo() {
        return this.hasSetFields[79] ? this.sp_videoinfo : IlinkC2CVideoInfo.create();
    }

    public long getStartTime() {
        return this.startTime;
    }

    public int getSvrFallbackCount() {
        return this.svrFallbackCount;
    }

    public long getTaskStartTime() {
        return this.task_start_time;
    }

    public long getTraceId() {
        return this.trace_id;
    }

    public g getTraceMsg() {
        return this.hasSetFields[8] ? this.trace_msg : g.f181695b;
    }

    public g getTransforMsg() {
        return this.hasSetFields[7] ? this.transfor_msg : g.f181695b;
    }

    public int getTransportProtocol() {
        return this.transport_protocol;
    }

    public int getTransportProtocolError() {
        return this.transport_protocol_error;
    }

    public long getTrywriteBytes() {
        return this.trywrite_bytes;
    }

    public LinkedList<g> getVUsedIp() {
        return this.vUsedIp;
    }

    public g getVideoCdnMsg() {
        return this.hasSetFields[13] ? this.video_cdn_msg : g.f181695b;
    }

    public int getVideoFormat() {
        return this.video_format;
    }

    public g getXerrno() {
        return this.hasSetFields[49] ? this.xerrno : g.f181695b;
    }

    public boolean hasArgInfo() {
        return hasFieldNumber(4);
    }

    public boolean hasAvailableBytes() {
        return hasFieldNumber(66);
    }

    public boolean hasAverageConnectCost() {
        return hasFieldNumber(23);
    }

    public boolean hasAverageRequestCost() {
        return hasFieldNumber(34);
    }

    public boolean hasAverageRequestSize() {
        return hasFieldNumber(33);
    }

    public boolean hasAverageRtt() {
        return hasFieldNumber(26);
    }

    public boolean hasAverageSpeed() {
        return hasFieldNumber(22);
    }

    public boolean hasBackupLength() {
        return hasFieldNumber(75);
    }

    public boolean hasBackupListdata() {
        return hasFieldNumber(76);
    }

    public boolean hasBackupListmeta() {
        return hasFieldNumber(77);
    }

    public boolean hasBackupOffset() {
        return hasFieldNumber(74);
    }

    public boolean hasBatchImageFileKey() {
        return hasFieldNumber(61);
    }

    public boolean hasBatchImageNeedRetry() {
        return hasFieldNumber(62);
    }

    public boolean hasBatchPicFeedid() {
        return hasFieldNumber(60);
    }

    public boolean hasClientIp() {
        return hasFieldNumber(47);
    }

    public boolean hasConnectCostMs() {
        return hasFieldNumber(44);
    }

    public boolean hasCronetTaskResult() {
        return hasFieldNumber(72);
    }

    public boolean hasCrossNet() {
        return hasFieldNumber(51);
    }

    public boolean hasCseqResult() {
        return hasFieldNumber(50);
    }

    public boolean hasCurrentFilesize() {
        return hasFieldNumber(67);
    }

    public boolean hasDetailErrorCode() {
        return hasFieldNumber(64);
    }

    public boolean hasDetailErrorMsg() {
        return hasFieldNumber(68);
    }

    public boolean hasDetailErrorType() {
        return hasFieldNumber(63);
    }

    public boolean hasDnsCostMs() {
        return hasFieldNumber(42);
    }

    public boolean hasEnQueueTime() {
        return hasFieldNumber(15);
    }

    public boolean hasEndTime() {
        return hasFieldNumber(17);
    }

    public boolean hasErrorCode() {
        return hasFieldNumber(1);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasFileSize() {
        return hasFieldNumber(5);
    }

    public boolean hasFileid() {
        return hasFieldNumber(6);
    }

    public boolean hasFilekey() {
        return hasFieldNumber(3);
    }

    public boolean hasFilemd5() {
        return hasFieldNumber(9);
    }

    public boolean hasFiletype() {
        return hasFieldNumber(2);
    }

    public boolean hasFirstConnectCost() {
        return hasFieldNumber(24);
    }

    public boolean hasFirstRequestCompleted() {
        return hasFieldNumber(21);
    }

    public boolean hasFirstRequestCost() {
        return hasFieldNumber(18);
    }

    public boolean hasFirstRequestDownloadSize() {
        return hasFieldNumber(20);
    }

    public boolean hasFirstRequestSize() {
        return hasFieldNumber(19);
    }

    public boolean hasFromCronet() {
        return hasFieldNumber(71);
    }

    public boolean hasHttpResponseHeader() {
        return hasFieldNumber(40);
    }

    public boolean hasHttpStatusCode() {
        return hasFieldNumber(39);
    }

    public boolean hasIsResumed() {
        return hasFieldNumber(56);
    }

    public boolean hasIsSnsImageProtocolAvailable() {
        return hasFieldNumber(57);
    }

    public boolean hasLastNettype() {
        return hasFieldNumber(55);
    }

    public boolean hasLastSvrport() {
        return hasFieldNumber(54);
    }

    public boolean hasMoovCompleted() {
        return hasFieldNumber(30);
    }

    public boolean hasMoovCost() {
        return hasFieldNumber(28);
    }

    public boolean hasMoovFailReason() {
        return hasFieldNumber(31);
    }

    public boolean hasMoovRequestTimes() {
        return hasFieldNumber(27);
    }

    public boolean hasMoovSize() {
        return hasFieldNumber(29);
    }

    public boolean hasNetConnectTimes() {
        return hasFieldNumber(25);
    }

    public boolean hasOriVideoFormat() {
        return hasFieldNumber(11);
    }

    public boolean hasPicCachePath() {
        return hasFieldNumber(59);
    }

    public boolean hasPicIndex() {
        return hasFieldNumber(58);
    }

    public boolean hasPreviousCompletedSize() {
        return hasFieldNumber(32);
    }

    public boolean hasPrivateProtocol() {
        return hasFieldNumber(52);
    }

    public boolean hasProfile() {
        return hasFieldNumber(81);
    }

    public boolean hasQueueWaitCostMs() {
        return hasFieldNumber(43);
    }

    public boolean hasRealUsedUrl() {
        return hasFieldNumber(41);
    }

    public boolean hasRecvedBytes() {
        return hasFieldNumber(14);
    }

    public boolean hasRecvedVideoFormat() {
        return hasFieldNumber(12);
    }

    public boolean hasRequestCompletedCount() {
        return hasFieldNumber(36);
    }

    public boolean hasRequestTimeoutCount() {
        return hasFieldNumber(37);
    }

    public boolean hasRequestTotalCount() {
        return hasFieldNumber(35);
    }

    public boolean hasResponseAllCostMs() {
        return hasFieldNumber(46);
    }

    public boolean hasResponseWaitCostMs() {
        return hasFieldNumber(45);
    }

    public boolean hasServerIp() {
        return hasFieldNumber(48);
    }

    public boolean hasSnsvideoProfile() {
        return hasFieldNumber(78);
    }

    public boolean hasSpVideoinfo() {
        return hasFieldNumber(79);
    }

    public boolean hasStartTime() {
        return hasFieldNumber(16);
    }

    public boolean hasSvrFallbackCount() {
        return hasFieldNumber(38);
    }

    public boolean hasTaskStartTime() {
        return hasFieldNumber(73);
    }

    public boolean hasTraceId() {
        return hasFieldNumber(80);
    }

    public boolean hasTraceMsg() {
        return hasFieldNumber(8);
    }

    public boolean hasTransforMsg() {
        return hasFieldNumber(7);
    }

    public boolean hasTransportProtocol() {
        return hasFieldNumber(69);
    }

    public boolean hasTransportProtocolError() {
        return hasFieldNumber(70);
    }

    public boolean hasTrywriteBytes() {
        return hasFieldNumber(65);
    }

    public boolean hasVUsedIp() {
        return hasFieldNumber(53);
    }

    public boolean hasVideoCdnMsg() {
        return hasFieldNumber(13);
    }

    public boolean hasVideoFormat() {
        return hasFieldNumber(10);
    }

    public boolean hasXerrno() {
        return hasFieldNumber(49);
    }

    public IlinkC2CDownloadOriginResult mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkC2CDownloadOriginResult();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.f(1, this.error_code);
            }
            if (this.hasSetFields[2]) {
                aVar.f(2, this.filetype);
            }
            String str = this.filekey;
            if (str != null && this.hasSetFields[3]) {
                aVar.j(3, str);
            }
            g gVar = this.arg_info;
            if (gVar != null && this.hasSetFields[4]) {
                aVar.b(4, gVar);
            }
            if (this.hasSetFields[5]) {
                aVar.h(5, this.file_size);
            }
            g gVar2 = this.fileid;
            if (gVar2 != null && this.hasSetFields[6]) {
                aVar.b(6, gVar2);
            }
            g gVar3 = this.transfor_msg;
            if (gVar3 != null && this.hasSetFields[7]) {
                aVar.b(7, gVar3);
            }
            g gVar4 = this.trace_msg;
            if (gVar4 != null && this.hasSetFields[8]) {
                aVar.b(8, gVar4);
            }
            g gVar5 = this.filemd5;
            if (gVar5 != null && this.hasSetFields[9]) {
                aVar.b(9, gVar5);
            }
            if (this.hasSetFields[10]) {
                aVar.f(10, this.video_format);
            }
            if (this.hasSetFields[11]) {
                aVar.f(11, this.ori_video_format);
            }
            g gVar6 = this.recved_video_format;
            if (gVar6 != null && this.hasSetFields[12]) {
                aVar.b(12, gVar6);
            }
            g gVar7 = this.video_cdn_msg;
            if (gVar7 != null && this.hasSetFields[13]) {
                aVar.b(13, gVar7);
            }
            if (this.hasSetFields[14]) {
                aVar.h(14, this.recvedBytes);
            }
            if (this.hasSetFields[15]) {
                aVar.h(15, this.enQueueTime);
            }
            if (this.hasSetFields[16]) {
                aVar.h(16, this.startTime);
            }
            if (this.hasSetFields[17]) {
                aVar.h(17, this.endTime);
            }
            if (this.hasSetFields[18]) {
                aVar.h(18, this.firstRequestCost);
            }
            if (this.hasSetFields[19]) {
                aVar.h(19, this.firstRequestSize);
            }
            if (this.hasSetFields[20]) {
                aVar.h(20, this.firstRequestDownloadSize);
            }
            if (this.hasSetFields[21]) {
                aVar.a(21, this.firstRequestCompleted);
            }
            if (this.hasSetFields[22]) {
                aVar.h(22, this.averageSpeed);
            }
            if (this.hasSetFields[23]) {
                aVar.h(23, this.averageConnectCost);
            }
            if (this.hasSetFields[24]) {
                aVar.h(24, this.firstConnectCost);
            }
            if (this.hasSetFields[25]) {
                aVar.f(25, this.netConnectTimes);
            }
            if (this.hasSetFields[26]) {
                aVar.f(26, this.averageRtt);
            }
            if (this.hasSetFields[27]) {
                aVar.f(27, this.moovRequestTimes);
            }
            if (this.hasSetFields[28]) {
                aVar.h(28, this.moovCost);
            }
            if (this.hasSetFields[29]) {
                aVar.h(29, this.moovSize);
            }
            if (this.hasSetFields[30]) {
                aVar.a(30, this.moovCompleted);
            }
            if (this.hasSetFields[31]) {
                aVar.f(31, this.moovFailReason);
            }
            if (this.hasSetFields[32]) {
                aVar.h(32, this.previousCompletedSize);
            }
            if (this.hasSetFields[33]) {
                aVar.h(33, this.averageRequestSize);
            }
            if (this.hasSetFields[34]) {
                aVar.h(34, this.averageRequestCost);
            }
            if (this.hasSetFields[35]) {
                aVar.f(35, this.requestTotalCount);
            }
            if (this.hasSetFields[36]) {
                aVar.f(36, this.requestCompletedCount);
            }
            if (this.hasSetFields[37]) {
                aVar.f(37, this.requestTimeoutCount);
            }
            if (this.hasSetFields[38]) {
                aVar.f(38, this.svrFallbackCount);
            }
            if (this.hasSetFields[39]) {
                aVar.f(39, this.httpStatusCode);
            }
            g gVar8 = this.httpResponseHeader;
            if (gVar8 != null && this.hasSetFields[40]) {
                aVar.b(40, gVar8);
            }
            g gVar9 = this.real_used_url;
            if (gVar9 != null && this.hasSetFields[41]) {
                aVar.b(41, gVar9);
            }
            if (this.hasSetFields[42]) {
                aVar.h(42, this.dns_cost_ms);
            }
            if (this.hasSetFields[43]) {
                aVar.h(43, this.queue_wait_cost_ms);
            }
            if (this.hasSetFields[44]) {
                aVar.h(44, this.connect_cost_ms);
            }
            if (this.hasSetFields[45]) {
                aVar.h(45, this.response_wait_cost_ms);
            }
            if (this.hasSetFields[46]) {
                aVar.h(46, this.response_all_cost_ms);
            }
            g gVar10 = this.client_ip;
            if (gVar10 != null && this.hasSetFields[47]) {
                aVar.b(47, gVar10);
            }
            g gVar11 = this.server_ip;
            if (gVar11 != null && this.hasSetFields[48]) {
                aVar.b(48, gVar11);
            }
            g gVar12 = this.xerrno;
            if (gVar12 != null && this.hasSetFields[49]) {
                aVar.b(49, gVar12);
            }
            if (this.hasSetFields[50]) {
                aVar.f(50, this.cseq_result);
            }
            if (this.hasSetFields[51]) {
                aVar.a(51, this.crossNet);
            }
            if (this.hasSetFields[52]) {
                aVar.a(52, this.private_protocol);
            }
            aVar.g(53, 6, this.vUsedIp);
            if (this.hasSetFields[54]) {
                aVar.f(54, this.last_svrport);
            }
            if (this.hasSetFields[55]) {
                aVar.f(55, this.last_nettype);
            }
            if (this.hasSetFields[56]) {
                aVar.a(56, this.is_resumed);
            }
            if (this.hasSetFields[57]) {
                aVar.a(57, this.is_sns_image_protocol_available);
            }
            if (this.hasSetFields[58]) {
                aVar.f(58, this.pic_index);
            }
            g gVar13 = this.pic_cache_path;
            if (gVar13 != null && this.hasSetFields[59]) {
                aVar.b(59, gVar13);
            }
            g gVar14 = this.batch_pic_feedid;
            if (gVar14 != null && this.hasSetFields[60]) {
                aVar.b(60, gVar14);
            }
            g gVar15 = this.batch_image_file_key;
            if (gVar15 != null && this.hasSetFields[61]) {
                aVar.b(61, gVar15);
            }
            aVar.g(62, 8, this.batch_image_need_retry);
            if (this.hasSetFields[63]) {
                aVar.f(63, this.detail_error_type);
            }
            if (this.hasSetFields[64]) {
                aVar.f(64, this.detail_error_code);
            }
            if (this.hasSetFields[65]) {
                aVar.h(65, this.trywrite_bytes);
            }
            if (this.hasSetFields[66]) {
                aVar.h(66, this.available_bytes);
            }
            if (this.hasSetFields[67]) {
                aVar.h(67, this.current_filesize);
            }
            g gVar16 = this.detail_error_msg;
            if (gVar16 != null && this.hasSetFields[68]) {
                aVar.b(68, gVar16);
            }
            if (this.hasSetFields[69]) {
                aVar.f(69, this.transport_protocol);
            }
            if (this.hasSetFields[70]) {
                aVar.f(70, this.transport_protocol_error);
            }
            if (this.hasSetFields[71]) {
                aVar.a(71, this.from_cronet);
            }
            IlinkC2CCronetTaskResult ilinkC2CCronetTaskResult = this.cronet_task_result;
            if (ilinkC2CCronetTaskResult != null && this.hasSetFields[72]) {
                aVar.i(72, ilinkC2CCronetTaskResult.computeSize());
                this.cronet_task_result.writeFields(aVar);
            }
            if (this.hasSetFields[73]) {
                aVar.h(73, this.task_start_time);
            }
            if (this.hasSetFields[74]) {
                aVar.f(74, this.backup_offset);
            }
            if (this.hasSetFields[75]) {
                aVar.f(75, this.backup_length);
            }
            aVar.g(76, 6, this.backup_listdata);
            aVar.g(77, 8, this.backup_listmeta);
            IlinkC2CSNSVideoProfile ilinkC2CSNSVideoProfile = this.snsvideo_profile;
            if (ilinkC2CSNSVideoProfile != null && this.hasSetFields[78]) {
                aVar.i(78, ilinkC2CSNSVideoProfile.computeSize());
                this.snsvideo_profile.writeFields(aVar);
            }
            IlinkC2CVideoInfo ilinkC2CVideoInfo = this.sp_videoinfo;
            if (ilinkC2CVideoInfo != null && this.hasSetFields[79]) {
                aVar.i(79, ilinkC2CVideoInfo.computeSize());
                this.sp_videoinfo.writeFields(aVar);
            }
            if (this.hasSetFields[80]) {
                aVar.h(80, this.trace_id);
            }
            g gVar17 = this.profile;
            if (gVar17 != null && this.hasSetFields[81]) {
                aVar.b(81, gVar17);
            }
            return 0;
        }
        if (i16 == 1) {
            int iF = this.hasSetFields[1] ? gl5.a.f(1, this.error_code) + 0 : 0;
            if (this.hasSetFields[2]) {
                iF += gl5.a.f(2, this.filetype);
            }
            String str2 = this.filekey;
            if (str2 != null && this.hasSetFields[3]) {
                iF += gl5.a.j(3, str2);
            }
            g gVar18 = this.arg_info;
            if (gVar18 != null && this.hasSetFields[4]) {
                iF += gl5.a.b(4, gVar18);
            }
            if (this.hasSetFields[5]) {
                iF += gl5.a.h(5, this.file_size);
            }
            g gVar19 = this.fileid;
            if (gVar19 != null && this.hasSetFields[6]) {
                iF += gl5.a.b(6, gVar19);
            }
            g gVar20 = this.transfor_msg;
            if (gVar20 != null && this.hasSetFields[7]) {
                iF += gl5.a.b(7, gVar20);
            }
            g gVar21 = this.trace_msg;
            if (gVar21 != null && this.hasSetFields[8]) {
                iF += gl5.a.b(8, gVar21);
            }
            g gVar22 = this.filemd5;
            if (gVar22 != null && this.hasSetFields[9]) {
                iF += gl5.a.b(9, gVar22);
            }
            if (this.hasSetFields[10]) {
                iF += gl5.a.f(10, this.video_format);
            }
            if (this.hasSetFields[11]) {
                iF += gl5.a.f(11, this.ori_video_format);
            }
            g gVar23 = this.recved_video_format;
            if (gVar23 != null && this.hasSetFields[12]) {
                iF += gl5.a.b(12, gVar23);
            }
            g gVar24 = this.video_cdn_msg;
            if (gVar24 != null && this.hasSetFields[13]) {
                iF += gl5.a.b(13, gVar24);
            }
            if (this.hasSetFields[14]) {
                iF += gl5.a.h(14, this.recvedBytes);
            }
            if (this.hasSetFields[15]) {
                iF += gl5.a.h(15, this.enQueueTime);
            }
            if (this.hasSetFields[16]) {
                iF += gl5.a.h(16, this.startTime);
            }
            if (this.hasSetFields[17]) {
                iF += gl5.a.h(17, this.endTime);
            }
            if (this.hasSetFields[18]) {
                iF += gl5.a.h(18, this.firstRequestCost);
            }
            if (this.hasSetFields[19]) {
                iF += gl5.a.h(19, this.firstRequestSize);
            }
            if (this.hasSetFields[20]) {
                iF += gl5.a.h(20, this.firstRequestDownloadSize);
            }
            if (this.hasSetFields[21]) {
                iF += gl5.a.a(21, this.firstRequestCompleted);
            }
            if (this.hasSetFields[22]) {
                iF += gl5.a.h(22, this.averageSpeed);
            }
            if (this.hasSetFields[23]) {
                iF += gl5.a.h(23, this.averageConnectCost);
            }
            if (this.hasSetFields[24]) {
                iF += gl5.a.h(24, this.firstConnectCost);
            }
            if (this.hasSetFields[25]) {
                iF += gl5.a.f(25, this.netConnectTimes);
            }
            if (this.hasSetFields[26]) {
                iF += gl5.a.f(26, this.averageRtt);
            }
            if (this.hasSetFields[27]) {
                iF += gl5.a.f(27, this.moovRequestTimes);
            }
            if (this.hasSetFields[28]) {
                iF += gl5.a.h(28, this.moovCost);
            }
            if (this.hasSetFields[29]) {
                iF += gl5.a.h(29, this.moovSize);
            }
            if (this.hasSetFields[30]) {
                iF += gl5.a.a(30, this.moovCompleted);
            }
            if (this.hasSetFields[31]) {
                iF += gl5.a.f(31, this.moovFailReason);
            }
            if (this.hasSetFields[32]) {
                iF += gl5.a.h(32, this.previousCompletedSize);
            }
            if (this.hasSetFields[33]) {
                iF += gl5.a.h(33, this.averageRequestSize);
            }
            if (this.hasSetFields[34]) {
                iF += gl5.a.h(34, this.averageRequestCost);
            }
            if (this.hasSetFields[35]) {
                iF += gl5.a.f(35, this.requestTotalCount);
            }
            if (this.hasSetFields[36]) {
                iF += gl5.a.f(36, this.requestCompletedCount);
            }
            if (this.hasSetFields[37]) {
                iF += gl5.a.f(37, this.requestTimeoutCount);
            }
            if (this.hasSetFields[38]) {
                iF += gl5.a.f(38, this.svrFallbackCount);
            }
            if (this.hasSetFields[39]) {
                iF += gl5.a.f(39, this.httpStatusCode);
            }
            g gVar25 = this.httpResponseHeader;
            if (gVar25 != null && this.hasSetFields[40]) {
                iF += gl5.a.b(40, gVar25);
            }
            g gVar26 = this.real_used_url;
            if (gVar26 != null && this.hasSetFields[41]) {
                iF += gl5.a.b(41, gVar26);
            }
            if (this.hasSetFields[42]) {
                iF += gl5.a.h(42, this.dns_cost_ms);
            }
            if (this.hasSetFields[43]) {
                iF += gl5.a.h(43, this.queue_wait_cost_ms);
            }
            if (this.hasSetFields[44]) {
                iF += gl5.a.h(44, this.connect_cost_ms);
            }
            if (this.hasSetFields[45]) {
                iF += gl5.a.h(45, this.response_wait_cost_ms);
            }
            if (this.hasSetFields[46]) {
                iF += gl5.a.h(46, this.response_all_cost_ms);
            }
            g gVar27 = this.client_ip;
            if (gVar27 != null && this.hasSetFields[47]) {
                iF += gl5.a.b(47, gVar27);
            }
            g gVar28 = this.server_ip;
            if (gVar28 != null && this.hasSetFields[48]) {
                iF += gl5.a.b(48, gVar28);
            }
            g gVar29 = this.xerrno;
            if (gVar29 != null && this.hasSetFields[49]) {
                iF += gl5.a.b(49, gVar29);
            }
            if (this.hasSetFields[50]) {
                iF += gl5.a.f(50, this.cseq_result);
            }
            if (this.hasSetFields[51]) {
                iF += gl5.a.a(51, this.crossNet);
            }
            if (this.hasSetFields[52]) {
                iF += gl5.a.a(52, this.private_protocol);
            }
            int iG = iF + gl5.a.g(53, 6, this.vUsedIp);
            if (this.hasSetFields[54]) {
                iG += gl5.a.f(54, this.last_svrport);
            }
            if (this.hasSetFields[55]) {
                iG += gl5.a.f(55, this.last_nettype);
            }
            if (this.hasSetFields[56]) {
                iG += gl5.a.a(56, this.is_resumed);
            }
            if (this.hasSetFields[57]) {
                iG += gl5.a.a(57, this.is_sns_image_protocol_available);
            }
            if (this.hasSetFields[58]) {
                iG += gl5.a.f(58, this.pic_index);
            }
            g gVar30 = this.pic_cache_path;
            if (gVar30 != null && this.hasSetFields[59]) {
                iG += gl5.a.b(59, gVar30);
            }
            g gVar31 = this.batch_pic_feedid;
            if (gVar31 != null && this.hasSetFields[60]) {
                iG += gl5.a.b(60, gVar31);
            }
            g gVar32 = this.batch_image_file_key;
            if (gVar32 != null && this.hasSetFields[61]) {
                iG += gl5.a.b(61, gVar32);
            }
            int iG2 = iG + gl5.a.g(62, 8, this.batch_image_need_retry);
            if (this.hasSetFields[63]) {
                iG2 += gl5.a.f(63, this.detail_error_type);
            }
            if (this.hasSetFields[64]) {
                iG2 += gl5.a.f(64, this.detail_error_code);
            }
            if (this.hasSetFields[65]) {
                iG2 += gl5.a.h(65, this.trywrite_bytes);
            }
            if (this.hasSetFields[66]) {
                iG2 += gl5.a.h(66, this.available_bytes);
            }
            if (this.hasSetFields[67]) {
                iG2 += gl5.a.h(67, this.current_filesize);
            }
            g gVar33 = this.detail_error_msg;
            if (gVar33 != null && this.hasSetFields[68]) {
                iG2 += gl5.a.b(68, gVar33);
            }
            if (this.hasSetFields[69]) {
                iG2 += gl5.a.f(69, this.transport_protocol);
            }
            if (this.hasSetFields[70]) {
                iG2 += gl5.a.f(70, this.transport_protocol_error);
            }
            if (this.hasSetFields[71]) {
                iG2 += gl5.a.a(71, this.from_cronet);
            }
            IlinkC2CCronetTaskResult ilinkC2CCronetTaskResult2 = this.cronet_task_result;
            if (ilinkC2CCronetTaskResult2 != null && this.hasSetFields[72]) {
                iG2 += gl5.a.i(72, ilinkC2CCronetTaskResult2.computeSize());
            }
            if (this.hasSetFields[73]) {
                iG2 += gl5.a.h(73, this.task_start_time);
            }
            if (this.hasSetFields[74]) {
                iG2 += gl5.a.f(74, this.backup_offset);
            }
            if (this.hasSetFields[75]) {
                iG2 += gl5.a.f(75, this.backup_length);
            }
            int iG3 = iG2 + gl5.a.g(76, 6, this.backup_listdata) + gl5.a.g(77, 8, this.backup_listmeta);
            IlinkC2CSNSVideoProfile ilinkC2CSNSVideoProfile2 = this.snsvideo_profile;
            if (ilinkC2CSNSVideoProfile2 != null && this.hasSetFields[78]) {
                iG3 += gl5.a.i(78, ilinkC2CSNSVideoProfile2.computeSize());
            }
            IlinkC2CVideoInfo ilinkC2CVideoInfo2 = this.sp_videoinfo;
            if (ilinkC2CVideoInfo2 != null && this.hasSetFields[79]) {
                iG3 += gl5.a.i(79, ilinkC2CVideoInfo2.computeSize());
            }
            if (this.hasSetFields[80]) {
                iG3 += gl5.a.h(80, this.trace_id);
            }
            g gVar34 = this.profile;
            return (gVar34 == null || !this.hasSetFields[81]) ? iG3 : iG3 + gl5.a.b(81, gVar34);
        }
        if (i16 == 2) {
            this.vUsedIp.clear();
            this.batch_image_need_retry.clear();
            this.backup_listdata.clear();
            this.backup_listmeta.clear();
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
                this.error_code = aVar3.h(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.filetype = aVar3.h(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.filekey = aVar3.k(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.arg_info = aVar3.d(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.file_size = aVar3.i(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.fileid = aVar3.d(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.transfor_msg = aVar3.d(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            case 8:
                this.trace_msg = aVar3.d(iIntValue);
                this.hasSetFields[8] = true;
                return 0;
            case 9:
                this.filemd5 = aVar3.d(iIntValue);
                this.hasSetFields[9] = true;
                return 0;
            case 10:
                this.video_format = aVar3.h(iIntValue);
                this.hasSetFields[10] = true;
                return 0;
            case 11:
                this.ori_video_format = aVar3.h(iIntValue);
                this.hasSetFields[11] = true;
                return 0;
            case 12:
                this.recved_video_format = aVar3.d(iIntValue);
                this.hasSetFields[12] = true;
                return 0;
            case 13:
                this.video_cdn_msg = aVar3.d(iIntValue);
                this.hasSetFields[13] = true;
                return 0;
            case 14:
                this.recvedBytes = aVar3.i(iIntValue);
                this.hasSetFields[14] = true;
                return 0;
            case 15:
                this.enQueueTime = aVar3.i(iIntValue);
                this.hasSetFields[15] = true;
                return 0;
            case 16:
                this.startTime = aVar3.i(iIntValue);
                this.hasSetFields[16] = true;
                return 0;
            case 17:
                this.endTime = aVar3.i(iIntValue);
                this.hasSetFields[17] = true;
                return 0;
            case 18:
                this.firstRequestCost = aVar3.i(iIntValue);
                this.hasSetFields[18] = true;
                return 0;
            case 19:
                this.firstRequestSize = aVar3.i(iIntValue);
                this.hasSetFields[19] = true;
                return 0;
            case 20:
                this.firstRequestDownloadSize = aVar3.i(iIntValue);
                this.hasSetFields[20] = true;
                return 0;
            case 21:
                this.firstRequestCompleted = aVar3.c(iIntValue);
                this.hasSetFields[21] = true;
                return 0;
            case 22:
                this.averageSpeed = aVar3.i(iIntValue);
                this.hasSetFields[22] = true;
                return 0;
            case 23:
                this.averageConnectCost = aVar3.i(iIntValue);
                this.hasSetFields[23] = true;
                return 0;
            case 24:
                this.firstConnectCost = aVar3.i(iIntValue);
                this.hasSetFields[24] = true;
                return 0;
            case 25:
                this.netConnectTimes = aVar3.h(iIntValue);
                this.hasSetFields[25] = true;
                return 0;
            case 26:
                this.averageRtt = aVar3.h(iIntValue);
                this.hasSetFields[26] = true;
                return 0;
            case 27:
                this.moovRequestTimes = aVar3.h(iIntValue);
                this.hasSetFields[27] = true;
                return 0;
            case 28:
                this.moovCost = aVar3.i(iIntValue);
                this.hasSetFields[28] = true;
                return 0;
            case 29:
                this.moovSize = aVar3.i(iIntValue);
                this.hasSetFields[29] = true;
                return 0;
            case 30:
                this.moovCompleted = aVar3.c(iIntValue);
                this.hasSetFields[30] = true;
                return 0;
            case 31:
                this.moovFailReason = aVar3.h(iIntValue);
                this.hasSetFields[31] = true;
                return 0;
            case 32:
                this.previousCompletedSize = aVar3.i(iIntValue);
                this.hasSetFields[32] = true;
                return 0;
            case 33:
                this.averageRequestSize = aVar3.i(iIntValue);
                this.hasSetFields[33] = true;
                return 0;
            case 34:
                this.averageRequestCost = aVar3.i(iIntValue);
                this.hasSetFields[34] = true;
                return 0;
            case 35:
                this.requestTotalCount = aVar3.h(iIntValue);
                this.hasSetFields[35] = true;
                return 0;
            case 36:
                this.requestCompletedCount = aVar3.h(iIntValue);
                this.hasSetFields[36] = true;
                return 0;
            case 37:
                this.requestTimeoutCount = aVar3.h(iIntValue);
                this.hasSetFields[37] = true;
                return 0;
            case 38:
                this.svrFallbackCount = aVar3.h(iIntValue);
                this.hasSetFields[38] = true;
                return 0;
            case 39:
                this.httpStatusCode = aVar3.h(iIntValue);
                this.hasSetFields[39] = true;
                return 0;
            case 40:
                this.httpResponseHeader = aVar3.d(iIntValue);
                this.hasSetFields[40] = true;
                return 0;
            case 41:
                this.real_used_url = aVar3.d(iIntValue);
                this.hasSetFields[41] = true;
                return 0;
            case 42:
                this.dns_cost_ms = aVar3.i(iIntValue);
                this.hasSetFields[42] = true;
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                this.queue_wait_cost_ms = aVar3.i(iIntValue);
                this.hasSetFields[43] = true;
                return 0;
            case 44:
                this.connect_cost_ms = aVar3.i(iIntValue);
                this.hasSetFields[44] = true;
                return 0;
            case 45:
                this.response_wait_cost_ms = aVar3.i(iIntValue);
                this.hasSetFields[45] = true;
                return 0;
            case 46:
                this.response_all_cost_ms = aVar3.i(iIntValue);
                this.hasSetFields[46] = true;
                return 0;
            case 47:
                this.client_ip = aVar3.d(iIntValue);
                this.hasSetFields[47] = true;
                return 0;
            case 48:
                this.server_ip = aVar3.d(iIntValue);
                this.hasSetFields[48] = true;
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                this.xerrno = aVar3.d(iIntValue);
                this.hasSetFields[49] = true;
                return 0;
            case 50:
                this.cseq_result = aVar3.h(iIntValue);
                this.hasSetFields[50] = true;
                return 0;
            case 51:
                this.crossNet = aVar3.c(iIntValue);
                this.hasSetFields[51] = true;
                return 0;
            case 52:
                this.private_protocol = aVar3.c(iIntValue);
                this.hasSetFields[52] = true;
                return 0;
            case 53:
                this.vUsedIp.add(aVar3.d(iIntValue));
                this.hasSetFields[53] = true;
                return 0;
            case 54:
                this.last_svrport = aVar3.h(iIntValue);
                this.hasSetFields[54] = true;
                return 0;
            case 55:
                this.last_nettype = aVar3.h(iIntValue);
                this.hasSetFields[55] = true;
                return 0;
            case 56:
                this.is_resumed = aVar3.c(iIntValue);
                this.hasSetFields[56] = true;
                return 0;
            case s1.CTRL_INDEX /* 57 */:
                this.is_sns_image_protocol_available = aVar3.c(iIntValue);
                this.hasSetFields[57] = true;
                return 0;
            case 58:
                this.pic_index = aVar3.h(iIntValue);
                this.hasSetFields[58] = true;
                return 0;
            case a9.CTRL_INDEX /* 59 */:
                this.pic_cache_path = aVar3.d(iIntValue);
                this.hasSetFields[59] = true;
                return 0;
            case 60:
                this.batch_pic_feedid = aVar3.d(iIntValue);
                this.hasSetFields[60] = true;
                return 0;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                this.batch_image_file_key = aVar3.d(iIntValue);
                this.hasSetFields[61] = true;
                return 0;
            case 62:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    IlinkC2CBatchSnsReqImageData ilinkC2CBatchSnsReqImageData = new IlinkC2CBatchSnsReqImageData();
                    if (bArr != null && bArr.length > 0) {
                        ilinkC2CBatchSnsReqImageData.parseFrom(bArr);
                    }
                    this.batch_image_need_retry.add(ilinkC2CBatchSnsReqImageData);
                }
                this.hasSetFields[62] = true;
                return 0;
            case 63:
                this.detail_error_type = aVar3.h(iIntValue);
                this.hasSetFields[63] = true;
                return 0;
            case 64:
                this.detail_error_code = aVar3.h(iIntValue);
                this.hasSetFields[64] = true;
                return 0;
            case 65:
                this.trywrite_bytes = aVar3.i(iIntValue);
                this.hasSetFields[65] = true;
                return 0;
            case 66:
                this.available_bytes = aVar3.i(iIntValue);
                this.hasSetFields[66] = true;
                return 0;
            case 67:
                this.current_filesize = aVar3.i(iIntValue);
                this.hasSetFields[67] = true;
                return 0;
            case 68:
                this.detail_error_msg = aVar3.d(iIntValue);
                this.hasSetFields[68] = true;
                return 0;
            case 69:
                this.transport_protocol = aVar3.h(iIntValue);
                this.hasSetFields[69] = true;
                return 0;
            case 70:
                this.transport_protocol_error = aVar3.h(iIntValue);
                this.hasSetFields[70] = true;
                return 0;
            case 71:
                this.from_cronet = aVar3.c(iIntValue);
                this.hasSetFields[71] = true;
                return 0;
            case 72:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    IlinkC2CCronetTaskResult ilinkC2CCronetTaskResult3 = new IlinkC2CCronetTaskResult();
                    if (bArr2 != null && bArr2.length > 0) {
                        ilinkC2CCronetTaskResult3.parseFrom(bArr2);
                    }
                    this.cronet_task_result = ilinkC2CCronetTaskResult3;
                }
                this.hasSetFields[72] = true;
                return 0;
            case h.CTRL_INDEX /* 73 */:
                this.task_start_time = aVar3.i(iIntValue);
                this.hasSetFields[73] = true;
                return 0;
            case 74:
                this.backup_offset = aVar3.h(iIntValue);
                this.hasSetFields[74] = true;
                return 0;
            case 75:
                this.backup_length = aVar3.h(iIntValue);
                this.hasSetFields[75] = true;
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
                this.backup_listdata.add(aVar3.d(iIntValue));
                this.hasSetFields[76] = true;
                return 0;
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    IlinkC2CTlvMeta ilinkC2CTlvMeta = new IlinkC2CTlvMeta();
                    if (bArr3 != null && bArr3.length > 0) {
                        ilinkC2CTlvMeta.parseFrom(bArr3);
                    }
                    this.backup_listmeta.add(ilinkC2CTlvMeta);
                }
                this.hasSetFields[77] = true;
                return 0;
            case u.CTRL_INDEX /* 78 */:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    IlinkC2CSNSVideoProfile ilinkC2CSNSVideoProfile3 = new IlinkC2CSNSVideoProfile();
                    if (bArr4 != null && bArr4.length > 0) {
                        ilinkC2CSNSVideoProfile3.parseFrom(bArr4);
                    }
                    this.snsvideo_profile = ilinkC2CSNSVideoProfile3;
                }
                this.hasSetFields[78] = true;
                return 0;
            case 79:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    IlinkC2CVideoInfo ilinkC2CVideoInfo3 = new IlinkC2CVideoInfo();
                    if (bArr5 != null && bArr5.length > 0) {
                        ilinkC2CVideoInfo3.parseFrom(bArr5);
                    }
                    this.sp_videoinfo = ilinkC2CVideoInfo3;
                }
                this.hasSetFields[79] = true;
                return 0;
            case 80:
                this.trace_id = aVar3.i(iIntValue);
                this.hasSetFields[80] = true;
                return 0;
            case 81:
                this.profile = aVar3.d(iIntValue);
                this.hasSetFields[81] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkC2CDownloadOriginResult setArgInfo(g gVar) {
        this.arg_info = gVar;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setAvailableBytes(long j16) {
        this.available_bytes = j16;
        this.hasSetFields[66] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setAverageConnectCost(long j16) {
        this.averageConnectCost = j16;
        this.hasSetFields[23] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setAverageRequestCost(long j16) {
        this.averageRequestCost = j16;
        this.hasSetFields[34] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setAverageRequestSize(long j16) {
        this.averageRequestSize = j16;
        this.hasSetFields[33] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setAverageRtt(int i16) {
        this.averageRtt = i16;
        this.hasSetFields[26] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setAverageSpeed(long j16) {
        this.averageSpeed = j16;
        this.hasSetFields[22] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setBackupLength(int i16) {
        this.backup_length = i16;
        this.hasSetFields[75] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setBackupListdata(LinkedList<g> linkedList) {
        this.backup_listdata = linkedList;
        this.hasSetFields[76] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setBackupListmeta(LinkedList<IlinkC2CTlvMeta> linkedList) {
        this.backup_listmeta = linkedList;
        this.hasSetFields[77] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setBackupOffset(int i16) {
        this.backup_offset = i16;
        this.hasSetFields[74] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setBatchImageFileKey(g gVar) {
        this.batch_image_file_key = gVar;
        this.hasSetFields[61] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setBatchImageNeedRetry(LinkedList<IlinkC2CBatchSnsReqImageData> linkedList) {
        this.batch_image_need_retry = linkedList;
        this.hasSetFields[62] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setBatchPicFeedid(g gVar) {
        this.batch_pic_feedid = gVar;
        this.hasSetFields[60] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setClientIp(g gVar) {
        this.client_ip = gVar;
        this.hasSetFields[47] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setConnectCostMs(long j16) {
        this.connect_cost_ms = j16;
        this.hasSetFields[44] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setCronetTaskResult(IlinkC2CCronetTaskResult ilinkC2CCronetTaskResult) {
        this.cronet_task_result = ilinkC2CCronetTaskResult;
        this.hasSetFields[72] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setCrossNet(boolean z16) {
        this.crossNet = z16;
        this.hasSetFields[51] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setCseqResult(int i16) {
        this.cseq_result = i16;
        this.hasSetFields[50] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setCurrentFilesize(long j16) {
        this.current_filesize = j16;
        this.hasSetFields[67] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setDetailErrorCode(int i16) {
        this.detail_error_code = i16;
        this.hasSetFields[64] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setDetailErrorMsg(g gVar) {
        this.detail_error_msg = gVar;
        this.hasSetFields[68] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setDetailErrorType(int i16) {
        this.detail_error_type = i16;
        this.hasSetFields[63] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setDnsCostMs(long j16) {
        this.dns_cost_ms = j16;
        this.hasSetFields[42] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setEnQueueTime(long j16) {
        this.enQueueTime = j16;
        this.hasSetFields[15] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setEndTime(long j16) {
        this.endTime = j16;
        this.hasSetFields[17] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setErrorCode(int i16) {
        this.error_code = i16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setFileSize(long j16) {
        this.file_size = j16;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setFileid(g gVar) {
        this.fileid = gVar;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setFilekey(String str) {
        this.filekey = str;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setFilemd5(g gVar) {
        this.filemd5 = gVar;
        this.hasSetFields[9] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setFiletype(int i16) {
        this.filetype = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setFirstConnectCost(long j16) {
        this.firstConnectCost = j16;
        this.hasSetFields[24] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setFirstRequestCompleted(boolean z16) {
        this.firstRequestCompleted = z16;
        this.hasSetFields[21] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setFirstRequestCost(long j16) {
        this.firstRequestCost = j16;
        this.hasSetFields[18] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setFirstRequestDownloadSize(long j16) {
        this.firstRequestDownloadSize = j16;
        this.hasSetFields[20] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setFirstRequestSize(long j16) {
        this.firstRequestSize = j16;
        this.hasSetFields[19] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setFromCronet(boolean z16) {
        this.from_cronet = z16;
        this.hasSetFields[71] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setHttpResponseHeader(g gVar) {
        this.httpResponseHeader = gVar;
        this.hasSetFields[40] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setHttpStatusCode(int i16) {
        this.httpStatusCode = i16;
        this.hasSetFields[39] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setIsResumed(boolean z16) {
        this.is_resumed = z16;
        this.hasSetFields[56] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setIsSnsImageProtocolAvailable(boolean z16) {
        this.is_sns_image_protocol_available = z16;
        this.hasSetFields[57] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setLastNettype(int i16) {
        this.last_nettype = i16;
        this.hasSetFields[55] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setLastSvrport(int i16) {
        this.last_svrport = i16;
        this.hasSetFields[54] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setMoovCompleted(boolean z16) {
        this.moovCompleted = z16;
        this.hasSetFields[30] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setMoovCost(long j16) {
        this.moovCost = j16;
        this.hasSetFields[28] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setMoovFailReason(int i16) {
        this.moovFailReason = i16;
        this.hasSetFields[31] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setMoovRequestTimes(int i16) {
        this.moovRequestTimes = i16;
        this.hasSetFields[27] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setMoovSize(long j16) {
        this.moovSize = j16;
        this.hasSetFields[29] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setNetConnectTimes(int i16) {
        this.netConnectTimes = i16;
        this.hasSetFields[25] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setOriVideoFormat(int i16) {
        this.ori_video_format = i16;
        this.hasSetFields[11] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setPicCachePath(g gVar) {
        this.pic_cache_path = gVar;
        this.hasSetFields[59] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setPicIndex(int i16) {
        this.pic_index = i16;
        this.hasSetFields[58] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setPreviousCompletedSize(long j16) {
        this.previousCompletedSize = j16;
        this.hasSetFields[32] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setPrivateProtocol(boolean z16) {
        this.private_protocol = z16;
        this.hasSetFields[52] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setProfile(g gVar) {
        this.profile = gVar;
        this.hasSetFields[81] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setQueueWaitCostMs(long j16) {
        this.queue_wait_cost_ms = j16;
        this.hasSetFields[43] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setRealUsedUrl(g gVar) {
        this.real_used_url = gVar;
        this.hasSetFields[41] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setRecvedBytes(long j16) {
        this.recvedBytes = j16;
        this.hasSetFields[14] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setRecvedVideoFormat(g gVar) {
        this.recved_video_format = gVar;
        this.hasSetFields[12] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setRequestCompletedCount(int i16) {
        this.requestCompletedCount = i16;
        this.hasSetFields[36] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setRequestTimeoutCount(int i16) {
        this.requestTimeoutCount = i16;
        this.hasSetFields[37] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setRequestTotalCount(int i16) {
        this.requestTotalCount = i16;
        this.hasSetFields[35] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setResponseAllCostMs(long j16) {
        this.response_all_cost_ms = j16;
        this.hasSetFields[46] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setResponseWaitCostMs(long j16) {
        this.response_wait_cost_ms = j16;
        this.hasSetFields[45] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setServerIp(g gVar) {
        this.server_ip = gVar;
        this.hasSetFields[48] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setSnsvideoProfile(IlinkC2CSNSVideoProfile ilinkC2CSNSVideoProfile) {
        this.snsvideo_profile = ilinkC2CSNSVideoProfile;
        this.hasSetFields[78] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setSpVideoinfo(IlinkC2CVideoInfo ilinkC2CVideoInfo) {
        this.sp_videoinfo = ilinkC2CVideoInfo;
        this.hasSetFields[79] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setStartTime(long j16) {
        this.startTime = j16;
        this.hasSetFields[16] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setSvrFallbackCount(int i16) {
        this.svrFallbackCount = i16;
        this.hasSetFields[38] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setTaskStartTime(long j16) {
        this.task_start_time = j16;
        this.hasSetFields[73] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setTraceId(long j16) {
        this.trace_id = j16;
        this.hasSetFields[80] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setTraceMsg(g gVar) {
        this.trace_msg = gVar;
        this.hasSetFields[8] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setTransforMsg(g gVar) {
        this.transfor_msg = gVar;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setTransportProtocol(int i16) {
        this.transport_protocol = i16;
        this.hasSetFields[69] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setTransportProtocolError(int i16) {
        this.transport_protocol_error = i16;
        this.hasSetFields[70] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setTrywriteBytes(long j16) {
        this.trywrite_bytes = j16;
        this.hasSetFields[65] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setVUsedIp(LinkedList<g> linkedList) {
        this.vUsedIp = linkedList;
        this.hasSetFields[53] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setVideoCdnMsg(g gVar) {
        this.video_cdn_msg = gVar;
        this.hasSetFields[13] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setVideoFormat(int i16) {
        this.video_format = i16;
        this.hasSetFields[10] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult setXerrno(g gVar) {
        this.xerrno = gVar;
        this.hasSetFields[49] = true;
        return this;
    }

    public IlinkC2CDownloadOriginResult mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkC2CDownloadOriginResult parseFrom(byte[] bArr) {
        return (IlinkC2CDownloadOriginResult) super.parseFrom(bArr);
    }
}
