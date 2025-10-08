package gj4;

/* loaded from: classes6.dex */
public class l2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f247420d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247421e;

    public l2(m mVar, String str) {
        this.f247421e = mVar;
        this.f247420d = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.String r0 = "html"
            gj4.m r1 = r10.f247421e
            java.lang.String r0 = gj4.m.h(r1, r0)
            r1.getClass()
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            r3 = 1
            r4 = 0
            java.lang.String r5 = "MicroMsg.JsApiHandler"
            r6 = 0
            if (r2 != 0) goto L97
            java.lang.String r2 = r10.f247420d
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r7 == 0) goto L20
            goto L97
        L20:
            com.tencent.mm.vfs.r6 r7 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.z7 r8 = com.tencent.mm.vfs.z7.a(r0)
            r7.<init>(r8)
            boolean r8 = r7.m()
            java.lang.String r9 = ""
            if (r8 != 0) goto L45
            r7.k()     // Catch: java.io.IOException -> L35
            goto L45
        L35:
            r2 = move-exception
            java.lang.String r7 = "creating file failed, filePath is "
            java.lang.String r7 = r7.concat(r0)
            com.tencent.mm.sdk.platformtools.m2.e(r5, r7, r4)
            java.lang.Object[] r7 = new java.lang.Object[r6]
            com.tencent.mm.sdk.platformtools.m2.n(r5, r2, r9, r7)
            goto L9d
        L45:
            java.io.OutputStream r7 = com.tencent.mm.vfs.w6.I(r7)     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L70
            byte[] r2 = r2.getBytes()     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            r7.write(r2)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            r2 = 13
            r7.write(r2)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            r2 = 10
            r7.write(r2)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            r7.flush()     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            r7.close()     // Catch: java.io.IOException -> L61
            goto L67
        L61:
            r2 = move-exception
            java.lang.Object[] r6 = new java.lang.Object[r6]
            com.tencent.mm.sdk.platformtools.m2.n(r5, r2, r9, r6)
        L67:
            r6 = r3
            goto L9d
        L69:
            r0 = move-exception
            r4 = r7
            goto L8a
        L6c:
            r2 = move-exception
            goto L72
        L6e:
            r0 = move-exception
            goto L8a
        L70:
            r2 = move-exception
            r7 = r4
        L72:
            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L69
            com.tencent.mm.sdk.platformtools.m2.n(r5, r2, r9, r8)     // Catch: java.lang.Throwable -> L69
            java.lang.String r2 = "write to file error"
            com.tencent.mm.sdk.platformtools.m2.s(r5, r2, r4)     // Catch: java.lang.Throwable -> L69
            if (r7 == 0) goto L9d
            r7.close()     // Catch: java.io.IOException -> L83
            goto L9d
        L83:
            r2 = move-exception
            java.lang.Object[] r7 = new java.lang.Object[r6]
            com.tencent.mm.sdk.platformtools.m2.n(r5, r2, r9, r7)
            goto L9d
        L8a:
            if (r4 == 0) goto L96
            r4.close()     // Catch: java.io.IOException -> L90
            goto L96
        L90:
            r1 = move-exception
            java.lang.Object[] r2 = new java.lang.Object[r6]
            com.tencent.mm.sdk.platformtools.m2.n(r5, r1, r9, r2)
        L96:
            throw r0
        L97:
            java.lang.String r2 = "write to file error, path is null or empty, or data is empty"
            com.tencent.mm.sdk.platformtools.m2.s(r5, r2, r4)
        L9d:
            if (r6 == 0) goto Lbf
            com.tencent.mm.plugin.webview.stub.v0 r2 = r1.f247435m
            if (r2 == 0) goto Lc4
            com.tencent.mm.ui.widget.MMWebView r1 = r1.f247423a
            if (r1 == 0) goto Lc4
            java.lang.String r1 = r1.getUrl()     // Catch: android.os.RemoteException -> Laf
            r2.O6(r3, r1, r0)     // Catch: android.os.RemoteException -> Laf
            goto Lc4
        Laf:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "uploadFileToCDN error "
            com.tencent.mm.sdk.platformtools.m2.e(r5, r1, r0)
            goto Lc4
        Lbf:
            java.lang.String r0 = "failed to write Html file"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r0, r4)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gj4.l2.run():void");
    }
}
