package com.tencent.mm.plugin.appbrand.appcache;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import org.chromium.net.CronetException;
import org.chromium.net.UrlResponseInfo;
import org.chromium.net.apihelpers.CronetRequestCompletionListener;
import org.chromium.net.apihelpers.ImplicitFlowControlCallback;

/* loaded from: classes8.dex */
public final class z extends ImplicitFlowControlCallback {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.vfs.r6 f71678a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f71679b;

    /* renamed from: c, reason: collision with root package name */
    public CronetRequestCompletionListener f71680c;

    /* renamed from: d, reason: collision with root package name */
    public WritableByteChannel f71681d;

    /* renamed from: e, reason: collision with root package name */
    public di5.p f71682e;

    /* renamed from: f, reason: collision with root package name */
    public long f71683f;

    /* renamed from: g, reason: collision with root package name */
    public long f71684g;

    /* renamed from: h, reason: collision with root package name */
    public de5.c f71685h;

    public z(com.tencent.mm.vfs.r6 filePath, boolean z16) {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        this.f71678a = filePath;
        this.f71679b = z16;
    }

    public final void a() throws IOException {
        try {
            WritableByteChannel writableByteChannel = this.f71681d;
            if (writableByteChannel != null) {
                writableByteChannel.close();
            }
            this.f71681d = null;
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChromiumCronetDownloadCallback", "safeCloseChannel error", e16);
        }
    }

