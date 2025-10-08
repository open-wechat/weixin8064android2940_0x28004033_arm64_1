package com.tencent.mm.plugin.downloader.model;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.ipcinvoker.wx_extension.service.MainProcessIPCService;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.xweb.WebView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import vj.w6;

/* loaded from: classes6.dex */
public abstract class o {
    public static boolean a(String str, String str2, WebView webView) {
        List listAa;
        if (x8.K0(str) || com.tencent.mm.sdk.platformtools.a0.c()) {
            return false;
        }
        String strGroup = null;
        try {
            listAa = ((a20.e) ((b20.i) bv4.n0.c(b20.i.class))).aa();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DownloadChecker", "err: %s", e16.getMessage());
        }
        if (x8.L0(listAa)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadChecker", "raw check url: [ %s ], no regex to intercept", str);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadChecker", "raw check url: [ %s ], have (%d) regexes to intercept", str, Integer.valueOf(listAa.size()));
        Iterator it = listAa.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            Matcher matcher = Pattern.compile(str3).matcher(str.trim());
            if (matcher.find()) {
                strGroup = matcher.group();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadChecker", "match the regex: %s", str3);
                break;
            }
        }
        if (x8.K0(strGroup)) {
            return false;
        }
        if (!((w6) rg0.j1.s(w6.class)).isTeenMode()) {
            WeakReference weakReference = new WeakReference(webView);
            Bundle bundle = new Bundle();
            bundle.putString("download_url", strGroup);
            bundle.putString("main_url", webView.getUrl());
            bundle.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str2);
            com.tencent.mm.ipcinvoker.d0.d(MainProcessIPCService.f64459e, bundle, n.class, new j(weakReference, str));
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadChecker", "checkDownload isTeenMode and ignore downloadUrl: %s", strGroup);
        if (webView != null && webView.getContext() != null) {
            fa0.e eVar = (fa0.e) bv4.n0.c(fa0.e.class);
            Context context = webView.getContext();
            ((ea0.e) eVar).getClass();
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(context);
        }
        return true;
    }
}
