package s33;

import com.tencent.mars.cdn.CronetLogic;
import java.util.HashMap;
import java.util.Map;
import s.e;

/* loaded from: classes8.dex */
public enum b {
    ;

    public static synchronized Map a(CronetLogic.WebPageProfile webPageProfile) {
        HashMap map;
        map = new HashMap();
        if (webPageProfile != null) {
            map.put("redirectStart", Long.valueOf(webPageProfile.redirectStart));
            map.put("redirectEnd", Long.valueOf(webPageProfile.redirectEnd));
            map.put("fetchStart", Long.valueOf(webPageProfile.fetchStart));
            map.put("domainLookUpStart", Long.valueOf(webPageProfile.domainLookUpStart));
            map.put("domainLookUpEnd", Long.valueOf(webPageProfile.domainLookUpEnd));
            map.put("connectStart", Long.valueOf(webPageProfile.connectStart));
            map.put("connectEnd", Long.valueOf(webPageProfile.connectEnd));
            map.put("SSLconnectionStart", Long.valueOf(webPageProfile.SSLconnectionStart));
            map.put("SSLconnectionEnd", Long.valueOf(webPageProfile.SSLconnectionEnd));
            map.put("requestStart", Long.valueOf(webPageProfile.requestStart));
            map.put("requestEnd", Long.valueOf(webPageProfile.requestEnd));
            map.put("responseStart", Long.valueOf(webPageProfile.responseStart));
            map.put("responseEnd", Long.valueOf(webPageProfile.responseEnd));
            map.put("rtt", Integer.valueOf(webPageProfile.rtt));
            map.put("estimate_nettype", Integer.valueOf(webPageProfile.networkTypeEstimate));
            map.put("httpRttEstimate", Integer.valueOf(webPageProfile.httpRttEstimate));
            map.put("transportRttEstimate", Integer.valueOf(webPageProfile.transportRttEstimate));
            map.put("downstreamThroughputKbpsEstimate", Integer.valueOf(webPageProfile.downstreamThroughputKbpsEstimate));
            map.put("throughputKbps", Integer.valueOf(webPageProfile.throughputKbps));
            map.put("peerIP", webPageProfile.peerIP);
            map.put("port", Integer.valueOf(webPageProfile.port));
            map.put("protocol", webPageProfile.protocol);
            map.put("socketReused", Boolean.valueOf(webPageProfile.socketReused));
            map.put("sendBytesCount", Long.valueOf(webPageProfile.sendBytesCount));
            map.put("receivedBytedCount", Long.valueOf(webPageProfile.receivedBytedCount));
        }
        return map;
    }

    public static b valueOf(String str) {
        e.a(Enum.valueOf(b.class, str));
        return null;
    }
}
