package com.tencent.mm.plugin.downloader.intentservice;

import android.app.IntentService;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.tencent.mm.R;
import s3.j0;

/* loaded from: classes8.dex */
public class DownloadFileService extends IntentService {

    /* renamed from: d, reason: collision with root package name */
    public ResultReceiver f91551d;

    /* renamed from: e, reason: collision with root package name */
    public int f91552e;

    /* renamed from: f, reason: collision with root package name */
    public int f91553f;

    public DownloadFileService() {
        super("com.tencent.mm.plugin.downloader.intentservice.DownloadFileService");
    }

    public final void a(int i16) {
        Bundle bundle = new Bundle();
        int i17 = (int) ((this.f91552e * 100) / i16);
        if (i17 > this.f91553f) {
            bundle.putInt("progress", i17);
            this.f91551d.send(4657, bundle);
            this.f91553f = i17;
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
        j0 j0Var = new j0(this, "reminder_channel_id");
        j0Var.g("Something Download");
        j0Var.f("Download in progress");
        j0Var.B.icon = R.drawable.icon;
        startForeground(4657, j0Var.c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01b3 A[Catch: IOException -> 0x01af, TRY_LEAVE, TryCatch #9 {IOException -> 0x01af, blocks: (B:94:0x01ab, B:98:0x01b3), top: B:114:0x01ab }] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v7, types: [com.tencent.mm.vfs.z7] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.tencent.mm.vfs.b3] */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.lang.String] */
    @Override // android.app.IntentService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onHandleIntent(android.content.Intent r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.downloader.intentservice.DownloadFileService.onHandleIntent(android.content.Intent):void");
    }
}
