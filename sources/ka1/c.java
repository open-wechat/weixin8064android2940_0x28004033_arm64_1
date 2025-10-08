package ka1;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ia1.b0;
import ia1.j0;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes8.dex */
public class c implements CronetLogic.CronetTaskCallback {

    /* renamed from: a */
    public final /* synthetic */ de5.b f287914a;

    /* renamed from: b */
    public final /* synthetic */ d f287915b;

    /* renamed from: c */
    public final /* synthetic */ e f287916c;

    public c(e eVar, de5.b bVar, d dVar) {
        this.f287916c = eVar;
        this.f287914a = bVar;
        this.f287915b = dVar;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveChunkedData(CronetLogic.ChunkedData chunkedData, long j16) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public int onCronetReceiveHeader(CronetLogic.ResponseHeader responseHeader, int i16, String str) throws JSONException {
        Integer numValueOf = Integer.valueOf(i16);
        e eVar = this.f287916c;
        m2.j("MicroMsg.AppBrandNetworkUploadWorker", "cronet file upload onCronetReceiveHeader status %d,protocol %s,taskid:%s,CronetRequestId:%s", numValueOf, str, eVar.f287935w, eVar.f287937y);
        JSONObject jSONObjectD = j0.d(CronetLogic.getHeaderList(responseHeader), 2);
        try {
            if (!x8.K0(str)) {
                jSONObjectD.put("protocol", str);
            }
        } catch (JSONException e16) {
            m2.n("MicroMsg.AppBrandNetworkUploadWorker", e16, "JSONException: upload onCronetReceiveHeader put protocol error", new Object[0]);
        }
        ((b0) eVar.f287921f).d(jSONObjectD);
        return 0;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveUploadProgress(long j16, long j17) {
        if (j0.E(this.f287916c.f287920e)) {
            e eVar = this.f287916c;
            m2.s("MicroMsg.AppBrandNetworkUploadWorker", "onCronetReceiveUploadProgress shouldStopTask taskid %s,CronetRequestId:%s", eVar.f287935w, eVar.f287937y);
            if (this.f287916c.f287923h) {
                m2.e("MicroMsg.AppBrandNetworkUploadWorker", "onCronetReceiveUploadProgress already callback", null);
            } else {
                this.f287916c.f287923h = true;
                CronetLogic.cancelCronetTask(this.f287916c.f287937y);
                e eVar2 = this.f287916c;
                ((b0) eVar2.f287921f).a(eVar2.f287927o, eVar2.f287925m, "fail:network interrupted error", 600003);
            }
            de5.b bVar = this.f287914a;
            if (bVar != null) {
                bVar.b();
                m2.j("MicroMsg.AppBrandNetworkUploadWorker", "cronet onCronetReceiveUploadProgress shouldStopTask TimerTask cancel", null);
                return;
            }
            return;
        }
        if (j17 <= 0 || !this.f287916c.f287922g) {
            return;
        }
        if (j17 > 0) {
            if (j16 > j17) {
                this.f287915b.f287917a = 100;
            } else {
                this.f287915b.f287917a = (int) ((100 * j16) / j17);
            }
            d dVar = this.f287915b;
            int i16 = dVar.f287918b;
            int i17 = dVar.f287917a;
            if (i16 != i17) {
                e eVar3 = this.f287916c;
                f fVar = eVar3.f287921f;
                ((b0) fVar).e(eVar3.f287927o, eVar3.f287925m, i17, j16, j17);
                d dVar2 = this.f287915b;
                dVar2.f287918b = dVar2.f287917a;
            }
        } else {
            e eVar4 = this.f287916c;
            f fVar2 = eVar4.f287921f;
            ((b0) fVar2).e(eVar4.f287927o, eVar4.f287925m, this.f287915b.f287917a, j16, 0L);
        }
        if (this.f287915b.f287917a == 100) {
            m2.j("MicroMsg.AppBrandNetworkUploadWorker", "cronet upload size %d, totalSize %d, percent = %d", Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(this.f287915b.f287917a));
        }
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetTaskCompleted(String str, CronetLogic.CronetTaskResult cronetTaskResult, String str2) {
        de5.b bVar = this.f287914a;
        if (bVar != null) {
            bVar.b();
        }
        ((t0) t0.f344539d).g(new b(this, cronetTaskResult));
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onDownloadProgressChanged(String str, CronetLogic.CronetDownloadProgress cronetDownloadProgress) {
    }
}
