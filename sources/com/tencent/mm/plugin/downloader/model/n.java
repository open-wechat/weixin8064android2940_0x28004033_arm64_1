package com.tencent.mm.plugin.downloader.model;

import android.os.Bundle;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes4.dex */
class n implements com.tencent.mm.ipcinvoker.j {
    private n() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        DownloadChecker$DownloadInterceptBean downloadChecker$DownloadInterceptBean = new DownloadChecker$DownloadInterceptBean();
        if (bundle == null) {
            downloadChecker$DownloadInterceptBean.f91574d = false;
            if (rVar != null) {
                rVar.a(downloadChecker$DownloadInterceptBean);
                return;
            }
            return;
        }
        String string = bundle.getString("download_url");
        String string2 = bundle.getString("main_url");
        String string3 = bundle.getString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        if (x8.K0(string)) {
            downloadChecker$DownloadInterceptBean.f91574d = false;
            if (rVar != null) {
                rVar.a(downloadChecker$DownloadInterceptBean);
                return;
            }
            return;
        }
        js1.p pVar = new js1.p();
        pVar.f283871d = string;
        pVar.f283872e = string2;
        pVar.f283873f = string3;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = pVar;
        lVar.f66575b = new js1.q();
        lVar.f66576c = "/cgi-bin/mmgame-bin/getdownloadinterceptinfo";
        lVar.f66577d = 2884;
        c3.d(lVar.a(), new k(string, string2, string3, rVar), false);
    }
}
