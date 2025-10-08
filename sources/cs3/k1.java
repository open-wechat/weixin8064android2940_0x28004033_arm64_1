package cs3;

import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class k1 extends bs3.d {
    /* JADX WARN: Removed duplicated region for block: B:36:0x010e  */
    @Override // bs3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(bs3.b r12, org.json.JSONObject r13) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cs3.k1.c(bs3.b, org.json.JSONObject):void");
    }

    public final void p(long j16, hx.s1 s1Var) {
        SnsMethodCalculate.markStartTimeMs("resume", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OperateDownloadTask");
        l lVar = l.f205792d;
        bs3.b bVarD = d();
        SnsMethodCalculate.markStartTimeMs("getOnEvent", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
        SnsMethodCalculate.markEndTimeMs("getOnEvent", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.JsApiEnv");
        lVar.g(j16, new a3(bVarD.f17736e));
        com.tencent.mm.plugin.downloader.model.r0 r0Var = (com.tencent.mm.plugin.downloader.model.r0) s1Var;
        boolean zW = r0Var.w(j16);
        FileDownloadTaskInfo fileDownloadTaskInfoP = r0Var.p(j16);
        m70.a aVar = m70.a.f302915a;
        String str = fileDownloadTaskInfoP != null ? fileDownloadTaskInfoP.f91601e : null;
        if (str == null) {
            str = "";
        }
        String strM = d().b().m();
        aVar.a(str, strM != null ? strM : "");
        if (zW) {
            b(l());
        } else {
            b(bs3.d.k(this, -1, "resume error", null, 4, null));
        }
        SnsMethodCalculate.markEndTimeMs("resume", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OperateDownloadTask");
    }
}
