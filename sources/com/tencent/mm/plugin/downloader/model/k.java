package com.tencent.mm.plugin.downloader.model;

import android.webkit.URLUtil;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* loaded from: classes6.dex */
public class k implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f91706d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f91707e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f91708f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f91709g;

    public k(String str, String str2, String str3, com.tencent.mm.ipcinvoker.r rVar) {
        this.f91706d = str;
        this.f91707e = str2;
        this.f91708f = str3;
        this.f91709g = rVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) throws UnsupportedEncodingException {
        js1.q qVar;
        boolean z16;
        String strEncode;
        ks1.k kVar;
        ks1.g gVar;
        ks1.c cVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadChecker", "errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        DownloadChecker$DownloadInterceptBean downloadChecker$DownloadInterceptBean = new DownloadChecker$DownloadInterceptBean();
        if (i16 == 0 && i17 == 0 && (qVar = (js1.q) oVar.f66621b.f66604a) != null) {
            int i18 = qVar.f283876f;
            String str2 = qVar.f283877g;
            js1.e eVar = qVar.f283874d;
            if (eVar == null || (kVar = eVar.f283848d) == null || (gVar = kVar.f293920f) == null || (cVar = gVar.f293903d) == null || !URLUtil.isNetworkUrl(cVar.f293866d)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadChecker", "downloadInfo is invalid", null);
                z16 = false;
            } else {
                z16 = true;
            }
            if (z16) {
                downloadChecker$DownloadInterceptBean.f91574d = true;
                downloadChecker$DownloadInterceptBean.f91575e = i18;
                downloadChecker$DownloadInterceptBean.f91576f = str2;
                ks1.k kVar2 = eVar.f283848d;
                ks1.d dVar = kVar2.f293918d;
                downloadChecker$DownloadInterceptBean.f91577g = dVar == null ? null : dVar.f293886d;
                downloadChecker$DownloadInterceptBean.f91578h = dVar == null ? null : dVar.f293887e;
                downloadChecker$DownloadInterceptBean.f91579i = dVar != null ? dVar.f293888f : null;
                ks1.g gVar2 = kVar2.f293920f;
                ks1.c cVar2 = gVar2.f293903d;
                downloadChecker$DownloadInterceptBean.f91580m = cVar2.f293866d;
                downloadChecker$DownloadInterceptBean.f91581n = cVar2.f293874o;
                downloadChecker$DownloadInterceptBean.f91582o = cVar2.f293868f;
                downloadChecker$DownloadInterceptBean.f91583p = cVar2.f293867e;
                downloadChecker$DownloadInterceptBean.f91584q = cVar2.f293869g;
                downloadChecker$DownloadInterceptBean.f91585r = cVar2.f293870h;
                downloadChecker$DownloadInterceptBean.f91586s = gVar2.f293907h;
                ks1.q qVar2 = new ks1.q();
                downloadChecker$DownloadInterceptBean.f91588u = qVar2;
                qVar2.f293946d = eVar.f283848d.f293920f.f293903d.f293877r;
            } else {
                downloadChecker$DownloadInterceptBean.f91574d = false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadChecker", "check download from net, ret: %d, confirmType: %d, appid: %s", Integer.valueOf(qVar.f283875e), Integer.valueOf(qVar.f283876f), downloadChecker$DownloadInterceptBean.f91577g);
            if (qVar.f283875e != 0) {
                downloadChecker$DownloadInterceptBean.f91574d = false;
            } else if (!downloadChecker$DownloadInterceptBean.f91574d) {
                qVar.f283875e = -2018122750;
            }
            String str3 = downloadChecker$DownloadInterceptBean.f91577g;
            String strEncode2 = this.f91706d;
            String strEncode3 = downloadChecker$DownloadInterceptBean.f91580m;
            String strValueOf = String.valueOf(qVar.f283875e);
            String str4 = this.f91707e;
            String str5 = this.f91708f;
            String strValueOf2 = String.valueOf(qVar.f283876f);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadChecker", "reportInfo, appId:[ %s ], rawDownloadUrl:[ %s ], alterDownloadUrl:[ %s ], errCode:[ %s ], mainUrl:[ %s ], source:[ %s ], confirmType:[ %s ]", str3, strEncode2, strEncode3, strValueOf, str4, str5, strValueOf2);
            try {
                if (!x8.K0(strEncode2)) {
                    strEncode2 = URLEncoder.encode(strEncode2, rv.f32703b);
                }
                if (!x8.K0(strEncode3)) {
                    strEncode3 = URLEncoder.encode(strEncode3, rv.f32703b);
                }
            } catch (UnsupportedEncodingException unused) {
            }
            if (x8.K0(str4)) {
                strEncode = str4;
            } else {
                strEncode = str4;
                try {
                    strEncode = URLEncoder.encode(strEncode, rv.f32703b);
                } catch (UnsupportedEncodingException unused2) {
                }
            }
            td0.b bVarA = td0.b.a(16749, str3, strEncode2, strEncode3, strValueOf, strEncode, str5, strValueOf2);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.e(bVarA.f363623a, bVarA.f363624b, true, false);
        } else {
            downloadChecker$DownloadInterceptBean.f91574d = false;
        }
        com.tencent.mm.ipcinvoker.r rVar = this.f91709g;
        if (rVar != null) {
            rVar.a(downloadChecker$DownloadInterceptBean);
        }
        return 0;
    }
}
