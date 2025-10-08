package com.tencent.tencentmap.net;

import com.tencent.map.tools.net.http.HttpCanceler;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class NetManager {
    private static NetManager sInstance;

    private NetManager() {
    }

    public static synchronized NetManager getInstance() {
        if (sInstance == null) {
            sInstance = new NetManager();
        }
        return sInstance;
    }

    public NetResponse doGet(String str) {
        com.tencent.map.tools.net.NetResponse netResponseDoGet = com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).doGet();
        if (netResponseDoGet != null) {
            return new NetResponse(netResponseDoGet);
        }
        return null;
    }

    public NetResponse doPost(String str, byte[] bArr) {
        com.tencent.map.tools.net.NetResponse netResponseDoPost = com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).postData(bArr).doPost();
        if (netResponseDoPost != null) {
            return new NetResponse(netResponseDoPost);
        }
        return null;
    }

    public NetResponse doPostNoBuffer(String str, String str2, byte[] bArr) {
        com.tencent.map.tools.net.NetResponse netResponseDoPost = com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).userAgent(str2).postData(bArr).doPost();
        if (netResponseDoPost != null) {
            return new NetResponse(netResponseDoPost);
        }
        return null;
    }

    public void doRangePost(String str, byte[] bArr, String str2, String str3, String str4, String str5, HttpCanceler httpCanceler) {
        com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).token(str2).postData(bArr).nonce(str3).timestamp(str4).startTag(str5).canceler(httpCanceler).doPost();
    }

    public NetResponse doGet(String str, String str2) {
        com.tencent.map.tools.net.NetResponse netResponseDoGet = com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).userAgent(str2).doGet();
        if (netResponseDoGet != null) {
            return new NetResponse(netResponseDoGet);
        }
        return null;
    }

    public NetResponse doPost(String str, String str2, byte[] bArr) {
        com.tencent.map.tools.net.NetResponse netResponseDoPost = com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).userAgent(str2).postData(bArr).doPost();
        if (netResponseDoPost != null) {
            return new NetResponse(netResponseDoPost);
        }
        return null;
    }

    public NetResponse doGet(String str, String str2, int i16) {
        com.tencent.map.tools.net.NetResponse netResponseDoGet = com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).userAgent(str2).retryNum(i16).doGet();
        if (netResponseDoGet != null) {
            return new NetResponse(netResponseDoGet);
        }
        return null;
    }

    public NetResponse doPost(String str, String str2, byte[] bArr, int i16) {
        com.tencent.map.tools.net.NetResponse netResponseDoPost = com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).userAgent(str2).retryNum(i16).postData(bArr).doPost();
        if (netResponseDoPost != null) {
            return new NetResponse(netResponseDoPost);
        }
        return null;
    }

    public NetResponse doGet(String str, String str2, int i16, int i17, HashMap<String, String> map) {
        com.tencent.map.tools.net.NetResponse netResponseDoGet = com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).userAgent(str2).retryNum(i16).timeOut(i17).header(map).doGet();
        if (netResponseDoGet != null) {
            return new NetResponse(netResponseDoGet);
        }
        return null;
    }

    public NetResponse doPost(String str, String str2, byte[] bArr, int i16, int i17, HashMap<String, String> map) {
        com.tencent.map.tools.net.NetResponse netResponseDoPost = com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).userAgent(str2).timeOut(i17).retryNum(i16).header(map).postData(bArr).doPost();
        if (netResponseDoPost != null) {
            return new NetResponse(netResponseDoPost);
        }
        return null;
    }

    public NetResponse doGet(String str, int i16, HttpCanceler httpCanceler) {
        com.tencent.map.tools.net.NetResponse netResponseDoGet = com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).retryNum(i16).canceler(httpCanceler).doGet();
        if (netResponseDoGet != null) {
            return new NetResponse(netResponseDoGet);
        }
        return null;
    }

    public NetResponse doGet(String str, String str2, int i16, HttpCanceler httpCanceler) {
        com.tencent.map.tools.net.NetResponse netResponseDoGet = com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).userAgent(str2).retryNum(i16).canceler(httpCanceler).doGet();
        if (netResponseDoGet != null) {
            return new NetResponse(netResponseDoGet);
        }
        return null;
    }

    public NetResponse doPost(String str, byte[] bArr, int i16, HttpCanceler httpCanceler) {
        com.tencent.map.tools.net.NetResponse netResponseDoPost = com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).retryNum(i16).canceler(httpCanceler).postData(bArr).doPost();
        if (netResponseDoPost != null) {
            return new NetResponse(netResponseDoPost);
        }
        return null;
    }

    public NetResponse doGet(String str, String str2, int i16, HashMap<String, String> map, HttpCanceler httpCanceler) {
        com.tencent.map.tools.net.NetResponse netResponseDoGet = com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).userAgent(str2).retryNum(i16).header(map).canceler(httpCanceler).doGet();
        if (netResponseDoGet != null) {
            return new NetResponse(netResponseDoGet);
        }
        return null;
    }

    public NetResponse doPost(String str, String str2, byte[] bArr, int i16, HttpCanceler httpCanceler) {
        com.tencent.map.tools.net.NetResponse netResponseDoPost = com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).userAgent(str2).retryNum(i16).canceler(httpCanceler).postData(bArr).doPost();
        if (netResponseDoPost != null) {
            return new NetResponse(netResponseDoPost);
        }
        return null;
    }

    public NetResponse doGet(String str, String str2, int i16, int i17, HashMap<String, String> map, HttpCanceler httpCanceler) {
        com.tencent.map.tools.net.NetResponse netResponseDoGet = com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).userAgent(str2).timeOut(i17).retryNum(i16).header(map).canceler(httpCanceler).doGet();
        if (netResponseDoGet != null) {
            return new NetResponse(netResponseDoGet);
        }
        return null;
    }

    public NetResponse doPost(String str, String str2, byte[] bArr, int i16, HashMap<String, String> map, HttpCanceler httpCanceler) {
        com.tencent.map.tools.net.NetResponse netResponseDoPost = com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).userAgent(str2).retryNum(i16).header(map).canceler(httpCanceler).postData(bArr).doPost();
        if (netResponseDoPost != null) {
            return new NetResponse(netResponseDoPost);
        }
        return null;
    }

    public NetResponse doPost(String str, String str2, byte[] bArr, int i16, HashMap<String, String> map, HttpCanceler httpCanceler, int i17) {
        com.tencent.map.tools.net.NetResponse netResponseDoPost = com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).userAgent(str2).timeOut(i17).retryNum(i16).header(map).canceler(httpCanceler).postData(bArr).doPost();
        if (netResponseDoPost != null) {
            return new NetResponse(netResponseDoPost);
        }
        return null;
    }

    public NetResponse doPost(String str, String str2, byte[] bArr, int i16, HashMap<String, String> map, int i17) {
        com.tencent.map.tools.net.NetResponse netResponseDoPost = com.tencent.map.tools.net.NetManager.getInstance().builder().url(str).userAgent(str2).timeOut(i17).retryNum(i16).header(map).postData(bArr).doPost();
        if (netResponseDoPost != null) {
            return new NetResponse(netResponseDoPost);
        }
        return null;
    }
}
