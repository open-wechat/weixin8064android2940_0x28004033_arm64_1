package com.tencent.mm.plugin.downloader.model;

import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
class m implements com.tencent.mm.ipcinvoker.j {
    private m() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        DownloadChecker$DownloadInterceptBean downloadChecker$DownloadInterceptBean = (DownloadChecker$DownloadInterceptBean) obj;
        IPCLong iPCLong = new IPCLong();
        iPCLong.f64405d = -1L;
        if (downloadChecker$DownloadInterceptBean == null) {
            if (rVar != null) {
                rVar.a(iPCLong);
                return;
            }
            return;
        }
        if (downloadChecker$DownloadInterceptBean.f91586s) {
            com.tencent.mm.plugin.downloader_app.model.a aVar = new com.tencent.mm.plugin.downloader_app.model.a();
            aVar.f91871a = downloadChecker$DownloadInterceptBean.f91580m;
            aVar.f91872b = downloadChecker$DownloadInterceptBean.f91581n;
            aVar.f91874d = downloadChecker$DownloadInterceptBean.f91577g;
            aVar.f91873c = downloadChecker$DownloadInterceptBean.f91578h;
            aVar.f91876f = downloadChecker$DownloadInterceptBean.f91583p;
            aVar.f91877g = downloadChecker$DownloadInterceptBean.f91582o;
            aVar.f91878h = downloadChecker$DownloadInterceptBean.f91584q;
            aVar.f91884n = 1;
            aVar.f91881k = 8070;
            aVar.f91879i = downloadChecker$DownloadInterceptBean.f91585r;
            aVar.f91890t = downloadChecker$DownloadInterceptBean.f91588u.f293946d;
            iPCLong.f64405d = ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).aa(aVar, null);
        } else {
            t0 t0Var = new t0(null);
            t0Var.f91787a = downloadChecker$DownloadInterceptBean.f91580m;
            t0Var.f91788b = downloadChecker$DownloadInterceptBean.f91581n;
            String str = downloadChecker$DownloadInterceptBean.f91577g;
            t0Var.f91793g = str;
            t0Var.f91789c = downloadChecker$DownloadInterceptBean.f91582o;
            t0Var.f91794h = downloadChecker$DownloadInterceptBean.f91583p;
            t0Var.f91790d = com.tencent.mm.pluginsdk.model.app.w.m(a3.f181960a, com.tencent.mm.pluginsdk.model.app.w.g(str), null);
            t0Var.f91791e = downloadChecker$DownloadInterceptBean.f91584q;
            t0Var.f91795i = true;
            t0Var.f91796j = true;
            t0Var.f91792f = 1;
            t0Var.f91798l = 8070;
            t0Var.f91809w = downloadChecker$DownloadInterceptBean.f91588u.f293946d;
            if (downloadChecker$DownloadInterceptBean.f91585r == 1) {
                iPCLong.f64405d = r0.i().c(t0Var);
            } else {
                iPCLong.f64405d = r0.i().b(t0Var);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadChecker", " add download task result:[%d], appid[%s]\uff0cdownloaerType[%d]", Long.valueOf(iPCLong.f64405d), downloadChecker$DownloadInterceptBean.f91577g, Integer.valueOf(downloadChecker$DownloadInterceptBean.f91585r));
        if (rVar != null) {
            rVar.a(iPCLong);
        }
    }
}
