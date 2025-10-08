package com.tencent.mm.plugin.downloader.model;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class a1 extends z0 {
    @Override // com.tencent.mm.plugin.downloader.model.h1
    public boolean a(long j16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public long b(t0 t0Var) {
        if (x8.K0(t0Var.f91787a)) {
            return -1L;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(t0Var.f91787a));
        intent.addFlags(268435456);
        try {
            Context context = a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/downloader/model/FileDownloaderImplNormal", com.tencent.mm.plugin.appbrand.jsapi.appdownload.q.NAME, "(Lcom/tencent/mm/plugin/downloader/model/FileDownloadRequest;)J", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/downloader/model/FileDownloaderImplNormal", com.tencent.mm.plugin.appbrand.jsapi.appdownload.q.NAME, "(Lcom/tencent/mm/plugin/downloader/model/FileDownloadRequest;)J", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return 0L;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloaderImplNormal", "Add download task failed: " + e16.toString(), null);
            return -1L;
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public boolean c(long j16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public FileDownloadTaskInfo d(long j16) {
        FileDownloadTaskInfo fileDownloadTaskInfo = new FileDownloadTaskInfo();
        fileDownloadTaskInfo.f91600d = j16;
        fileDownloadTaskInfo.f91602f = -1;
        return fileDownloadTaskInfo;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public long e(os1.a aVar) {
        return 0L;
    }

    @Override // com.tencent.mm.plugin.downloader.model.h1
    public int removeDownloadTask(long j16) {
        return 1;
    }
}
