package com.tencent.mm.plugin.downloader.model;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.wx_extension.service.MainProcessIPCService;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.ui.MMActivity;
import com.tencent.xweb.WebView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DownloadChecker$DownloadInterceptBean f91687d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f91688e;

    public i(j jVar, DownloadChecker$DownloadInterceptBean downloadChecker$DownloadInterceptBean) {
        this.f91688e = jVar;
        this.f91687d = downloadChecker$DownloadInterceptBean;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebView webView;
        Context context;
        WeakReference weakReference = this.f91688e.f91692d;
        if (weakReference == null || weakReference.get() == null) {
            webView = null;
            context = null;
        } else {
            webView = (WebView) this.f91688e.f91692d.get();
            context = webView != null ? webView.getContext() : null;
        }
        DownloadChecker$DownloadInterceptBean downloadChecker$DownloadInterceptBean = this.f91687d;
        if (downloadChecker$DownloadInterceptBean == null || !downloadChecker$DownloadInterceptBean.f91574d) {
            if (webView != null) {
                webView.loadUrl(this.f91688e.f91693e);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadChecker", "reload apk", null);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadChecker", "confirm type: %d", Integer.valueOf(downloadChecker$DownloadInterceptBean.f91575e));
        if (context == null) {
            context = a3.f181960a;
        }
        Context context2 = context;
        DownloadChecker$DownloadInterceptBean downloadChecker$DownloadInterceptBean2 = this.f91687d;
        int i16 = downloadChecker$DownloadInterceptBean2.f91575e;
        if (i16 == 0) {
            if (!w4.s(a3.f181960a)) {
                Context context3 = a3.f181960a;
                co.a.makeText(context3, context3.getString(R.string.f48053fm1), 0).show();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadChecker", "startDownload fail, network not ready", null);
                return;
            } else if (w4.y(a3.f181960a) || !(context2 instanceof MMActivity) || ((MMActivity) context2).isFinishing()) {
                com.tencent.mm.ipcinvoker.d0.d(MainProcessIPCService.f64459e, this.f91687d, m.class, new d(this));
                return;
            } else {
                tw4.e1.C(context2, a3.f181964e.getString(R.string.l5x), a3.f181964e.getString(R.string.l5y), a3.f181964e.getString(R.string.l5q), a3.f181964e.getString(R.string.f46319sg), false, new g(this), new h(this), R.color.aaq);
                return;
            }
        }
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadChecker", "coonfirm url: %s", downloadChecker$DownloadInterceptBean2.f91576f);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context2, "com.tencent.mm.plugin.webview.ui.tools.WebViewDownloadUI");
        intent.putExtra("task_name", this.f91687d.f91578h);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.f91687d.f91578h);
        intent.putExtra("thumb_url", this.f91687d.f91579i);
        intent.putExtra("task_url", this.f91687d.f91580m);
        intent.putExtra("alternative_url", this.f91687d.f91581n);
        intent.putExtra("task_size", this.f91687d.f91582o);
        intent.putExtra("file_md5", this.f91687d.f91584q);
        intent.putExtra("fileType", 1);
        intent.putExtra("appid", this.f91687d.f91577g);
        intent.putExtra("package_name", this.f91687d.f91583p);
        if (webView != null) {
            intent.putExtra("page_url", webView.getUrl());
        }
        intent.putExtra("page_scene", -1);
        intent.putExtra("task_scene", 8070);
        intent.addFlags(268435456);
        Context context4 = a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context4, arrayList.toArray(), "com/tencent/mm/plugin/downloader/model/DownloadChecker$1$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context4.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context4, "com/tencent/mm/plugin/downloader/model/DownloadChecker$1$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
