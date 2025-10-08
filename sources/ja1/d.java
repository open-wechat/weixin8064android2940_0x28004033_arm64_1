package ja1;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ia1.j0;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes8.dex */
public class d implements CronetLogic.CronetTaskCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ de5.b f278788a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f278789b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f278790c;

    public d(f fVar, de5.b bVar, e eVar) {
        this.f278790c = fVar;
        this.f278788a = bVar;
        this.f278789b = eVar;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveChunkedData(CronetLogic.ChunkedData chunkedData, long j16) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public int onCronetReceiveHeader(CronetLogic.ResponseHeader responseHeader, int i16, String str) throws JSONException, NumberFormatException {
        long j16;
        Integer numValueOf = Integer.valueOf(i16);
        f fVar = this.f278790c;
        m2.j("MicroMsg.AppBrandDownloadWorker", "cronet file download onCronetReceiveHeader status %d,protocol %s,taskid:%s,CronetRequestId:%s", numValueOf, str, fVar.f278808v, fVar.f278810x);
        Map<String, List<String>> headerList = CronetLogic.getHeaderList(responseHeader);
        JSONObject jSONObjectD = j0.d(headerList, 2);
        try {
            if (!x8.K0(str)) {
                jSONObjectD.put("protocol", str);
            }
        } catch (JSONException e16) {
            m2.n("MicroMsg.AppBrandDownloadWorker", e16, "JSONException: download onCronetReceiveHeader put protocol error", new Object[0]);
        }
        this.f278790c.f278795f.a(jSONObjectD);
        Iterator<Map.Entry<String, List<String>>> it = headerList.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                j16 = 0;
                break;
            }
            Map.Entry<String, List<String>> next = it.next();
            String key = next.getKey();
            List<String> value = next.getValue();
            if (!x8.K0(key) && value != null && !value.isEmpty()) {
                if (key.equals("Content-Length")) {
                    m2.j("MicroMsg.AppBrandDownloadWorker", "onCronetReceiveHeader Content-Length:%s", value.get(0));
                    j16 = Long.parseLong(value.get(0));
                    break;
                }
                if (key.equals("content-length")) {
                    m2.j("MicroMsg.AppBrandDownloadWorker", "onCronetReceiveHeader content-length:%s", value.get(0));
                    j16 = Long.parseLong(value.get(0));
                    break;
                }
            }
        }
        if (j16 > 0) {
            j0.D(1197L, 16L, j16);
        } else {
            m2.e("MicroMsg.AppBrandDownloadWorker", "cronet onCronetReceiveHeader contentLength fail", null);
        }
        if (j16 <= 0 || this.f278790c.f278806t <= 0 || j16 <= this.f278790c.f278806t) {
            return 0;
        }
        m2.j("MicroMsg.AppBrandDownloadWorker", "onCronetReceiveHeader, contentLength %d exceed limit", Long.valueOf(j16));
        if (this.f278790c.f278797h) {
            m2.e("MicroMsg.AppBrandDownloadWorker", "cronet onCronetReceiveHeader max file size already callback", null);
        } else {
            this.f278790c.f278797h = true;
            CronetLogic.cancelCronetTask(this.f278790c.f278810x);
            f fVar2 = this.f278790c;
            fVar2.f278795f.d(fVar2.f278799m, fVar2.f278798i, "fail:exceed max file size", 603301);
        }
        de5.b bVar = this.f278788a;
        if (bVar == null) {
            return -1;
        }
        bVar.b();
        m2.j("MicroMsg.AppBrandDownloadWorker", "cronet onCronetReceiveHeader exceed max file size TimerTask cancel", null);
        return -1;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveUploadProgress(long j16, long j17) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetTaskCompleted(String str, CronetLogic.CronetTaskResult cronetTaskResult, String str2) {
        de5.b bVar = this.f278788a;
        if (bVar != null) {
            bVar.b();
        }
        ((t0) t0.f344539d).g(new c(this, cronetTaskResult));
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onDownloadProgressChanged(String str, CronetLogic.CronetDownloadProgress cronetDownloadProgress) {
        if (j0.E(this.f278790c.f278794e)) {
            f fVar = this.f278790c;
            m2.s("MicroMsg.AppBrandDownloadWorker", "onDownloadProgressChanged shouldStopTask taskid %s,CronetRequestId:%s", fVar.f278808v, fVar.f278810x);
            if (this.f278790c.f278797h) {
                m2.e("MicroMsg.AppBrandDownloadWorker", "onDownloadProgressChanged already callback", null);
            } else {
                this.f278790c.f278797h = true;
                CronetLogic.cancelCronetTask(this.f278790c.f278810x);
                f fVar2 = this.f278790c;
                fVar2.f278795f.d(fVar2.f278799m, fVar2.f278798i, "fail:network interrupted error", 600003);
            }
            de5.b bVar = this.f278788a;
            if (bVar != null) {
                bVar.b();
                m2.j("MicroMsg.AppBrandDownloadWorker", "cronet onDownloadProgressChanged shouldStopTask TimerTask cancel", null);
                return;
            }
            return;
        }
        if (cronetDownloadProgress.currentWriteByte > 0 && this.f278790c.f278806t > 0 && (cronetDownloadProgress.currentWriteByte > this.f278790c.f278806t || cronetDownloadProgress.totalByte > this.f278790c.f278806t)) {
            if (this.f278790c.f278797h) {
                m2.e("MicroMsg.AppBrandDownloadWorker", "cronet onDownloadProgressChanged max file size already callback", null);
                return;
            }
            Long lValueOf = Long.valueOf(cronetDownloadProgress.currentWriteByte);
            Long lValueOf2 = Long.valueOf(cronetDownloadProgress.totalByte);
            f fVar3 = this.f278790c;
            m2.j("MicroMsg.AppBrandDownloadWorker", "onDownloadProgressChanged writeByte %d or totalByte %d exceed limit,taskid %s,CronetRequestId:%s", lValueOf, lValueOf2, fVar3.f278808v, fVar3.f278810x);
            this.f278790c.f278797h = true;
            CronetLogic.cancelCronetTask(this.f278790c.f278810x);
            f fVar4 = this.f278790c;
            fVar4.f278795f.d(fVar4.f278799m, fVar4.f278798i, "fail:exceed max file size", 603301);
            de5.b bVar2 = this.f278788a;
            if (bVar2 != null) {
                bVar2.b();
                m2.j("MicroMsg.AppBrandDownloadWorker", "cronet onDownloadProgressChanged exceed max file size TimerTask cancel", null);
                return;
            }
            return;
        }
        if (cronetDownloadProgress.totalByte <= 0 || !this.f278790c.f278796g) {
            return;
        }
        long j16 = cronetDownloadProgress.totalByte;
        if (j16 > 0) {
            long j17 = cronetDownloadProgress.currentWriteByte;
            if (j17 > j16) {
                this.f278789b.f278791a = 100;
            } else {
                this.f278789b.f278791a = (int) ((100 * j17) / j16);
            }
            e eVar = this.f278789b;
            int i16 = eVar.f278792b;
            int i17 = eVar.f278791a;
            if (i16 != i17) {
                f fVar5 = this.f278790c;
                fVar5.f278795f.f(fVar5.f278799m, fVar5.f278798i, i17, j17, j16);
                e eVar2 = this.f278789b;
                eVar2.f278792b = eVar2.f278791a;
            }
        } else {
            f fVar6 = this.f278790c;
            fVar6.f278795f.f(fVar6.f278799m, fVar6.f278798i, this.f278789b.f278791a, cronetDownloadProgress.currentWriteByte, 0L);
        }
        if (this.f278789b.f278791a == 100) {
            m2.j("MicroMsg.AppBrandDownloadWorker", "cronet download size %d, totalSize %d, percent = %d", Long.valueOf(cronetDownloadProgress.currentWriteByte), Long.valueOf(cronetDownloadProgress.totalByte), Integer.valueOf(this.f278789b.f278791a));
        }
    }
}
