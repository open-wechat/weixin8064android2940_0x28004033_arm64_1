package com.tencent.mm.plugin.webview.luggage;

import android.os.Bundle;
import com.tencent.mm.plugin.webview.luggage.DownloadProgressImageView;

/* loaded from: classes12.dex */
public class d implements hx.j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DownloadProgressImageView f172126a;

    public d(DownloadProgressImageView downloadProgressImageView) {
        this.f172126a = downloadProgressImageView;
    }

    public void a(Bundle bundle) {
        if (bundle.getBoolean("downloadInWidget")) {
            int i16 = bundle.getInt("event");
            int i17 = bundle.getInt("state");
            String string = bundle.getString("appId");
            int i18 = bundle.getInt("progress");
            DownloadProgressImageView.DownloadTaskInfo downloadTaskInfo = new DownloadProgressImageView.DownloadTaskInfo();
            downloadTaskInfo.f172075d = string;
            downloadTaskInfo.f172076e = i17;
            downloadTaskInfo.f172077f = i18;
            DownloadProgressImageView downloadProgressImageView = this.f172126a;
            if (i16 == 1 || i16 == 7) {
                if (downloadProgressImageView.f172071h.contains(downloadTaskInfo)) {
                    DownloadProgressImageView.DownloadTaskInfo downloadTaskInfo2 = (DownloadProgressImageView.DownloadTaskInfo) downloadProgressImageView.f172071h.get(downloadProgressImageView.f172071h.indexOf(downloadTaskInfo));
                    downloadTaskInfo2.f172076e = i17;
                    downloadTaskInfo2.f172077f = i18;
                } else {
                    downloadProgressImageView.f172071h.add(0, downloadTaskInfo);
                }
            } else if (i16 == 4 || i16 == 9) {
                downloadProgressImageView.f172071h.remove(downloadTaskInfo);
            } else {
                int iIndexOf = downloadProgressImageView.f172071h.indexOf(downloadTaskInfo);
                if (iIndexOf != -1) {
                    DownloadProgressImageView.DownloadTaskInfo downloadTaskInfo3 = (DownloadProgressImageView.DownloadTaskInfo) downloadProgressImageView.f172071h.get(iIndexOf);
                    downloadTaskInfo3.f172076e = i17;
                    downloadTaskInfo3.f172077f = i18;
                }
            }
            downloadProgressImageView.post(new c(this));
        }
    }
}
