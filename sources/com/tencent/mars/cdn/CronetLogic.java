package com.tencent.mars.cdn;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mars.comm.MultiNetLinkWaysUtil;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ql3.f;

/* loaded from: classes8.dex */
public class CronetLogic {
    private static final String TAG = "mars::CronetLogic";
    private static List<CronetTaskNetworkStateCallback> cronetTaskNetworkStateCallbackList = new ArrayList();
    private static IGetHostIps getHostImpl;
    private static CronetDnsCallback simpleDnsCallback;
    private static boolean useHttpdns;

    public static class ChunkedData {
        public byte[] data = null;
    }

    /* loaded from: classes6.dex */
    public interface CronetDnsCallback {
        String[] dns(String str);
    }

    /* loaded from: classes6.dex */
    public static class CronetDnsType {
        public static final int BACKUP_DNS = 4;
        public static final int CELLULAR_DNS = 5;
        public static final int DEFAULT = 0;
        public static final int HTTP_DNS = 3;
        public static final int NEW_DNS = 2;
        public static final int SIMPLE_DNS = 1;
    }

    public static class CronetDownloadProgress {
        public long totalByte = 0;
        public long currentWriteByte = 0;
    }

    public static class CronetHttpsCreateResult {
        public int createRet = 0;
        public String taskId = "";
    }

    public static class CronetRequestParams {
        public String url = "";
        public String taskId = "";
        public String header = "";
        public byte[] bodyData = null;
        public String method = "";
        public String savePath = "";
        public boolean needWriteLocal = false;
        public boolean followRedirect = false;
        public int maxRedirectCount = 2;
        public int taskType = 0;
        public boolean useMemoryCache = false;
        public boolean needGenerateId = true;
        public DefaultHttpTaskParams defaultHttpTaskParams = null;
        public HeaderMap[] headers = null;
        public boolean useHttp2 = false;
        public boolean useQuic = false;
        public boolean enableBrotli = false;
        public HostIPHint hostIPHint = null;
        public int dnsType = 0;
        public boolean forbidSocketReuse = false;
        public boolean miniPrograms = false;
        public boolean forceBindMobileNetwork = false;
        public boolean preferMobileBecauseWifiIsWeak = false;
        public UploadParams uploadParams = null;
        public int maxRetryCount = 1;
        public boolean downloadResumption = false;
        public boolean enableVerifyHeader = false;
        public boolean enableUseZstdDecompress = false;

        public static class CronetTaskType {
            public static final int CUSTOM_FILE_DOWNLOAD = 9;
            public static final int DEFAULT_HTTP_REQUEST = 8;
            public static final int HTTP2_DOWNLOAD = 4;
            public static final int HTTP2_REQUEST = 3;
            public static final int HTTP_CHUNK_REQUEST = 10;
            public static final int HTTP_DOWNLOAD = 2;
            public static final int HTTP_REQUEST = 1;
            public static final int HTTP_UPLOAD = 7;
            public static final int NONE = 0;
            public static final int QUIC_DOWNLOAD = 6;
            public static final int QUIC_REQUEST = 5;
        }