    @Override // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    public void onBodyChunkRead(UrlResponseInfo urlResponseInfo, ByteBuffer bodyChunk) throws IOException {
        kotlin.jvm.internal.o.g(bodyChunk, "bodyChunk");
        this.f71684g += bodyChunk.remaining();
        WritableByteChannel writableByteChannel = this.f71681d;
        kotlin.jvm.internal.o.d(writableByteChannel);
        writableByteChannel.write(bodyChunk);
    }

    @Override // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    public void onCanceled(UrlResponseInfo urlResponseInfo) throws IOException {
        StringBuilder sb6 = new StringBuilder("onCanceled url=");
        sb6.append(urlResponseInfo != null ? urlResponseInfo.getUrl() : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChromiumCronetDownloadCallback", sb6.toString(), null);
        de5.c cVar = this.f71685h;
        if (cVar != null) {
            cVar.cancel(false);
        }
        CronetRequestCompletionListener cronetRequestCompletionListener = this.f71680c;
        if (cronetRequestCompletionListener != null) {
            cronetRequestCompletionListener.onCanceled(urlResponseInfo);
        }
        a();
    }

    @Override // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    public void onFailed(UrlResponseInfo urlResponseInfo, CronetException cronetException) throws IOException {
        if (com.tencent.mm.sdk.platformtools.v9.f182561c && cronetException != null) {
            throw cronetException;
        }
        StringBuilder sb6 = new StringBuilder("onFailed url=");
        sb6.append(urlResponseInfo != null ? urlResponseInfo.getUrl() : null);
        sb6.append(" statusCode=");
        sb6.append(urlResponseInfo != null ? Integer.valueOf(urlResponseInfo.getHttpStatusCode()) : null);
        sb6.append(" exception=");
        sb6.append(cronetException);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChromiumCronetDownloadCallback", sb6.toString(), null);
        de5.c cVar = this.f71685h;
        if (cVar != null) {
            cVar.cancel(false);
        }
        CronetRequestCompletionListener cronetRequestCompletionListener = this.f71680c;
        if (cronetRequestCompletionListener != null) {
            cronetRequestCompletionListener.onFailed(urlResponseInfo, cronetException);
        }
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    @Override // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onResponseStarted(org.chromium.net.UrlResponseInfo r10) throws java.lang.NumberFormatException, java.io.FileNotFoundException {
        /*
            r9 = this;
            java.lang.String r0 = "info"
            kotlin.jvm.internal.o.g(r10, r0)
            di5.p r0 = r9.f71682e
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L61
            java.util.Map r0 = r10.getAllHeaders()
            java.lang.String r3 = "Content-Length"
            java.lang.Object r0 = r0.get(r3)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L30
            int r3 = r0.size()
            if (r3 == r2) goto L20
            goto L30
        L20:
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.NumberFormatException -> L30
            java.lang.String r3 = "get(...)"
            kotlin.jvm.internal.o.f(r0, r3)     // Catch: java.lang.NumberFormatException -> L30
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.NumberFormatException -> L30
            long r3 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L30
            goto L32
        L30:
            r3 = -1
        L32:
            r5 = 2147483639(0x7ffffff7, double:1.060997891E-314)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 > 0) goto L3b
            r0 = r2
            goto L3c
        L3b:
            r0 = r1
        L3c:
            if (r0 == 0) goto L55
            r9.f71683f = r3
            rd5.u0 r0 = rd5.t0.f344539d
            com.tencent.mm.plugin.appbrand.appcache.y r4 = new com.tencent.mm.plugin.appbrand.appcache.y
            r4.<init>(r9)
            r5 = 0
            r7 = 1000(0x3e8, double:4.94E-321)
            r3 = r0
            rd5.t0 r3 = (rd5.t0) r3
            de5.c r0 = r3.d(r4, r5, r7)
            r9.f71685h = r0
            goto L61
        L55:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "The body is too large and wouldn't fit in a byte array!"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        L61:
            r10.getUrl()
            com.tencent.mm.vfs.r6 r10 = r9.f71678a
            com.tencent.mm.vfs.r6 r10 = r10.r()
            if (r10 == 0) goto L79
            boolean r0 = r10.m()
            if (r0 != 0) goto L79
            boolean r10 = r10.H()
            if (r10 == 0) goto L79
            r1 = r2
        L79:
            boolean r10 = r9.f71679b
            if (r10 != 0) goto L87
            com.tencent.mm.vfs.r6 r10 = r9.f71678a
            java.lang.String r10 = r10.o()
            boolean r2 = com.tencent.mm.vfs.w6.h(r10)
        L87:
            com.tencent.mm.vfs.r6 r10 = r9.f71678a
            java.lang.String r10 = r10.o()
            boolean r10 = com.tencent.mm.vfs.w6.e(r10)
            boolean r0 = r9.f71679b     // Catch: java.io.FileNotFoundException -> La2
            com.tencent.mm.vfs.r6 r3 = r9.f71678a     // Catch: java.io.FileNotFoundException -> La2
            com.tencent.mm.vfs.z7 r4 = r3.f199852d     // Catch: java.io.FileNotFoundException -> La2
            com.tencent.mm.vfs.z2 r3 = r3.J()     // Catch: java.io.FileNotFoundException -> La2
            java.nio.channels.WritableByteChannel r0 = com.tencent.mm.vfs.w6.M(r4, r3, r0)     // Catch: java.io.FileNotFoundException -> La2
            r9.f71681d = r0     // Catch: java.io.FileNotFoundException -> La2
            return
        La2:
            r0 = move-exception
            com.tencent.mm.vfs.r6 r3 = r9.f71678a
            java.lang.String r3 = r3.o()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r3, r1, r2, r10}
            java.lang.String r1 = "MicroMsg.ChromiumCronetDownloadCallback"
            java.lang.String r2 = "onResponseStarted fail: FileNotFoundException path: %s mkdirsRes: %b deleteRes: %b createRes: %b"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r2, r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.z.onResponseStarted(org.chromium.net.UrlResponseInfo):void");
    }

    @Override // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    public void onSucceeded(UrlResponseInfo urlResponseInfo) throws IOException {
        if (urlResponseInfo != null) {
            urlResponseInfo.getUrl();
        }
        de5.c cVar = this.f71685h;
        if (cVar != null) {
            cVar.cancel(false);
        }
        CronetRequestCompletionListener cronetRequestCompletionListener = this.f71680c;
        if (cronetRequestCompletionListener != null) {
            cronetRequestCompletionListener.onSucceeded(urlResponseInfo, null);
        }
        a();
    }

    @Override // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    public boolean shouldFollowRedirect(UrlResponseInfo urlResponseInfo, String str) {
        return true;
    }
}
