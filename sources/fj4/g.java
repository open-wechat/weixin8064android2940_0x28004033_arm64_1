package fj4;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.PipedOutputStream;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicBoolean;
import wk5.i0;

/* loaded from: classes8.dex */
public final class g implements CronetLogic.CronetTaskCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f229837a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PipedOutputStream f229838b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f229839c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f229840d;

    public g(di5.l lVar, PipedOutputStream pipedOutputStream, String str, AtomicBoolean atomicBoolean) {
        this.f229837a = lVar;
        this.f229838b = pipedOutputStream;
        this.f229839c = str;
        this.f229840d = atomicBoolean;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveChunkedData(CronetLogic.ChunkedData chunkedData, long j16) throws IOException {
        PipedOutputStream pipedOutputStream = this.f229838b;
        StringBuilder sb6 = new StringBuilder("onCronetReceiveChunkedData, length:");
        sb6.append(j16);
        sb6.append(", data:");
        kotlin.jvm.internal.o.d(chunkedData);
        sb6.append(chunkedData.data.length);
        m2.j("MicroMsg.MpCronetInterceptor", sb6.toString(), null);
        try {
            this.f229840d.set(true);
            pipedOutputStream.write(chunkedData.data);
            pipedOutputStream.flush();
        } catch (Exception e16) {
            m2.e("MicroMsg.MpCronetInterceptor", "onCronetReceiveChunkedData exception = " + e16.getMessage(), null);
        }
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public int onCronetReceiveHeader(CronetLogic.ResponseHeader header, int i16, String str) {
        kotlin.jvm.internal.o.g(header, "header");
        m2.j("MicroMsg.MpCronetInterceptor", "onCronetReceiveHeader, url:" + this.f229839c + ", status_code:" + i16, null);
        CronetLogic.HeaderMap[] headers = header.headers;
        kotlin.jvm.internal.o.f(headers, "headers");
        int length = headers.length;
        for (int i17 = 0; i17 < length; i17++) {
            CronetLogic.HeaderMap headerMap = headers[i17];
            if (i0.n(headerMap.key, "Content-Type", true)) {
                di5.l lVar = this.f229837a;
                if (headerMap != null) {
                    lVar.invoke(headerMap.value);
                } else {
                    lVar.invoke("");
                }
                return 0;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveUploadProgress(long j16, long j17) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetTaskCompleted(String str, CronetLogic.CronetTaskResult cronetTaskResult, String str2) throws IOException {
        this.f229837a.invoke("");
        String str3 = this.f229839c;
        PipedOutputStream pipedOutputStream = this.f229838b;
        if (cronetTaskResult == null) {
            pipedOutputStream.close();
            m2.e("MicroMsg.MpCronetInterceptor", "mp over mars request failed, result is null, url: " + str3, null);
            return;
        }
        m2.j("MicroMsg.MpCronetInterceptor", "onCronetTaskCompleted, filekey:" + str + ", errorCode:" + cronetTaskResult.errorCode + ", errorMsg:" + cronetTaskResult.errorMsg + ", totalWriteByte:" + cronetTaskResult.totalWriteByte + ", totalReceiveByte:" + cronetTaskResult.totalReceiveByte + ", totalSendByte:" + cronetTaskResult.totalSendByte, null);
        try {
            if (this.f229840d.get()) {
                m2.j("MicroMsg.MpCronetInterceptor", "mp over mars chunk request success", null);
                pipedOutputStream.flush();
                pipedOutputStream.close();
                return;
            }
            if (cronetTaskResult.statusCode != 200) {
                pipedOutputStream.close();
                m2.e("MicroMsg.MpCronetInterceptor", "mp over mars request failed, statusCode: " + cronetTaskResult.statusCode + ", url: " + str3, null);
                return;
            }
            byte[] bArr = cronetTaskResult.data;
            if (bArr != null) {
                pipedOutputStream.write(bArr);
                pipedOutputStream.flush();
                pipedOutputStream.close();
                m2.j("MicroMsg.MpCronetInterceptor", "mp over mars request success", null);
                return;
            }
            pipedOutputStream.close();
            m2.e("MicroMsg.MpCronetInterceptor", "mp over mars request failed, data is empty, url: " + str3, null);
        } catch (Exception e16) {
            m2.e("MicroMsg.MpCronetInterceptor", "onCronetTaskCompleted exception = " + e16.getMessage(), null);
        }
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onDownloadProgressChanged(String str, CronetLogic.CronetDownloadProgress cronetDownloadProgress) {
    }
}
