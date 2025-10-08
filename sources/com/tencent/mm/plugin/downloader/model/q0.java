package com.tencent.mm.plugin.downloader.model;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ os1.a f91755d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f91756e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f91757f;

    public q0(r0 r0Var, os1.a aVar, boolean z16) {
        this.f91757f = r0Var;
        this.f91755d = aVar;
        this.f91756e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        PendingIntent broadcast;
        os1.a aVar = this.f91755d;
        int i16 = aVar.field_fileType;
        r0 r0Var = this.f91757f;
        if (i16 == 1 || i16 == 5) {
            String str = aVar.field_filePath;
            r0Var.getClass();
            Intent intent = new Intent();
            Context context = a3.f181960a;
            intent.setClass(context, FileDownloadPendingReceive.class);
            if (aVar.field_fileType == 5) {
                intent.putExtra(FileDownloadService.f91596n, 4);
            } else {
                intent.putExtra(FileDownloadService.f91596n, 3);
            }
            intent.putExtra(FileDownloadService.f91597o, str);
            intent.putExtra(FileDownloadService.f91598p, aVar.field_md5);
            intent.putExtra("downloadId", aVar.field_downloadId);
            broadcast = PendingIntent.getBroadcast(context, (int) System.currentTimeMillis(), intent, eo.g0.a(0));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "onDownloadSuccess field_fileType[%d]", Integer.valueOf(i16));
            broadcast = null;
        }
        if (aVar.field_fileType == 5) {
            r0Var.y(aVar.field_appId, aVar.field_notificationTitle, a3.f181960a.getString(R.string.ndc), broadcast);
        } else if (aVar.field_showNotification && !x8.K0(aVar.field_notificationTitle)) {
            r0Var.y(aVar.field_appId, aVar.field_notificationTitle, a3.f181960a.getString(R.string.cej), broadcast);
        } else if (aVar.field_showNotification && x8.K0(aVar.field_fileName)) {
            r0Var.y(aVar.field_appId, a3.f181960a.getString(R.string.cej), "", broadcast);
        } else if (aVar.field_showNotification && !x8.K0(aVar.field_fileName)) {
            r0Var.y(aVar.field_appId, aVar.field_fileName, a3.f181960a.getString(R.string.cej), broadcast);
        }
        if (aVar.field_autoInstall && aVar.field_fileType == 1 && !aVar.field_reserveInWifi) {
            r0Var.getClass();
            if (x8.K0(aVar.field_filePath)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileDownloadManager", "installApk, path is null", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileDownloadManager", "APK File Path: %s", aVar.field_filePath);
                rs1.l.a(aVar.field_downloadId, true, null);
            }
        }
        r0Var.f91768f.d(aVar.field_downloadId, aVar.field_filePath, this.f91756e);
    }
}
