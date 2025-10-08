package ia1;

import android.net.Uri;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.Inet4Address;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import org.apache.http.conn.util.InetAddressUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public enum j0 {
    ;

    public static HashMap B(String str) {
        String host;
        String scheme;
        String strValueOf = "";
        try {
            Uri uri = Uri.parse(str);
            host = uri.getHost();
            try {
                scheme = uri.getScheme();
                try {
                    strValueOf = String.valueOf(uri.getPort());
                } catch (Exception e16) {
                    e = e16;
                    m2.n("MicroMsg.AppBrandNetworkUtil", e, "Exception: parseUrl error", new Object[0]);
                    HashMap map = new HashMap();
                    map.put("host", host);
                    map.put("scheme", scheme);
                    map.put("port", strValueOf);
                    return map;
                }
            } catch (Exception e17) {
                e = e17;
                scheme = "";
            }
        } catch (Exception e18) {
            e = e18;
            host = "";
            scheme = host;
        }
        HashMap map2 = new HashMap();
        map2.put("host", host);
        map2.put("scheme", scheme);
        map2.put("port", strValueOf);
        return map2;
    }

    public static void D(long j16, long j17, long j18) {
        if (new Random().nextInt(100) <= 1) {
            ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(j16, j17, j18, false);
        }
    }

    public static boolean E(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        int iOrdinal = lVar.getAppState().ordinal();
        return iOrdinal == 2 || iOrdinal == 3;
    }

    public static Map F(Map map) {
        HashMap map2 = new HashMap();
        try {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str != null && !str.isEmpty()) {
                    String str2 = (String) entry.getValue();
                    List arrayList = (List) map2.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(str2);
                    map2.put(str, arrayList);
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrandNetworkUtil", e16, "JSONException: put header error", new Object[0]);
        }
        return map2;
    }

    public static void a(HttpURLConnection httpURLConnection, ArrayList arrayList) {
        if (httpURLConnection == null) {
            return;
        }
        ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(new i0(HttpsURLConnection.getDefaultHostnameVerifier(), arrayList));
    }

    public static int b(int i16) {
        String strC = c(i16);
        m2.j("MicroMsg.AppBrandNetworkUtil", "calcMaskIntByPrefixLength result:%s", strC);
        String[] strArrSplit = strC.split("\\.");
        return rj.u.c(new byte[]{(byte) (x8.O(strArrSplit[0], 0) & 255), (byte) (x8.O(strArrSplit[1], 0) & 255), (byte) (x8.O(strArrSplit[2], 0) & 255), (byte) (x8.O(strArrSplit[3], 0) & 255)});
    }

    public static String c(int i16) {
        m2.j("MicroMsg.AppBrandNetworkUtil", "calcMaskStrByPrefixLength length:%d", Integer.valueOf(i16));
        int i17 = (-1) << (32 - i16);
        int[] iArr = new int[4];
        for (int i18 = 0; i18 < 4; i18++) {
            iArr[3 - i18] = (i17 >> (i18 * 8)) & 255;
        }
        String str = "" + iArr[0];
        for (int i19 = 1; i19 < 4; i19++) {
            str = str + "." + iArr[i19];
        }
        return str;
    }

    public static JSONObject d(Map map, int i16) {
        JSONObject jSONObject = new JSONObject();
        if (i16 == 1) {
            try {
                jSONObject.put("__AppBrandRemoteDebugRequestHeader__", true);
            } catch (JSONException e16) {
                m2.n("MicroMsg.AppBrandNetworkUtil", e16, "JSONException: getHeaderJsonObject put REQUEST_HEADER header error", new Object[0]);
            }
        }
        if (map == null) {
            return jSONObject;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (!x8.K0(str) && list != null && !list.isEmpty()) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append((String) list.get(0));
                for (int i17 = 1; i17 < list.size(); i17++) {
                    sb6.append(",");
                    sb6.append((String) list.get(i17));
                }
                try {
                    jSONObject.put(str, sb6.toString());
                } catch (JSONException e17) {
                    m2.n("MicroMsg.AppBrandNetworkUtil", e17, "JSONException: getHeaderJsonObject put header error", new Object[0]);
                }
            }
        }
        return jSONObject;
    }

    public static int e(String str) throws SocketException {
        if (x8.K0(str)) {
            m2.e("MicroMsg.AppBrandNetworkUtil", "getHostIPNetMaskPrefixLength invalid ip", null);
            return 0;
        }
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                for (InterfaceAddress interfaceAddress : networkInterfaces.nextElement().getInterfaceAddresses()) {
                    m2.j("MicroMsg.AppBrandNetworkUtil", "address:%s", interfaceAddress.getAddress().getHostAddress());
                    if ((interfaceAddress.getAddress() instanceof Inet4Address) && !interfaceAddress.getAddress().isLoopbackAddress() && !interfaceAddress.getAddress().isAnyLocalAddress() && interfaceAddress.getAddress().getHostAddress().equals(str)) {
                        return interfaceAddress.getNetworkPrefixLength();
                    }
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrandNetworkUtil", e16, "lm:get mask failed", new Object[0]);
        }
        return 0;
    }

    public static Map g(JSONObject jSONObject, a aVar) {
        ArrayList arrayList;
        HashMap map = new HashMap();
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next != null) {
                        map.put(next.toLowerCase(), jSONObjectOptJSONObject.getString(next));
                    }
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrandNetworkUtil", e16, "Exception: get header error", new Object[0]);
        }
        if (aVar == null) {
            m2.e("MicroMsg.AppBrandNetworkUtil", "hy: no network config!", null);
        } else {
            int i16 = aVar.E;
            if (i16 == 1) {
                ArrayList arrayList2 = aVar.f268710w;
                if (arrayList2 != null) {
                    if (arrayList2.isEmpty()) {
                        m2.e("MicroMsg.AppBrandNetworkUtil", "filterHttpHeaderBlackList fail, headerMap is null or blacklist is null or nil.", null);
                    } else {
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            if (str != null) {
                            }
                        }
                    }
                }
            } else if (i16 == 2 && (arrayList = aVar.f268711x) != null) {
                HashMap map2 = new HashMap();
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    String str2 = (String) it5.next();
                    if (str2 != null) {
                        String lowerCase = str2.toLowerCase();
                        String str3 = (String) map.get(lowerCase);
                        if (str3 != null) {
                            map2.put(lowerCase, str3);
                        }
                    }
                }
                map = map2;
            }
            map.remove("referer");
            if (!TextUtils.isEmpty(aVar.D)) {
                map.put("referer", aVar.D);
            }
        }
        return map;
    }

    public static String h(int i16) {
        return (i16 & 255) + "." + ((i16 >> 8) & 255) + "." + ((i16 >> 16) & 255) + "." + ((i16 >> 24) & 255);
    }

    public static int i(String str) {
        if (!r(str)) {
            return 0;
        }
        String[] strArrSplit = str.split("\\.");
        return rj.u.c(new byte[]{(byte) (x8.O(strArrSplit[0], 0) & 255), (byte) (x8.O(strArrSplit[1], 0) & 255), (byte) (x8.O(strArrSplit[2], 0) & 255), (byte) (x8.O(strArrSplit[3], 0) & 255)});
    }

    public static String j(URI uri) {
        if (uri == null) {
            return null;
        }
        String scheme = uri.getScheme();
        if (x8.K0(scheme)) {
            return null;
        }
        if (scheme.equalsIgnoreCase("wss")) {
            scheme = "https";
        } else if (scheme.equalsIgnoreCase("ws")) {
            scheme = "http";
        }
        StringBuilder sb6 = new StringBuilder(scheme);
        sb6.append("://");
        sb6.append(uri.getHost());
        int port = uri.getPort();
        if (!(port == -1 || (scheme.equalsIgnoreCase("http") && port == 80) || (scheme.equalsIgnoreCase("https") && port == 443))) {
            sb6.append(":");
            sb6.append(uri.getPort());
        }
        return sb6.toString();
    }

    public static synchronized Map k(CronetLogic.WebPageProfile webPageProfile) {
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

    public static String l(HttpURLConnection httpURLConnection) {
        URL url;
        if (httpURLConnection == null || (url = httpURLConnection.getURL()) == null) {
            return "";
        }
        String headerField = httpURLConnection.getHeaderField("Location");
        if (headerField == null) {
            headerField = httpURLConnection.getHeaderField(oa.b.LOCATION);
        }
        if (headerField == null) {
            return null;
        }
        try {
            return url.toURI().resolve(headerField).toString();
        } catch (URISyntaxException e16) {
            m2.n("MicroMsg.AppBrandNetworkUtil", e16, "URISyntaxException: resolve url error", new Object[0]);
            return headerField;
        }
    }

    public static JSONObject m(HttpURLConnection httpURLConnection) {
        return httpURLConnection == null ? d(null, 1) : d(httpURLConnection.getRequestProperties(), 1);
    }

    public static int n(a aVar, int i16) {
        if (i16 == 0) {
            return aVar.f268696f;
        }
        if (i16 == 1) {
            return aVar.f268697g;
        }
        if (i16 == 2) {
            return aVar.f268698h;
        }
        if (i16 != 3) {
            return 0;
        }
        return aVar.f268699i;
    }

    public static JSONObject o(HttpURLConnection httpURLConnection) {
        return httpURLConnection == null ? d(null, 2) : d(httpURLConnection.getHeaderFields(), 2);
    }

    public static SSLContext p(a aVar) throws NoSuchAlgorithmException, KeyManagementException {
        y0 y0VarQ = q(aVar);
        if (y0VarQ == null) {
            return null;
        }
        TrustManager[] trustManagerArr = {y0VarQ};
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, trustManagerArr, null);
            return sSLContext;
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrandNetworkUtil", e16, "Exception: SSLContext init error", new Object[0]);
            return null;
        }
    }

    public static y0 q(a aVar) {
        LinkedList linkedList = new LinkedList();
        Iterator it = aVar.f268712y.iterator();
        while (it.hasNext()) {
            byte[] bArr = (byte[]) it.next();
            if (bArr != null && bArr.length != 0) {
                linkedList.add(new ByteArrayInputStream(bArr));
            }
        }
        if (linkedList.isEmpty()) {
            if (!aVar.H || !aVar.I) {
                return null;
            }
            m2.j("MicroMsg.AppBrandNetworkUtil", "getTrustManagerWithSelfSignedCertificates debug type", null);
            y0 y0Var = new y0(true);
            y0Var.a();
            return y0Var;
        }
        y0 y0Var2 = new y0(aVar.H);
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            InputStream inputStream = (InputStream) it5.next();
            KeyStore keyStore = y0Var2.f268888c;
            if (keyStore == null) {
                m2.e("MicroMsg.AppBrandX509TrustManager", "local keystore is null", null);
            } else {
                try {
                    try {
                        Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(inputStream);
                        inputStream.close();
                        keyStore.setCertificateEntry(((X509Certificate) certificateGenerateCertificate).getSubjectDN() + "", certificateGenerateCertificate);
                    } catch (Throwable th6) {
                        inputStream.close();
                        throw th6;
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.AppBrandX509TrustManager", e16, "Exception: initLocalSelfSignedCertificate", new Object[0]);
                }
            }
        }
        y0Var2.a();
        return y0Var2;
    }

    public static boolean r(String str) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.AppBrandNetworkUtil", "matchUrl fail, url is null", null);
            return false;
        }
        if (!InetAddressUtils.isIPv4Address(str)) {
            m2.e("MicroMsg.AppBrandNetworkUtil", "matchUrl fail, url is not ip", null);
            return false;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length != 4) {
            m2.e("MicroMsg.AppBrandNetworkUtil", "matchUrl fail, invalid ip format", null);
            return false;
        }
        for (String str2 : strArrSplit) {
            int iO = x8.O(str2, -1);
            if (iO < 0 || iO > 255) {
                m2.e("MicroMsg.AppBrandNetworkUtil", "matchUrl fail, invalid ip format", null);
                return false;
            }
        }
        return true;
    }

    public static boolean s(ArrayList arrayList, String str, boolean z16) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.AppBrandNetworkUtil", "matchUrl fail, url is null", null);
            return false;
        }
        if (arrayList == null || arrayList.size() == 0) {
            m2.e("MicroMsg.AppBrandNetworkUtil", "matchUrl fail, configUrls is empty", null);
            return false;
        }
        arrayList.size();
        HashMap mapB = B(str);
        String str2 = (String) mapB.get("host");
        String str3 = (String) mapB.get("scheme");
        String str4 = (String) mapB.get("port");
        if (!x8.K0(str2) && !x8.K0(str3)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                HashMap mapB2 = B((String) it.next());
                String str5 = (String) mapB2.get("host");
                String str6 = (String) mapB2.get("scheme");
                String str7 = (String) mapB2.get("port");
                if (str2.equalsIgnoreCase(str5) && str3.equalsIgnoreCase(str6) && (z16 || str4.equalsIgnoreCase(str7))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int t(String str) throws SocketException {
        int iIntValue;
        int iB;
        int iE = 0;
        if (!r(str)) {
            m2.e("MicroMsg.AppBrandNetworkUtil", "matchUrl fail, url is null", null);
            return 0;
        }
        String[] strArrSplit = str.split("\\.");
        int iC = rj.u.c(new byte[]{(byte) (x8.O(strArrSplit[0], 0) & 255), (byte) (x8.O(strArrSplit[1], 0) & 255), (byte) (x8.O(strArrSplit[2], 0) & 255), (byte) (x8.O(strArrSplit[3], 0) & 255)});
        WifiManager wifiManager = (WifiManager) a3.f181960a.getApplicationContext().getSystemService("wifi");
        if (wifiManager.getWifiState() == 3) {
            int iG = com.tencent.mm.sdk.platformtools.v0.f182545a.g(false);
            String strH = h(iG);
            try {
                iB = wifiManager.getDhcpInfo().netmask;
            } catch (NullPointerException e16) {
                m2.n("MicroMsg.AppBrandNetworkUtil", e16, "NullPointerException: getDhcpInfo error", new Object[0]);
                iB = 0;
            }
            if (iB <= 0) {
                iE = e(strH);
                iB = b(iE);
            }
            m2.j("MicroMsg.AppBrandNetworkUtil", "matchIp oldIpStr:%s, localIp:%s,oldIpInt:%d, localIpInt:%d, netmask:%d, prefixLength:%d", str, strH, Integer.valueOf(iC), Integer.valueOf(iG), Integer.valueOf(iB), Integer.valueOf(iE));
            return u(iB, iC, iG);
        }
        int iIntValue2 = 13;
        try {
            iIntValue2 = ((Integer) wifiManager.getClass().getField("WIFI_AP_STATE_ENABLED").get(wifiManager)).intValue();
            iIntValue = ((Integer) wifiManager.getClass().getMethod("getWifiApState", new Class[0]).invoke(wifiManager, new Object[0])).intValue();
        } catch (Exception e17) {
            m2.n("MicroMsg.AppBrandNetworkUtil", e17, "Exception: getWifiApState error", new Object[0]);
            iIntValue = 0;
        }
        if (iIntValue != iIntValue2) {
            m2.j("MicroMsg.AppBrandNetworkUtil", "apState:%d", Integer.valueOf(iIntValue));
            return 0;
        }
        m2.j("MicroMsg.AppBrandNetworkUtil", "matchip in apmode", null);
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                for (InterfaceAddress interfaceAddress : ((NetworkInterface) it.next()).getInterfaceAddresses()) {
                    if (!interfaceAddress.getAddress().isLoopbackAddress()) {
                        String upperCase = interfaceAddress.getAddress().getHostAddress().toUpperCase();
                        boolean zIsIPv4Address = InetAddressUtils.isIPv4Address(upperCase);
                        m2.j("MicroMsg.AppBrandNetworkUtil", "check ip:%s, isIPv4:%b", upperCase, Boolean.valueOf(zIsIPv4Address));
                        if (zIsIPv4Address) {
                            int i16 = i(upperCase);
                            long jB = b(interfaceAddress.getNetworkPrefixLength());
                            m2.j("MicroMsg.AppBrandNetworkUtil", "matchAddress oldIpInt:%d, localIpInt:%d, netmask:%d", Integer.valueOf(iC), Integer.valueOf(i16), Long.valueOf(jB));
                            return u(jB, iC, i16);
                        }
                    }
                }
            }
            return 0;
        } catch (Exception e18) {
            m2.n("MicroMsg.AppBrandNetworkUtil", e18, "Exception: matchAddress error", new Object[0]);
            return 0;
        }
    }

    public static int u(long j16, int i16, int i17) {
        int iC = rj.u.c(new byte[]{-1, -1, -1, 0});
        long[] jArr = new long[4];
        if (j16 > 0) {
            jArr[0] = j16 >>> 24;
            jArr[1] = (j16 & 16777215) >>> 16;
            jArr[2] = (j16 & 65535) >>> 8;
            jArr[3] = j16 & 255;
        }
        int i18 = 0;
        for (int i19 = 0; i19 < 4; i19++) {
            long j17 = jArr[i19];
            i18 = (int) (i18 + j17);
            if (j17 < 0 || j17 > 255) {
                i18 = -1;
                break;
            }
        }
        long j18 = i18 <= 0 ? iC : j16;
        m2.j("MicroMsg.AppBrandNetworkUtil", "matchNetMask oldIpInt:%d, localIpInt:%d, netmask:%d", Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j18));
        if ((i16 & j18) == (j18 & i17)) {
            return i16 == i17 ? 1 : 2;
        }
        return 0;
    }

    public static j0 valueOf(String str) {
        s.e.a(Enum.valueOf(j0.class, str));
        return null;
    }

    public static boolean w(ArrayList arrayList, String str) {
        return x(arrayList, str, false);
    }

    public static boolean x(ArrayList arrayList, String str, boolean z16) {
        if (s(arrayList, str, z16)) {
            return true;
        }
        if (t((String) B(str).get("host")) != 2) {
            return false;
        }
        m2.e("MicroMsg.AppBrandNetworkUtil", "matchUrl, url in the same net %s", str);
        return true;
    }

    public static boolean y(int i16) {
        return i16 == 301 || i16 == 302 || i16 == 307;
    }

    public static String z(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("protocols");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                linkedList.add(jSONArrayOptJSONArray.optString(i16));
            }
        }
        if (x8.L0(linkedList)) {
            return null;
        }
        return TextUtils.join(", ", linkedList);
    }
}
