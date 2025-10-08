package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class e extends bs3.d {
    /* JADX WARN: Removed duplicated region for block: B:52:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014a  */
    @Override // bs3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(bs3.b r23, org.json.JSONObject r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cs3.e.c(bs3.b, org.json.JSONObject):void");
    }

    public final long p(String str, String str2, String str3, String str4, String str5, long j16, boolean z16, int i16, boolean z17, String str6) {
        long jB;
        SnsMethodCalculate.markStartTimeMs("startDownload", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.AddDownloadTaskStraight");
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        com.tencent.mm.plugin.downloader.model.r0 r0VarI = com.tencent.mm.plugin.downloader.model.r0.i();
        if (z17) {
            com.tencent.mm.plugin.downloader_app.model.a aVar = new com.tencent.mm.plugin.downloader_app.model.a();
            aVar.f91871a = str4;
            aVar.f91874d = str6;
            aVar.f91875e = str;
            aVar.f91876f = str2;
            aVar.f91878h = str3;
            aVar.f91873c = str5;
            aVar.f91879i = 1;
            aVar.f91883m = z16;
            aVar.f91881k = 5101;
            jB = ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).aa(aVar, d.f205754a);
        } else {
            com.tencent.mm.plugin.downloader.model.t0 t0Var = new com.tencent.mm.plugin.downloader.model.t0(null);
            t0Var.f91793g = str;
            t0Var.f91810x = str;
            t0Var.f91794h = str2;
            t0Var.f91791e = str3;
            t0Var.f91787a = str4;
            t0Var.f91795i = z16;
            t0Var.f91790d = str5;
            if (j16 > 0) {
                t0Var.f91789c = j16;
            }
            if (i16 > 0) {
                t0Var.f91792f = i16;
            } else {
                t0Var.f91792f = 1;
            }
            jB = r0VarI.b(t0Var);
        }
        l lVar = l.f205792d;
        bs3.b bVarD = d();
        SnsMethodCalculate.markStartTimeMs("getOnEvent", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
        SnsMethodCalculate.markEndTimeMs("getOnEvent", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
        lVar.g(jB, new a3(bVarD.f17736e));
        SnsMethodCalculate.markEndTimeMs("startDownload", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.AddDownloadTaskStraight");
        return jB;
    }
}
