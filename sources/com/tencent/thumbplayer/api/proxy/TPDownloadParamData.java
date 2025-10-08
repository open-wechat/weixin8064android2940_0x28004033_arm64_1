package com.tencent.thumbplayer.api.proxy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes15.dex */
public class TPDownloadParamData {
    public String audioTrackKeyId;
    private String[] bakUrl;
    private int bandwidthLevel;
    private String base;
    private int clipCount;
    private int clipNo;
    private String currentFormat;
    private int currentFormatID;
    private String decKey;
    private List<Map<String, String>> defInfoList;
    private int dlType;
    private String downloadFileID;
    private int endTimeMS;
    private int expectDelay;
    private Map<String, String> extInfoMap;
    private boolean extraParam;
    private long fileDuration;
    private String fileMD5;
    private long fileSize;
    public String flowId;
    private Map<String, Integer> formatInfo;
    private int fp2p;
    private List<Map<String, String>> headersList;
    private boolean isCacheCopyFirst;
    private boolean isCharge;
    private boolean isNeedFlowControl;
    private boolean isOffline;
    private String linkVid;
    private String m3u8;
    private boolean needEncryptCache;
    private String nonce;
    private String pcdnChargeId;
    private ArrayList<String> pcdnUrlList;
    private ArrayList<Integer> pcdnVtList;
    private String playDefinition;
    private long preloadDuration;
    private long preloadHttpStartTimeMs;
    private long preloadSize;
    private String randoms;
    private String savePath;
    private String sceneId;
    private List<Map<String, String>> secondaryM3u8List;
    private int starTimeMS;
    private int taskType;
    private int testid;

    /* renamed from: tm, reason: collision with root package name */
    private long f202153tm;
    public String url;
    private ArrayList<Map<String, String>> urlCdnidHttpHeaderList;
    private ArrayList<String> urlCdnidList;
    private ArrayList<String> urlCookieList;
    private int urlExpireTime;
    private ArrayList<String> urlHostList;
    private String vid;

    public TPDownloadParamData() {
        this.clipCount = 1;
        this.clipNo = 1;
        this.fp2p = 1;
        this.isOffline = false;
        this.preloadHttpStartTimeMs = -1L;
        this.isCacheCopyFirst = false;
        this.isNeedFlowControl = false;
    }

    public String getAudioTrackKeyId() {
        return this.audioTrackKeyId;
    }

    public String[] getBakUrl() {
        return this.bakUrl;
    }

    public int getBandwidthLevel() {
        return this.bandwidthLevel;
    }

    public String getBase() {
        return this.base;
    }

    public int getClipCount() {
        return this.clipCount;
    }

    public int getClipNo() {
        return this.clipNo;
    }

    public String getCurrentFormat() {
        return this.currentFormat;
    }

    public int getCurrentFormatID() {
        return this.currentFormatID;
    }

    public String getDecKey() {
        return this.decKey;
    }

    public List<Map<String, String>> getDefInfoList() {
        return this.defInfoList;
    }

    public int getDlType() {
        return this.dlType;
    }

    public String getDownloadFileID() {
        return this.downloadFileID;
    }

    public int getEndTimeMS() {
        return this.endTimeMS;
    }

    public int getExceptDelay() {
        return this.expectDelay;
    }

    public Map<String, String> getExtInfoMap() {
        return this.extInfoMap;
    }

    public long getFileDuration() {
        return this.fileDuration;
    }

    public String getFileMD5() {
        return this.fileMD5;
    }

    public long getFileSize() {
        return this.fileSize;
    }

    public String getFlowId() {
        return this.flowId;
    }

    public Map<String, Integer> getFormatInfo() {
        return this.formatInfo;
    }

    public int getFp2p() {
        return this.fp2p;
    }

    public List<Map<String, String>> getHeadersList() {
        return this.headersList;
    }

    public String getLinkVid() {
        return this.linkVid;
    }

    public String getM3u8() {
        return this.m3u8;
    }

    public String getNonce() {
        return this.nonce;
    }

    public String getPcdnChargeId() {
        return this.pcdnChargeId;
    }

    public ArrayList<String> getPcdnUrlList() {
        return this.pcdnUrlList;
    }

    public ArrayList<Integer> getPcdnVtList() {
        return this.pcdnVtList;
    }

    public String getPlayDefinition() {
        return this.playDefinition;
    }

    public long getPreloadDuration() {
        return this.preloadDuration;
    }

    public long getPreloadHttpStartTimeMs() {
        return this.preloadHttpStartTimeMs;
    }

    public long getPreloadSize() {
        return this.preloadSize;
    }

    public String getRandoms() {
        return this.randoms;
    }

    public String getSavePath() {
        return this.savePath;
    }

    public String getSceneId() {
        return this.sceneId;
    }

    public List<Map<String, String>> getSecondaryM3u8List() {
        return this.secondaryM3u8List;
    }

    public int getStarTimeMS() {
        return this.starTimeMS;
    }

    public int getTaskType() {
        return this.taskType;
    }

    public int getTestid() {
        return this.testid;
    }

    public long getTm() {
        return this.f202153tm;
    }

    public String getUrl() {
        return this.url;
    }

    public ArrayList<Map<String, String>> getUrlCdnidHttpHeaderList() {
        return this.urlCdnidHttpHeaderList;
    }

    public ArrayList<String> getUrlCdnidList() {
        return this.urlCdnidList;
    }

    public ArrayList<String> getUrlCookieList() {
        return this.urlCookieList;
    }

    public int getUrlExpireTime() {
        return this.urlExpireTime;
    }

    public ArrayList<String> getUrlHostList() {
        return this.urlHostList;
    }

