package com.tencent.mm.plugin.appbrand.appcache.predownload;

import com.tencent.mm.autogen.mmdata.rpt.WeAppQualitySytemPreDownloadCodeCgiStruct;
import com.tencent.mm.plugin.appbrand.service.l5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.cz4;
import wq4.f66;

/* loaded from: classes4.dex */
public final class l implements e65.f {

    /* renamed from: a */
    public final /* synthetic */ o f71467a;

    /* renamed from: b */
    public final /* synthetic */ boolean f71468b;

    public l(o oVar, boolean z16) {
        this.f71467a = oVar;
        this.f71468b = z16;
    }

    @Override // e65.f
    public void a(Object obj) {
        LinkedList linkedList;
        f66 f66Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        l5 l5Var = l5.Fail_SvrConnectFail;
        o oVar = this.f71467a;
        if (fVar == null) {
            m2.j(oVar.f71479r, "onCgiBack NULL result", null);
            d0.f71356a.a(oVar.f71485x, l5Var);
            return;
        }
        String str = oVar.f71479r;
        StringBuilder sb6 = new StringBuilder("onCgiBack appId:");
        String str2 = oVar.f71475n;
        sb6.append(str2);
        sb6.append(" moduleName:");
        sb6.append(oVar.f71478q);
        sb6.append(", errType[");
        sb6.append(fVar.f66520a);
        sb6.append("], errCode[");
        sb6.append(fVar.f66521b);
        sb6.append("], errMsg[");
        sb6.append(fVar.f66522c);
        sb6.append("], dealPluginOnly[");
        boolean z16 = this.f71468b;
        sb6.append(z16);
        sb6.append("], splitPluginCode:[true]");
        m2.j(str, sb6.toString(), null);
        oVar.f71484w = System.currentTimeMillis();
        if (ha1.a.b(fVar)) {
            LinkedList linkedList2 = new LinkedList();
            cz4 cz4Var = (cz4) fVar.f66523d;
            if (cz4Var != null && (f66Var = cz4Var.f396904d) != null) {
                linkedList2.add(f66Var);
            }
            cz4 cz4Var2 = (cz4) fVar.f66523d;
            if (cz4Var2 != null && (linkedList = cz4Var2.f396905e) != null) {
                linkedList2.addAll(linkedList);
            }
            m2.j(oVar.f71479r, "cmdList size:[" + linkedList2.size() + ']', null);
            o.f71473y.a(linkedList2, z16);
            z0.a(linkedList2, oVar);
        } else {
            d0.f71356a.a(oVar.f71485x, l5Var);
        }
        WeAppQualitySytemPreDownloadCodeCgiStruct weAppQualitySytemPreDownloadCodeCgiStruct = new WeAppQualitySytemPreDownloadCodeCgiStruct();
        weAppQualitySytemPreDownloadCodeCgiStruct.f59903d = weAppQualitySytemPreDownloadCodeCgiStruct.b("UserName", oVar.f71474m, true);
        weAppQualitySytemPreDownloadCodeCgiStruct.f59904e = weAppQualitySytemPreDownloadCodeCgiStruct.b("AppId", str2, true);
        weAppQualitySytemPreDownloadCodeCgiStruct.f59905f = oVar.f71482u;
        weAppQualitySytemPreDownloadCodeCgiStruct.f59907h = oVar.f71477p;
        long j16 = oVar.f71484w;
        long j17 = oVar.f71483v;
        weAppQualitySytemPreDownloadCodeCgiStruct.f59906g = j16 - j17;
        weAppQualitySytemPreDownloadCodeCgiStruct.f59908i = j17;
        weAppQualitySytemPreDownloadCodeCgiStruct.f59909j = j16;
        weAppQualitySytemPreDownloadCodeCgiStruct.f59910k = fVar.f66520a;
        weAppQualitySytemPreDownloadCodeCgiStruct.f59911l = com.tencent.mm.plugin.appbrand.report.quality.s.c();
        weAppQualitySytemPreDownloadCodeCgiStruct.k();
    }
}
