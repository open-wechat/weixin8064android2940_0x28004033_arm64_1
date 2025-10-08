package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import java.util.HashMap;

/* loaded from: classes8.dex */
public final class s implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f78925d;

    /* renamed from: e */
    public final /* synthetic */ int f78926e;

    /* renamed from: f */
    public final /* synthetic */ t f78927f;

    public s(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, t tVar) {
        this.f78925d = lVar;
        this.f78926e = i16;
        this.f78927f = tVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        int i16 = ((JsApiRequestSRFile$GetDownloadStatus) obj).f78866d;
        t tVar = this.f78927f;
        int i17 = this.f78926e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f78925d;
        if (i16 == 0) {
            HashMap map = new HashMap();
            map.put("isDownload", Boolean.TRUE);
            map.put("errCode", 1008);
            tVar.getClass();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 0);
            lVar.a(i17, tVar.t("ok", map));
            return;
        }
        if (i16 == 1) {
            HashMap map2 = new HashMap();
            map2.put("isDownload", Boolean.FALSE);
            map2.put("errCode", 1009);
            tVar.getClass();
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map2.put("errno", 0);
            lVar.a(i17, tVar.t("ok", map2));
            return;
        }
        if (i16 == 2) {
            HashMap map3 = new HashMap();
            map3.put("isDownload", Boolean.FALSE);
            map3.put("errCode", 1010);
            tVar.getClass();
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map3.put("errno", 0);
            lVar.a(i17, tVar.t("ok", map3));
            return;
        }
        if (i16 == 3) {
            HashMap map4 = new HashMap();
            map4.put("isDownload", Boolean.FALSE);
            map4.put("errCode", 1011);
            tVar.getClass();
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map4.put("errno", 0);
            lVar.a(i17, tVar.t("ok", map4));
            return;
        }
        if (i16 == 4) {
            HashMap map5 = new HashMap();
            map5.put("isDownload", Boolean.FALSE);
            map5.put("errCode", 1012);
            tVar.getClass();
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map5.put("errno", 0);
            lVar.a(i17, tVar.t("ok", map5));
            return;
        }
        if (i16 != 5) {
            return;
        }
        HashMap map6 = new HashMap();
        map6.put("isDownload", Boolean.FALSE);
        map6.put("errCode", 1013);
        tVar.getClass();
        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
        map6.put("errno", 0);
        lVar.a(i17, tVar.t("ok", map6));
    }
}