    public String getVid() {
        return this.vid;
    }

    public boolean isCacheCopyFirst() {
        return this.isCacheCopyFirst;
    }

    public boolean isCharge() {
        return this.isCharge;
    }

    public boolean isExtraParam() {
        return this.extraParam;
    }

    public boolean isNeedEncryptCache() {
        return this.needEncryptCache;
    }

    public boolean isNeedFlowControl() {
        return this.isNeedFlowControl;
    }

    public boolean isOffline() {
        return this.isOffline;
    }

    public void setAudioTrackKeyId(String str) {
        this.audioTrackKeyId = str;
    }

    public void setBakUrl(String[] strArr) {
        this.bakUrl = strArr;
    }

    public void setBandwidthLevel(int i16) {
        this.bandwidthLevel = i16;
    }

    public void setBase(String str) {
        this.base = str;
    }

    public void setCacheCopyFirst(boolean z16) {
        this.isCacheCopyFirst = z16;
    }

    public void setCharge(boolean z16) {
        this.isCharge = z16;
    }

    public void setClipCount(int i16) {
        this.clipCount = i16;
    }

    public void setClipNo(int i16) {
        this.clipNo = i16;
    }

    public void setCurrentFormat(String str) {
        this.currentFormat = str;
    }

    public void setCurrentFormatID(int i16) {
        this.currentFormatID = i16;
    }

    public void setDecKey(String str) {
        this.decKey = str;
    }

    public void setDefInfoList(List<Map<String, String>> list) {
        this.defInfoList = list;
    }

    public void setDlType(int i16) {
        this.dlType = i16;
    }

    public void setDownloadFileID(String str) {
        this.downloadFileID = str;
    }

    public void setEndTimeMS(int i16) {
        this.endTimeMS = i16;
    }

    public void setExpectDelay(int i16) {
        this.expectDelay = i16;
    }

    public void setExtInfoMap(Map<String, String> map) {
        this.extInfoMap = map;
    }

    public void setExtraParam(boolean z16) {
        this.extraParam = z16;
    }

    public void setFileDuration(long j16) {
        this.fileDuration = j16;
    }

    public void setFileMD5(String str) {
        this.fileMD5 = str;
    }

    public void setFileSize(long j16) {
        this.fileSize = j16;
    }

    public void setFlowId(String str) {
        this.flowId = str;
    }

    public void setFormatInfo(Map<String, Integer> map) {
        this.formatInfo = map;
    }

    public void setFp2p(int i16) {
        this.fp2p = i16;
    }

    public void setHeadersList(List<Map<String, String>> list) {
        this.headersList = list;
    }

    public void setLinkVid(String str) {
        this.linkVid = str;
    }

    public void setM3u8(String str) {
        this.m3u8 = str;
    }

    public void setNeedEncryptCache(boolean z16) {
        this.needEncryptCache = z16;
    }

    public void setNeedFlowControl(boolean z16) {
        this.isNeedFlowControl = z16;
    }

    public void setNonce(String str) {
        this.nonce = str;
    }

    public void setOffline(boolean z16) {
        this.isOffline = z16;
    }

    public void setPcdnChargeId(String str) {
        this.pcdnChargeId = str;
    }

    public void setPcdnUrlList(ArrayList<String> arrayList) {
        this.pcdnUrlList = arrayList;
    }

    public void setPcdnVtList(ArrayList<Integer> arrayList) {
        this.pcdnVtList = arrayList;
    }

    public void setPlayDefinition(String str) {
        this.playDefinition = str;
    }

    public void setPreloadDuration(long j16) {
        this.preloadDuration = j16;
    }

    public void setPreloadHttpStartTimeMs(long j16) {
        this.preloadHttpStartTimeMs = j16;
    }

    public void setPreloadSize(long j16) {
        this.preloadSize = j16;
    }

    public void setRandoms(String str) {
        this.randoms = str;
    }

    public void setSavePath(String str) {
        this.savePath = str;
    }

    public void setSceneId(String str) {
        this.sceneId = str;
    }

    public void setSecondaryM3u8List(List<Map<String, String>> list) {
        this.secondaryM3u8List = list;
    }

    public void setStarTimeMS(int i16) {
        this.starTimeMS = i16;
    }

    public void setTaskType(int i16) {
        this.taskType = i16;
    }

    public void setTestid(int i16) {
        this.testid = i16;
    }

    public void setTm(long j16) {
        this.f202153tm = j16;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUrlCdnidList(ArrayList<String> arrayList) {
        this.urlCdnidList = arrayList;
    }

    public void setUrlCookieList(ArrayList<String> arrayList) {
        this.urlCookieList = arrayList;
    }

    public void setUrlExpireTime(int i16) {
        this.urlExpireTime = i16;
    }

    public void setUrlHostList(ArrayList<String> arrayList) {
        this.urlHostList = arrayList;
    }

    public void setVid(String str) {
        this.vid = str;
    }

    public void setUrlCdnidList(ArrayList<String> arrayList, ArrayList<Map<String, String>> arrayList2) {
        this.urlCdnidList = arrayList;
        this.urlCdnidHttpHeaderList = arrayList2;
    }

    public TPDownloadParamData(int i16) {
        this(null, i16);
    }

    public TPDownloadParamData(String str) {
        this(str, 0);
    }

    public TPDownloadParamData(String str, int i16) {
        this.clipCount = 1;
        this.clipNo = 1;
        this.fp2p = 1;
        this.isOffline = false;
        this.preloadHttpStartTimeMs = -1L;
        this.isCacheCopyFirst = false;
        this.isNeedFlowControl = false;
        this.downloadFileID = str;
        this.dlType = i16;
    }
}
