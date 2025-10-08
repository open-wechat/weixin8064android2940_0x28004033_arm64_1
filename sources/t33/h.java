package t33;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import l23.h0;
import org.json.JSONException;
import org.json.JSONObject;
import q23.b1;
import rd5.t0;

/* loaded from: classes8.dex */
public class h implements CronetLogic.CronetTaskCallback {

    /* renamed from: a */
    public final /* synthetic */ de5.b f360571a;

    /* renamed from: b */
    public final /* synthetic */ i f360572b;

    /* renamed from: c */
    public final /* synthetic */ j f360573c;

    public h(j jVar, de5.b bVar, i iVar) {
        this.f360573c = jVar;
        this.f360571a = bVar;
        this.f360572b = iVar;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveChunkedData(CronetLogic.ChunkedData chunkedData, long j16) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public int onCronetReceiveHeader(CronetLogic.ResponseHeader responseHeader, int i16, String str) throws JSONException, NumberFormatException {
        long j16;
        Integer numValueOf = Integer.valueOf(i16);
        j jVar = this.f360573c;
        m2.j("MicroMsg.MagicBrushDownloadWorker", "cronet file download onCronetReceiveHeader status %d,protocol %s,taskid:%s,CronetRequestId:%s", numValueOf, str, jVar.f360589t, jVar.f360590u);
        Map<String, List<String>> headerList = CronetLogic.getHeaderList(responseHeader);
        JSONObject jSONObject = new JSONObject();
        if (headerList != null) {
            for (Map.Entry<String, List<String>> entry : headerList.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (!x8.K0(key) && value != null && !value.isEmpty()) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(value.get(0));
                    for (int i17 = 1; i17 < value.size(); i17++) {
                        sb6.append(",");
                        sb6.append(value.get(i17));
                    }
                    try {
                        jSONObject.put(key, sb6.toString());
                    } catch (JSONException e16) {
                        m2.n("MicroMsg.MagicBrushNetworkUtil", e16, "JSONException: getHeaderJsonObject put header error", new Object[0]);
                    }
                }
            }
        }
        try {
            if (!x8.K0(str)) {
                jSONObject.put("protocol", str);
            }
        } catch (JSONException e17) {
            m2.n("MicroMsg.MagicBrushDownloadWorker", e17, "JSONException: download onCronetReceiveHeader put protocol error", new Object[0]);
        }
        this.f360573c.f360578f.a(jSONObject, i16);
        Iterator<Map.Entry<String, List<String>>> it = headerList.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                j16 = 0;
                break;
            }
            Map.Entry<String, List<String>> next = it.next();
            String key2 = next.getKey();
            List<String> value2 = next.getValue();
            if (!x8.K0(key2) && value2 != null && !value2.isEmpty()) {
                if (key2.equals("Content-Length")) {
                    m2.j("MicroMsg.MagicBrushDownloadWorker", "onCronetReceiveHeader Content-Length:%s", value2.get(0));
                    j16 = Long.parseLong(value2.get(0));
                    break;
                }
                if (key2.equals("content-length")) {
                    m2.j("MicroMsg.MagicBrushDownloadWorker", "onCronetReceiveHeader content-length:%s", value2.get(0));
                    j16 = Long.parseLong(value2.get(0));
                    break;
                }
            }
        }
        m2.j("MicroMsg.MagicBrushDownloadWorker", "cronet onCronetReceiveHeader contentLength:%d", Long.valueOf(j16));
        if (j16 <= 0 || this.f360573c.f360587r <= 0 || j16 <= this.f360573c.f360587r) {
            return 0;
        }
        m2.j("MicroMsg.MagicBrushDownloadWorker", "onCronetReceiveHeader before actually read stream, contentLength %d exceed limit", Long.valueOf(j16));
        if (this.f360573c.f360580h) {
            m2.e("MicroMsg.MagicBrushDownloadWorker", "cronet onCronetReceiveHeader max file size already callback", null);
        } else {
            this.f360573c.f360580h = true;
            CronetLogic.cancelCronetTask(this.f360573c.f360590u);
            j jVar2 = this.f360573c;
            jVar2.f360578f.d(jVar2.f360583n, jVar2.f360582m, "fail:exceed max file size", 303301);
        }
        de5.b bVar = this.f360571a;
        if (bVar == null) {
            return -1;
        }
        bVar.b();
        m2.j("MicroMsg.MagicBrushDownloadWorker", "cronet onCronetReceiveHeader exceed max file size TimerTask cancel", null);
        return -1;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveUploadProgress(long j16, long j17) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetTaskCompleted(String str, CronetLogic.CronetTaskResult cronetTaskResult, String str2) {
        Integer numValueOf = Integer.valueOf(cronetTaskResult.errorCode);
        String str3 = cronetTaskResult.errorMsg;
        Integer numValueOf2 = Integer.valueOf(cronetTaskResult.statusCode);
        Long lValueOf = Long.valueOf(cronetTaskResult.totalReceiveByte);
        j jVar = this.f360573c;
        m2.j("MicroMsg.MagicBrushDownloadWorker", "onCronetTaskCompleted errorCode:%d,errorMsg:%s,statusCode:%d,totalReceiveByte:%d,taskid:%s,CronetRequestId:%s,fileKey:%s", numValueOf, str3, numValueOf2, lValueOf, jVar.f360589t, jVar.f360590u, str);
        de5.b bVar = this.f360571a;
        if (bVar != null) {
            bVar.b();
        }
        ((t0) t0.f344539d).g(new g(this, cronetTaskResult));
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onDownloadProgressChanged(String str, CronetLogic.CronetDownloadProgress cronetDownloadProgress) {
        int i16;
        j jVar = this.f360573c;
        h0 h0Var = jVar.f360577e;
        if (h0Var != null && ((i16 = ((b1) h0Var).D) == 8 || i16 == 16)) {
            m2.s("MicroMsg.MagicBrushDownloadWorker", "onDownloadProgressChanged shouldStopTask fileKey:%s,taskid %s,CronetRequestId:%s", str, jVar.f360589t, jVar.f360590u);
            if (this.f360573c.f360580h) {
                m2.e("MicroMsg.MagicBrushDownloadWorker", "onDownloadProgressChanged already callback", null);
            } else {
                this.f360573c.f360580h = true;
                CronetLogic.cancelCronetTask(this.f360573c.f360590u);
                j jVar2 = this.f360573c;
                jVar2.f360578f.d(jVar2.f360583n, jVar2.f360582m, "fail:network interrupted error", 300003);
            }
            de5.b bVar = this.f360571a;
            if (bVar != null) {
                bVar.b();
                m2.j("MicroMsg.MagicBrushDownloadWorker", "cronet onDownloadProgressChanged shouldStopTask TimerTask cancel", null);
                return;
            }
            return;
        }
        if (cronetDownloadProgress.currentWriteByte > 0 && jVar.f360587r > 0 && (cronetDownloadProgress.currentWriteByte > this.f360573c.f360587r || cronetDownloadProgress.totalByte > this.f360573c.f360587r)) {
            if (this.f360573c.f360580h) {
                m2.e("MicroMsg.MagicBrushDownloadWorker", "cronet onDownloadProgressChanged max file size already callback", null);
                return;
            }
            Long lValueOf = Long.valueOf(cronetDownloadProgress.currentWriteByte);
            Long lValueOf2 = Long.valueOf(cronetDownloadProgress.totalByte);
            j jVar3 = this.f360573c;
            m2.j("MicroMsg.MagicBrushDownloadWorker", "onDownloadProgressChanged currentWriteByte %d or progress.totalByte %d exceed limit,fileKey:%s,taskid %s,CronetRequestId:%s", lValueOf, lValueOf2, str, jVar3.f360589t, jVar3.f360590u);
            this.f360573c.f360580h = true;
            CronetLogic.cancelCronetTask(this.f360573c.f360590u);
            j jVar4 = this.f360573c;
            jVar4.f360578f.d(jVar4.f360583n, jVar4.f360582m, "fail:exceed max file size", 303301);
            de5.b bVar2 = this.f360571a;
            if (bVar2 != null) {
                bVar2.b();
                m2.j("MicroMsg.MagicBrushDownloadWorker", "cronet onDownloadProgressChanged exceed max file size TimerTask cancel", null);
                return;
            }
            return;
        }
        if (cronetDownloadProgress.totalByte <= 0 || !this.f360573c.f360579g) {
            return;
        }
        long j16 = cronetDownloadProgress.totalByte;
        if (j16 > 0) {
            long j17 = cronetDownloadProgress.currentWriteByte;
            if (j17 > j16) {
                this.f360572b.f360574a = 100;
            } else {
                this.f360572b.f360574a = (int) ((100 * j17) / j16);
            }
            i iVar = this.f360572b;
            int i17 = iVar.f360575b;
            int i18 = iVar.f360574a;
            if (i17 != i18) {
                j jVar5 = this.f360573c;
                jVar5.f360578f.f(jVar5.f360583n, jVar5.f360582m, i18, j17, j16);
                i iVar2 = this.f360572b;
                iVar2.f360575b = iVar2.f360574a;
            }
        } else {
            j jVar6 = this.f360573c;
            jVar6.f360578f.f(jVar6.f360583n, jVar6.f360582m, this.f360572b.f360574a, cronetDownloadProgress.currentWriteByte, 0L);
        }
        if (this.f360572b.f360574a == 100) {
            m2.j("MicroMsg.MagicBrushDownloadWorker", "cronet download size %d, totalSize %d, percent = %d", Long.valueOf(cronetDownloadProgress.currentWriteByte), Long.valueOf(cronetDownloadProgress.totalByte), Integer.valueOf(this.f360572b.f360574a));
        }
    }
}
