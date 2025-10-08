package com.tencent.mm.plugin.wepkg.model;

import com.tencent.mm.plugin.wepkg.downloader.WePkgDownloader$IWepkgUpdateCallback$RetCode;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes6.dex */
public class s0 extends a {

    /* renamed from: b */
    public final /* synthetic */ String f178250b;

    /* renamed from: c */
    public final /* synthetic */ List f178251c;

    /* renamed from: d */
    public final /* synthetic */ boolean f178252d;

    /* renamed from: e */
    public final /* synthetic */ p0 f178253e;

    public s0(p0 p0Var, String str, List list, boolean z16) {
        this.f178253e = p0Var;
        this.f178250b = str;
        this.f178251c = list;
        this.f178252d = z16;
    }

    @Override // com.tencent.mm.plugin.wepkg.model.a
    public void a(BaseWepkgProcessTask baseWepkgProcessTask) {
        Object obj = this.f178178a;
        boolean z16 = obj instanceof WepkgPreloadFile;
        boolean z17 = this.f178252d;
        List list = this.f178251c;
        String str = this.f178250b;
        p0 p0Var = this.f178253e;
        if (!z16 || !(baseWepkgProcessTask instanceof WepkgDownloadProcessTask)) {
            m2.j("MicroMsg.Wepkg.WepkgUpdater", "object instanceof  WepkgPreloadFile is false", null);
            p0Var.c(str, list, z17);
            return;
        }
        WepkgDownloadProcessTask wepkgDownloadProcessTask = (WepkgDownloadProcessTask) baseWepkgProcessTask;
        WepkgPreloadFile wepkgPreloadFile = (WepkgPreloadFile) obj;
        if (wepkgDownloadProcessTask.f178144t != WePkgDownloader$IWepkgUpdateCallback$RetCode.OK || x8.K0(wepkgDownloadProcessTask.f178143s)) {
            m2.j("MicroMsg.Wepkg.WepkgUpdater", "download, errCode:%s,  to loop", wepkgDownloadProcessTask.f178144t);
            p0Var.c(str, list, z17);
            return;
        }
        String str2 = wepkgPreloadFile.f178147e;
        String str3 = wepkgPreloadFile.f178150h;
        String str4 = wepkgDownloadProcessTask.f178143s;
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178127h = 4002;
        WepkgPreloadFile wepkgPreloadFile2 = wepkgCrossProcessTask.f178131o;
        wepkgPreloadFile2.f178147e = str2;
        wepkgPreloadFile2.f178150h = str3;
        wepkgPreloadFile2.f178149g = str4;
        wepkgPreloadFile2.f178156q = true;
        if (a3.q()) {
            wepkgCrossProcessTask.w();
        } else {
            wepkgCrossProcessTask.e();
        }
        p0Var.c(str, list, z17);
    }
}
