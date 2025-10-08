package com.tencent.mm.plugin.webview.luggage;

import com.tencent.mm.plugin.webview.luggage.DownloadProgressImageView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DownloadProgressImageView.GetDownloadWidgeInfoTask f172140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DownloadProgressImageView f172141e;

    public e(DownloadProgressImageView downloadProgressImageView, DownloadProgressImageView.GetDownloadWidgeInfoTask getDownloadWidgeInfoTask) {
        this.f172141e = downloadProgressImageView;
        this.f172140d = getDownloadWidgeInfoTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        DownloadProgressImageView.GetDownloadWidgeInfoTask getDownloadWidgeInfoTask = this.f172140d;
        getDownloadWidgeInfoTask.r();
        ArrayList arrayList = getDownloadWidgeInfoTask.f172078f;
        DownloadProgressImageView downloadProgressImageView = this.f172141e;
        downloadProgressImageView.f172071h = arrayList;
        DownloadProgressImageView.p(downloadProgressImageView);
    }
}
