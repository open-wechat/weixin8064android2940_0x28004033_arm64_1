package com.tencent.mapsdk.internal;

import android.os.Build;
import com.tencent.map.tools.net.NetMethod;
import com.tencent.map.tools.net.NetRequest;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.map.tools.net.processor.Processor;
import com.tencent.map.tools.net.processor.RequestProcessor;
import com.tencent.map.tools.net.processor.ResponseProcessor;
import java.net.HttpURLConnection;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class lr extends lq {

    /* renamed from: b, reason: collision with root package name */
    private static final String f31791b = "URLNetImpl";

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f31792c = false;

    /* renamed from: d, reason: collision with root package name */
    private HttpURLConnection f31793d;

    public static class a {

        /* renamed from: c, reason: collision with root package name */
        private static final int f31796c = 3;

        /* renamed from: a, reason: collision with root package name */
        int f31797a;

        /* renamed from: b, reason: collision with root package name */
        boolean f31798b = true;

        public a(int i16) {
            this.f31797a = i16;
            if (i16 > 3) {
                this.f31797a = 3;
            }
            if (this.f31797a <= 0) {
                this.f31797a = 1;
            }
        }

        private boolean b() {
            return this.f31798b && this.f31797a > 0;
        }

        private void c() {
            this.f31798b = false;
        }

        public final void a() {
            this.f31797a--;
        }
    }

    public static /* synthetic */ HttpURLConnection a(lr lrVar) {
        lrVar.f31793d = null;
        return null;
    }

    private static void b() {
        if (Integer.parseInt(Build.VERSION.SDK) < 8) {
            System.setProperty("http.keepAlive", "false");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cb A[Catch: IOException -> 0x00bf, SocketTimeoutException -> 0x00c4, all -> 0x015b, TryCatch #16 {all -> 0x015b, blocks: (B:29:0x005f, B:31:0x0077, B:37:0x0084, B:39:0x008a, B:40:0x0092, B:42:0x0098, B:44:0x00b4, B:46:0x00ba, B:55:0x00cb, B:57:0x00d7, B:59:0x00da), top: B:120:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0103 A[Catch: IOException -> 0x014d, SocketTimeoutException -> 0x0150, all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:60:0x00e1, B:67:0x00ea, B:68:0x00f1, B:70:0x0103, B:71:0x0107, B:73:0x010d, B:76:0x0125, B:77:0x013f, B:92:0x0161, B:96:0x016d), top: B:108:0x00e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0125 A[Catch: IOException -> 0x014d, SocketTimeoutException -> 0x0150, all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:60:0x00e1, B:67:0x00ea, B:68:0x00f1, B:70:0x0103, B:71:0x0107, B:73:0x010d, B:76:0x0125, B:77:0x013f, B:92:0x0161, B:96:0x016d), top: B:108:0x00e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013f A[Catch: IOException -> 0x014d, SocketTimeoutException -> 0x0150, all -> 0x0181, TRY_LEAVE, TryCatch #0 {all -> 0x0181, blocks: (B:60:0x00e1, B:67:0x00ea, B:68:0x00f1, B:70:0x0103, B:71:0x0107, B:73:0x010d, B:76:0x0125, B:77:0x013f, B:92:0x0161, B:96:0x016d), top: B:108:0x00e1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.tencent.map.tools.net.NetResponse c(com.tencent.map.tools.net.NetRequest r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.lr.c(com.tencent.map.tools.net.NetRequest):com.tencent.map.tools.net.NetResponse");
    }

    private static void d(NetRequest netRequest) {
        for (Processor processor : netRequest.processors) {
            if (processor instanceof RequestProcessor) {
                ((RequestProcessor) processor).onRequest(netRequest);
            }
        }
    }

    @Override // com.tencent.map.tools.net.NetAdapter
    public final boolean cancel() {
        HttpURLConnection httpURLConnection = this.f31793d;
        if (httpURLConnection == null) {
            return false;
        }
        httpURLConnection.disconnect();
        return true;
    }

    @Override // com.tencent.map.tools.net.NetAdapter
    public final NetResponse doRequest(NetRequest netRequest) {
        netRequest.addProcessor(new me());
        return c(netRequest);
    }

    @Override // com.tencent.map.tools.net.NetAdapter
    public final NetResponse openStream(NetRequest netRequest) {
        netRequest.addProcessor(new ml());
        return c(netRequest);
    }

    private static void a(NetResponse netResponse) {
        List<Processor> processors = netResponse.getProcessors();
        Collections.reverse(processors);
        for (Processor processor : processors) {
            if (processor instanceof ResponseProcessor) {
                ((ResponseProcessor) processor).onResponse(netResponse);
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.lq
    public final NetResponse b(NetRequest netRequest) {
        netRequest.setNetMethod(NetMethod.POST);
        return doRequest(netRequest);
    }

    @Override // com.tencent.mapsdk.internal.lq
    public final NetResponse a(NetRequest netRequest) {
        netRequest.setNetMethod(NetMethod.GET);
        return doRequest(netRequest);
    }

    @Override // com.tencent.mapsdk.internal.lq
    public final void a() {
        if (Integer.parseInt(Build.VERSION.SDK) < 8) {
            System.setProperty("http.keepAlive", "false");
        }
    }
}
