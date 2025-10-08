package com.tencent.mm.network;

import com.tencent.mars.cdn.CronetLogic;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class h2 implements CronetLogic.CronetTaskCallback, g2 {

    /* renamed from: c, reason: collision with root package name */
    public final String f67887c;

    /* renamed from: g, reason: collision with root package name */
    public final int f67891g;

    /* renamed from: h, reason: collision with root package name */
    public String f67892h;

    /* renamed from: j, reason: collision with root package name */
    public byte[] f67894j;

    /* renamed from: l, reason: collision with root package name */
    public String f67896l;

    /* renamed from: n, reason: collision with root package name */
    public CronetLogic.CronetTaskCallback f67898n;

    /* renamed from: q, reason: collision with root package name */
    public byte[] f67901q;

    /* renamed from: a, reason: collision with root package name */
    public boolean f67885a = false;

    /* renamed from: b, reason: collision with root package name */
    public String f67886b = "";

    /* renamed from: d, reason: collision with root package name */
    public final Map f67888d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public int f67889e = 5000;

    /* renamed from: f, reason: collision with root package name */
    public int f67890f = 5000;

    /* renamed from: i, reason: collision with root package name */
    public String f67893i = "GET";

    /* renamed from: k, reason: collision with root package name */
    public boolean f67895k = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f67897m = false;

    /* renamed from: o, reason: collision with root package name */
    public int f67899o = 8;

    /* renamed from: p, reason: collision with root package name */
    public int f67900p = -1;

    /* renamed from: r, reason: collision with root package name */
    public Map f67902r = new HashMap();

    /* renamed from: s, reason: collision with root package name */
    public int f67903s = 0;

    /* renamed from: t, reason: collision with root package name */
    public boolean f67904t = false;

    public h2(String str, int i16) {
        this.f67887c = str;
        this.f67891g = i16;
    }

    @Override // com.tencent.mm.network.g2
    public String a() {
        return f("content-type");
    }

    @Override // com.tencent.mm.network.g2
    public int b() {
        int i16;
        if (this.f67885a && (i16 = this.f67900p) != -1) {
            return i16;
        }
        if ("".equals(this.f67886b)) {
            j();
        }
        return this.f67900p;
    }

    @Override // com.tencent.mm.network.g2
    public void c(String str) {
        ((HashMap) this.f67888d).put("Referer", str);
    }

    @Override // com.tencent.mm.network.g2
    public void d(int i16) {
        this.f67889e = i16;
    }

    @Override // com.tencent.mm.network.g2
    public void disconnect() {
    }

    @Override // com.tencent.mm.network.g2
    public void e(String str, String str2) {
        ((HashMap) this.f67888d).put(str, str2);
    }

    @Override // com.tencent.mm.network.g2
    public String f(String str) {
        if (str.isEmpty()) {
            return "";
        }
        List list = (List) this.f67902r.get(str.toLowerCase());
        if (list == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CronetConnect", "getHeaderField %s is null", str);
            return "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CronetConnect", "getHeaderField field %s, value %s ", str, list.get(0));
        return (String) list.get(0);
    }

    @Override // com.tencent.mm.network.g2
    public void g(boolean z16) {
        this.f67895k = z16;
    }

    @Override // com.tencent.mm.network.g2
    public InputStream getInputStream() {
        return new ByteArrayInputStream(this.f67901q);
    }

    @Override // com.tencent.mm.network.g2
    public void h(int i16) {
        this.f67890f = i16;
    }

    public void i() {
        if ("".equals(this.f67886b) && this.f67899o == 2) {
            j();
        }
    }

    public final synchronized void j() {
        CronetLogic.CronetHttpsCreateResult cronetHttpsCreateResultStartCronetHttpTask;
        CronetLogic.CronetRequestParams cronetRequestParams = new CronetLogic.CronetRequestParams();
        cronetRequestParams.url = this.f67887c;
        cronetRequestParams.followRedirect = false;
        cronetRequestParams.bodyData = this.f67894j;
        cronetRequestParams.method = this.f67893i;
        cronetRequestParams.useMemoryCache = this.f67895k;
        cronetRequestParams.useHttp2 = this.f67897m;
        cronetRequestParams.useQuic = false;
        cronetRequestParams.makeRequestHeader(this.f67888d);
        cronetRequestParams.taskType = this.f67899o;
        if (this.f67903s != 0) {
            CronetLogic.DefaultHttpTaskParams defaultHttpTaskParams = new CronetLogic.DefaultHttpTaskParams();
            cronetRequestParams.defaultHttpTaskParams = defaultHttpTaskParams;
            defaultHttpTaskParams.reportId = this.f67903s;
        }
        int i16 = this.f67899o;
        if (i16 == 1) {
            cronetHttpsCreateResultStartCronetHttpTask = CronetLogic.startCronetHttpTask(cronetRequestParams, this);
        } else if (i16 != 2) {
            cronetRequestParams.dnsType = this.f67904t ? 2 : 0;
            cronetHttpsCreateResultStartCronetHttpTask = CronetLogic.startCronetDefaultHttpTask(cronetRequestParams, this);
        } else {
            cronetRequestParams.savePath = this.f67896l;
            cronetRequestParams.needWriteLocal = true;
            cronetHttpsCreateResultStartCronetHttpTask = CronetLogic.startCronetDownloadTask(cronetRequestParams, this);
        }
        this.f67886b = cronetHttpsCreateResultStartCronetHttpTask.taskId;
        try {
            wait(this.f67889e + this.f67890f);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CronetConnect", "createAndStartCronetRequest " + e16.getLocalizedMessage(), null);
        }
        if (!this.f67885a) {
            CronetLogic.cancelCronetTask(this.f67886b);
        }
        p();
    }

    public int k() throws NumberFormatException {
        long j16;
        String strF = f("content-length");
        if (strF == null) {
            return -1;
        }
        try {
            j16 = Long.parseLong(strF);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CronetConnect", "getContentLength content-length " + e16.getLocalizedMessage(), null);
            j16 = -1;
        }
        if (j16 > 2147483647L) {
            return -1;
        }
        return (int) j16;
    }

    public String l() {
        return this.f67892h;
    }

    public int m() {
        return this.f67891g;
    }

    public int n(String str, int i16) {
        try {
            return Integer.parseInt(f(str));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CronetConnect", "getHeaderFieldInt field " + str + " " + e16.getLocalizedMessage(), null);
            return i16;
        }
    }

    public Map o() {
        return this.f67902r;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveChunkedData(CronetLogic.ChunkedData chunkedData, long j16) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public int onCronetReceiveHeader(CronetLogic.ResponseHeader responseHeader, int i16, String str) {
        if (this.f67898n == null) {
            return 0;
        }
        this.f67902r = CronetLogic.getHeaderList(responseHeader);
        return this.f67898n.onCronetReceiveHeader(responseHeader, i16, str);
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveUploadProgress(long j16, long j17) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetTaskCompleted(String str, CronetLogic.CronetTaskResult cronetTaskResult, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CronetConnect", "receive callback, status %d, error %d, msg %s, quic %b http2 %b newdns %d", Integer.valueOf(cronetTaskResult.statusCode), Integer.valueOf(cronetTaskResult.errorCode), cronetTaskResult.errorMsg, Boolean.valueOf(cronetTaskResult.useQuic), Boolean.valueOf(cronetTaskResult.useHttp2), Integer.valueOf(cronetTaskResult.dnsType));
        synchronized (this) {
            this.f67885a = true;
            this.f67900p = cronetTaskResult.statusCode;
            this.f67901q = cronetTaskResult.data;
            this.f67902r = cronetTaskResult.getHeaderMapList();
            notify();
        }
        CronetLogic.CronetTaskCallback cronetTaskCallback = this.f67898n;
        if (cronetTaskCallback != null) {
            cronetTaskCallback.onCronetTaskCompleted(str, cronetTaskResult, str2);
        }
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onDownloadProgressChanged(String str, CronetLogic.CronetDownloadProgress cronetDownloadProgress) {
        CronetLogic.CronetTaskCallback cronetTaskCallback = this.f67898n;
        if (cronetTaskCallback != null) {
            cronetTaskCallback.onDownloadProgressChanged(str, cronetDownloadProgress);
        }
    }

    public final void p() {
        HashMap map = new HashMap();
        map.putAll(this.f67902r);
        this.f67902r.clear();
        for (Map.Entry entry : map.entrySet()) {
            if (entry != null && entry.getKey() != null) {
                this.f67902r.put(((String) entry.getKey()).toLowerCase(), (List) entry.getValue());
            }
        }
    }

    public void q(int i16) {
        this.f67903s = i16;
    }

    public void r(String str) {
        this.f67893i = str;
    }

    public void s(boolean z16) {
        this.f67904t = z16;
    }
}