        public void makeRequestHeader(Map<String, String> map) {
            if (map == null || !map.isEmpty()) {
                int size = map.size();
                this.headers = new HeaderMap[size];
                int i16 = 0;
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    HeaderMap headerMap = new HeaderMap();
                    headerMap.key = entry.getKey();
                    headerMap.value = entry.getValue();
                    this.headers[i16] = headerMap;
                    i16++;
                    if (i16 > size) {
                        return;
                    }
                }
            }
        }
    }

    public interface CronetTaskCallback {
        void onCronetReceiveChunkedData(ChunkedData chunkedData, long j16);

        int onCronetReceiveHeader(ResponseHeader responseHeader, int i16, String str);

        void onCronetReceiveUploadProgress(long j16, long j17);

        void onCronetTaskCompleted(String str, CronetTaskResult cronetTaskResult, String str2);

        void onDownloadProgressChanged(String str, CronetDownloadProgress cronetDownloadProgress);
    }

    public interface CronetTaskNetworkStateCallback {
        void onNetWeakChange(boolean z16);
    }

    public static class CronetTaskResult {
        public WebPageProfile webPageProfile;
        public byte[] data = null;
        public int statusCode = 0;
        public String rawHeader = "";
        public String newLocation = "";
        public String statusText = "";
        public long totalReceiveByte = 0;
        public long totalWriteByte = 0;
        public String originTaskId = "";
        public String errorMsg = "";
        public int errorCode = 0;
        public int quicErrorCode = 0;
        public HeaderMap[] headers = null;
        public int cronetErrorCode = 0;
        public long totalSendByte = 0;
        public boolean useQuic = false;
        public boolean useHttp2 = false;
        public int dnsType = 0;

        public String getDataString() {
            try {
                return new String(this.data, rv.f32703b);
            } catch (Exception unused) {
                return "";
            }
        }

        public Map<String, String> getHeaderMap() {
            String str;
            IdentityHashMap identityHashMap = new IdentityHashMap();
            HeaderMap[] headerMapArr = this.headers;
            if (headerMapArr != null) {
                for (HeaderMap headerMap : headerMapArr) {
                    if (headerMap != null && (str = headerMap.key) != null && headerMap.value != null) {
                        identityHashMap.put(new String(str), headerMap.value);
                    }
                }
            }
            return identityHashMap;
        }

        public Map<String, List<String>> getHeaderMapList() {
            HashMap map = new HashMap();
            for (Map.Entry<String, String> entry : getHeaderMap().entrySet()) {
                String key = entry.getKey();
                if (key != null && !key.isEmpty()) {
                    String value = entry.getValue();
                    List arrayList = (List) map.get(key);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(value);
                    map.put(key, arrayList);
                }
            }
            return map;
        }
    }

    public static class DefaultHttpTaskParams {
        public int reportId = 0;
    }

    public static class HeaderMap {
        public String key = "";
        public String value = "";
    }

    public static class HostIPHint {
        public HostIpMap[] hostMap;
    }

    public static class HostIpMap {
        public String host;

        /* renamed from: ip, reason: collision with root package name */
        public String f33940ip;
        public int port;
    }

    public interface IGetHostIps {
        String[] getNewDnsIps(String str);
    }

    public static class QuicForceHost {
        public String host;
        public int port;
    }

    public static class QuicHostMap {
        public String host;

        /* renamed from: ip, reason: collision with root package name */
        public String f33941ip;
        public int port;
    }

    /* loaded from: classes6.dex */
    public static class QuicTaskParams {
        public QuicForceHost[] quicForceHosts;
        public QuicHostMap[] quicHostMaps;
    }

    public static class ResponseHeader {
        public HeaderMap[] headers = null;
    }

    public static class UploadParams {
        public byte[] endData;
        public String filePath;
        public byte[] formData;
        public long uploadOffset = 0;
        public long uploadRange = 0;
        public boolean vfsPath = false;
        public int reportId = 0;
    }

    public static class WebPageProfile {
        public long SSLconnectionEnd;
        public long SSLconnectionStart;
        public long connectEnd;
        public long connectStart;
        public long domainLookUpEnd;
        public long domainLookUpStart;
        public int downstreamThroughputKbpsEstimate;
        public long fetchStart;
        public int httpRttEstimate;
        public int networkTypeEstimate;
        public int port;
        public long receivedBytedCount;
        public long redirectEnd;
        public long redirectStart;
        public long requestEnd;
        public long requestStart;
        public long responseEnd;
        public long responseStart;
        public int rtt;
        public long sendBytesCount;
        public boolean socketReused;
        public int statusCode;
        public int throughputKbps;
        public int transportRttEstimate;
        public String protocol = "";
        public String peerIP = "";

        public String toString() {
            return "WebPageProfile{redirectStart=" + this.redirectStart + ", redirectEnd=" + this.redirectEnd + ", fetchStart=" + this.fetchStart + ", domainLookUpStart=" + this.domainLookUpStart + ", domainLookUpEnd=" + this.domainLookUpEnd + ", connectStart=" + this.connectStart + ", connectEnd=" + this.connectEnd + ", SSLconnectionStart=" + this.SSLconnectionStart + ", SSLconnectionEnd=" + this.SSLconnectionEnd + ", requestStart=" + this.requestStart + ", requestEnd=" + this.requestEnd + ", responseStart=" + this.responseStart + ", responseEnd=" + this.responseEnd + ", protocol='" + this.protocol + "', rtt=" + this.rtt + ", statusCode=" + this.statusCode + ", networkTypeEstimate=" + this.networkTypeEstimate + ", httpRttEstimate=" + this.httpRttEstimate + ", transportRttEstimate=" + this.transportRttEstimate + ", downstreamThroughputKbpsEstimate=" + this.downstreamThroughputKbpsEstimate + ", throughputKbps=" + this.throughputKbps + ", peerIP='" + this.peerIP + "', port=" + this.port + ", socketReused=" + this.socketReused + ", sendBytesCount=" + this.sendBytesCount + ", receivedBytedCount=" + this.receivedBytedCount + '}';
        }
    }

    public static void addCronetTaskNetworkStateCallback(CronetTaskNetworkStateCallback cronetTaskNetworkStateCallback) {
        cronetTaskNetworkStateCallbackList.add(cronetTaskNetworkStateCallback);
    }

    public static int bindSocketToCellular(int i16) {
        m2.j(TAG, "bindSocketToCellular, fd:" + i16, null);
        return MultiNetLinkWaysUtil.INSTANCE.instance().bindSocketToMobile(i16, a3.f181960a) ? 1 : 0;
    }

    public static native void cancelCronetTask(String str);

    public static String cellularDns(String str) {
        m2.j(TAG, "cellularDns host:" + str, null);
        return MultiNetLinkWaysUtil.INSTANCE.instance().resolveHostByCellular(str, a3.f181960a);
    }

    public static Map<String, List<String>> getHeaderList(ResponseHeader responseHeader) {
        HashMap map = new HashMap();
        for (Map.Entry<String, String> entry : getHeaderMap(responseHeader).entrySet()) {
            String key = entry.getKey();
            if (key != null && !key.isEmpty()) {
                String value = entry.getValue();
                List arrayList = (List) map.get(key);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(value);
                map.put(key, arrayList);
            }
        }
        return map;
    }

    public static Map<String, String> getHeaderMap(ResponseHeader responseHeader) {
        HeaderMap[] headerMapArr;
        String str;
        IdentityHashMap identityHashMap = new IdentityHashMap();
        if (responseHeader != null && (headerMapArr = responseHeader.headers) != null) {
            for (HeaderMap headerMap : headerMapArr) {
                if (headerMap != null && (str = headerMap.key) != null && headerMap.value != null) {
                    identityHashMap.put(new String(str), headerMap.value);
                }
            }
        }
        return identityHashMap;
    }

    public static String getSystemProperty(String str) {
        return System.getProperty(str);
    }

    public static boolean getUseHttpdns() {
        return useHttpdns;
    }

    public static String[] newDns(String str) {
        IGetHostIps iGetHostIps = getHostImpl;
        if (iGetHostIps != null) {
            return iGetHostIps.getNewDnsIps(str);
        }
        m2.s(TAG, "null", null);
        return null;
    }

    public static void notifyCronetWeaknet(boolean z16) {
        m2.j(TAG, "receive weaknet notify " + (z16 ? 1 : 0), null);
        List<CronetTaskNetworkStateCallback> list = cronetTaskNetworkStateCallbackList;
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<CronetTaskNetworkStateCallback> it = cronetTaskNetworkStateCallbackList.iterator();
        while (it.hasNext()) {
            it.next().onNetWeakChange(z16);
        }
    }

    public static void removeCronetTaskNetworkStateCallback(CronetTaskNetworkStateCallback cronetTaskNetworkStateCallback) {
        cronetTaskNetworkStateCallbackList.remove(cronetTaskNetworkStateCallback);
    }

    public static native void removeUserCert();

    public static void reportGroupIDKey(int[] iArr, int[] iArr2, int[] iArr3, int i16) {
        ArrayList arrayList = new ArrayList();
        for (int i17 = 0; i17 < i16; i17++) {
            arrayList.add(new IDKey(iArr[i17], iArr2[i17], iArr3[i17]));
        }
        f.INSTANCE.b(arrayList, false);
    }

    public static void reportIDKey(long j16, long j17, long j18) {
        f.INSTANCE.idkeyStat(j16, j17, j18, false);
    }

    public static void reportKV(long j16, String str, long j17) {
        f.INSTANCE.n((int) j16, (int) j17, str, false, false);
    }

    public static void setGetHostImpl(IGetHostIps iGetHostIps) {
        getHostImpl = iGetHostIps;
    }

    public static native void setGoodNetNotifyInterval(int i16);

    public static void setSimpleDnsCallback(CronetDnsCallback cronetDnsCallback) {
        simpleDnsCallback = cronetDnsCallback;
    }

    public static void setUseHttpdns(boolean z16) {
        m2.j(TAG, "use httpdns " + z16, null);
        useHttpdns = z16;
    }

    public static native void setUserCertVerify(boolean z16);

    public static String[] simpleDns(String str) {
        return simpleDnsCallback.dns(str);
    }

    public static native CronetHttpsCreateResult startCronetDefaultHttpTask(CronetRequestParams cronetRequestParams, CronetTaskCallback cronetTaskCallback);

    public static native CronetHttpsCreateResult startCronetDownloadTask(CronetRequestParams cronetRequestParams, CronetTaskCallback cronetTaskCallback);

    public static native CronetHttpsCreateResult startCronetHttpTask(CronetRequestParams cronetRequestParams, CronetTaskCallback cronetTaskCallback);

    public static native CronetHttpsCreateResult startCronetTask(CronetRequestParams cronetRequestParams, CronetTaskCallback cronetTaskCallback);

    public static native CronetHttpsCreateResult startCronetUploadTask(CronetRequestParams cronetRequestParams, CronetTaskCallback cronetTaskCallback);
}
