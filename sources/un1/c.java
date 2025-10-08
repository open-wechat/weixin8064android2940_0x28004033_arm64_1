package un1;

import bv4.n0;
import com.tencent.mars.Mars;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.plugin.cdndownloader.ipc.CDNTaskInfo;
import com.tencent.mm.plugin.cdndownloader.ipc.CDNTaskState;
import com.tencent.mm.plugin.cdndownloader.service.CDNDownloadServiceSlot;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dm.l;
import gx.a2;
import hx.y1;
import java.util.HashMap;
import java.util.Iterator;
import on1.f;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class c extends on1.b {

    /* renamed from: e */
    public final /* synthetic */ CDNDownloadServiceSlot f374410e;

    public c(CDNDownloadServiceSlot cDNDownloadServiceSlot) {
        this.f374410e = cDNDownloadServiceSlot;
    }

    @Override // on1.c
    public void D4() {
        m2.j("MicroMsg.CDNDownloadServiceSlot", "removeIPCTaskMarker", null);
        ef0.c.f220814a.c(this.f374410e);
    }

    @Override // on1.c
    public void K1(f fVar) {
        CDNDownloadServiceSlot.f90135e = null;
    }

    @Override // on1.c
    public CDNTaskState K5(String str) {
        CdnLogic.CdnTaskStateInfo cdnTaskStateInfoHttpMultiSocketDownloadTaskState = CdnLogic.httpMultiSocketDownloadTaskState(str);
        CDNTaskState cDNTaskState = new CDNTaskState();
        if (cdnTaskStateInfoHttpMultiSocketDownloadTaskState != null) {
            cDNTaskState.f90130d = cdnTaskStateInfoHttpMultiSocketDownloadTaskState.taskState;
            cDNTaskState.f90132f = (int) cdnTaskStateInfoHttpMultiSocketDownloadTaskState.fileTotalSize;
            cDNTaskState.f90131e = (int) cdnTaskStateInfoHttpMultiSocketDownloadTaskState.completeSize;
        }
        return cDNTaskState;
    }

    @Override // on1.c
    public void Ka() {
        ef0.e eVar = ef0.c.f220814a;
        CDNDownloadServiceSlot cDNDownloadServiceSlot = this.f374410e;
        if (eVar.b(cDNDownloadServiceSlot)) {
            return;
        }
        m2.j("MicroMsg.CDNDownloadServiceSlot", "addIPCTaskMarker", null);
        eVar.a(cDNDownloadServiceSlot);
    }

    @Override // on1.c
    public void Ke(f fVar) {
        m2.j("MicroMsg.CDNDownloadServiceSlot", "registerCallback", null);
        CDNDownloadServiceSlot.f90135e = fVar;
    }

    @Override // on1.c
    public int X8(CDNTaskInfo cDNTaskInfo) {
        m2.j("MicroMsg.CDNDownloadServiceSlot", "resumeDownloadTask: %s, enableBrotli:%d", cDNTaskInfo.f90118e, Integer.valueOf(cDNTaskInfo.f90129s ? 1 : 0));
        if (!cDNTaskInfo.f90129s) {
            l lVar = new l();
            lVar.f214947d = "task_CDNDownloadServiceSlot_2";
            lVar.F = cDNTaskInfo.f90117d;
            lVar.field_mediaId = cDNTaskInfo.f90119f;
            lVar.field_fullpath = cDNTaskInfo.f90120g;
            y1 y1Var = (y1) n0.c(y1.class);
            String str = cDNTaskInfo.f90118e;
            ((a2) y1Var).getClass();
            lVar.f214975z = com.tencent.mm.plugin.downloader.api.f.a(str);
            y1 y1Var2 = (y1) n0.c(y1.class);
            String str2 = cDNTaskInfo.f90121h;
            ((a2) y1Var2).getClass();
            lVar.I = com.tencent.mm.plugin.downloader.api.f.a(str2);
            lVar.f214949f = CDNDownloadServiceSlot.f90138h;
            lVar.A = cDNTaskInfo.f90123m;
            lVar.B = cDNTaskInfo.f90124n;
            lVar.E = cDNTaskInfo.f90126p;
            lVar.G = cDNTaskInfo.f90125o;
            lVar.H = true;
            lVar.field_filemd5 = cDNTaskInfo.f90128r;
            CDNDownloadServiceSlot.a(this.f374410e, lVar, cDNTaskInfo.f90122i);
            int iF = qn1.d.e().f(lVar);
            m2.j("MicroMsg.CDNDownloadServiceSlot", "resumeDownloadTask: " + iF, null);
            return iF;
        }
        CronetLogic.CronetRequestParams cronetRequestParams = new CronetLogic.CronetRequestParams();
        cronetRequestParams.taskType = 2;
        y1 y1Var3 = (y1) n0.c(y1.class);
        String str3 = cDNTaskInfo.f90118e;
        ((a2) y1Var3).getClass();
        cronetRequestParams.url = com.tencent.mm.plugin.downloader.api.f.a(str3);
        cronetRequestParams.followRedirect = true;
        cronetRequestParams.needWriteLocal = true;
        cronetRequestParams.savePath = cDNTaskInfo.f90120g;
        cronetRequestParams.method = "GET";
        cronetRequestParams.enableBrotli = true;
        cronetRequestParams.downloadResumption = true;
        HashMap map = new HashMap();
        String str4 = cDNTaskInfo.f90122i;
        if (str4 != null && !str4.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(cDNTaskInfo.f90122i);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.optString(next));
                }
            } catch (Throwable th6) {
                m2.e("MicroMsg.CDNDownloadServiceSlot", "ex:" + th6, null);
            }
            cronetRequestParams.enableVerifyHeader = true;
        }
        if (map.containsKey("Accept-Encoding")) {
            m2.j("MicroMsg.CDNDownloadServiceSlot", "startCronetHttpsRequest Accept-Encoding:%s", map.get("Accept-Encoding"));
        } else {
            map.put("Accept-Encoding", "gzip,compress,br,deflate");
        }
        cronetRequestParams.makeRequestHeader(map);
        CronetLogic.CronetHttpsCreateResult cronetHttpsCreateResultStartCronetDownloadTask = CronetLogic.startCronetDownloadTask(cronetRequestParams, CDNDownloadServiceSlot.f90139i);
        m2.j("MicroMsg.CDNDownloadServiceSlot", "use cronet\uff0c addDownloadTask: " + cronetHttpsCreateResultStartCronetDownloadTask + ", cronet taskId: " + cronetHttpsCreateResultStartCronetDownloadTask.taskId, null);
        ((HashMap) CDNDownloadServiceSlot.f90136f).put(cronetHttpsCreateResultStartCronetDownloadTask.taskId, cDNTaskInfo.f90119f);
        ((HashMap) CDNDownloadServiceSlot.f90137g).put(cDNTaskInfo.f90118e, cronetHttpsCreateResultStartCronetDownloadTask.taskId);
        return cronetHttpsCreateResultStartCronetDownloadTask.createRet;
    }

    @Override // on1.c
    public void g8(int i16) {
        m2.j("MicroMsg.CDNDownloadServiceSlot", "notifyNetworkChange: " + i16, null);
        if (a3.s()) {
            return;
        }
        Mars.onNetworkChange();
    }

    @Override // on1.c
    public int i2(CDNTaskInfo cDNTaskInfo) {
        m2.j("MicroMsg.CDNDownloadServiceSlot", "addDownloadTask: %s filepath:%s enableBrotli:%d", cDNTaskInfo.f90118e, cDNTaskInfo.f90120g, Integer.valueOf(cDNTaskInfo.f90129s ? 1 : 0));
        if (!cDNTaskInfo.f90129s) {
            l lVar = new l();
            lVar.f214947d = "task_CDNDownloadServiceSlot_1";
            lVar.F = cDNTaskInfo.f90117d;
            lVar.field_mediaId = cDNTaskInfo.f90119f;
            lVar.field_fullpath = cDNTaskInfo.f90120g;
            y1 y1Var = (y1) n0.c(y1.class);
            String str = cDNTaskInfo.f90118e;
            ((a2) y1Var).getClass();
            lVar.f214975z = com.tencent.mm.plugin.downloader.api.f.a(str);
            y1 y1Var2 = (y1) n0.c(y1.class);
            String str2 = cDNTaskInfo.f90121h;
            ((a2) y1Var2).getClass();
            lVar.I = com.tencent.mm.plugin.downloader.api.f.a(str2);
            lVar.f214949f = CDNDownloadServiceSlot.f90138h;
            lVar.A = cDNTaskInfo.f90123m;
            lVar.B = cDNTaskInfo.f90124n;
            lVar.G = cDNTaskInfo.f90125o;
            lVar.E = cDNTaskInfo.f90126p;
            lVar.field_filemd5 = cDNTaskInfo.f90128r;
            CDNDownloadServiceSlot.a(this.f374410e, lVar, cDNTaskInfo.f90122i);
            int iA = qn1.d.e().a(lVar);
            m2.j("MicroMsg.CDNDownloadServiceSlot", "addDownloadTask: " + iA, null);
            return iA;
        }
        CronetLogic.CronetRequestParams cronetRequestParams = new CronetLogic.CronetRequestParams();
        cronetRequestParams.taskType = 2;
        y1 y1Var3 = (y1) n0.c(y1.class);
        String str3 = cDNTaskInfo.f90118e;
        ((a2) y1Var3).getClass();
        cronetRequestParams.url = com.tencent.mm.plugin.downloader.api.f.a(str3);
        cronetRequestParams.followRedirect = true;
        cronetRequestParams.needWriteLocal = true;
        cronetRequestParams.savePath = cDNTaskInfo.f90120g;
        cronetRequestParams.method = "GET";
        cronetRequestParams.enableBrotli = true;
        cronetRequestParams.enableUseZstdDecompress = true;
        HashMap map = new HashMap();
        String str4 = cDNTaskInfo.f90122i;
        if (str4 != null && !str4.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(cDNTaskInfo.f90122i);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.optString(next));
                }
            } catch (Throwable th6) {
                m2.e("MicroMsg.CDNDownloadServiceSlot", "ex:" + th6, null);
            }
            if (!map.isEmpty()) {
                cronetRequestParams.enableVerifyHeader = true;
            }
        }
        if (map.containsKey("Accept-Encoding")) {
            m2.j("MicroMsg.CDNDownloadServiceSlot", "startCronetHttpsRequest Accept-Encoding:%s", map.get("Accept-Encoding"));
        } else {
            map.put("Accept-Encoding", "gzip,compress,br,deflate");
        }
        cronetRequestParams.makeRequestHeader(map);
        CronetLogic.CronetHttpsCreateResult cronetHttpsCreateResultStartCronetDownloadTask = CronetLogic.startCronetDownloadTask(cronetRequestParams, CDNDownloadServiceSlot.f90139i);
        m2.j("MicroMsg.CDNDownloadServiceSlot", "use cronet\uff0c addDownloadTask: " + cronetHttpsCreateResultStartCronetDownloadTask + ", cronet taskId: " + cronetHttpsCreateResultStartCronetDownloadTask.taskId, null);
        ((HashMap) CDNDownloadServiceSlot.f90136f).put(cronetHttpsCreateResultStartCronetDownloadTask.taskId, cDNTaskInfo.f90119f);
        ((HashMap) CDNDownloadServiceSlot.f90137g).put(cDNTaskInfo.f90118e, cronetHttpsCreateResultStartCronetDownloadTask.taskId);
        return cronetHttpsCreateResultStartCronetDownloadTask.createRet;
    }

    @Override // on1.c
    public boolean ld(String str) {
        String str2 = (String) ((HashMap) CDNDownloadServiceSlot.f90137g).get(str);
        if (str2 != null) {
            CronetLogic.cancelCronetTask(str2);
            m2.j("MicroMsg.CDNDownloadServiceSlot", "pauseDownloadTask, cronetId".concat(str2), null);
            return true;
        }
        qn1.d.e().c(str);
        m2.j("MicroMsg.CDNDownloadServiceSlot", "pauseDownloadTask: true", null);
        return true;
    }

    @Override // on1.c
    public void we() {
    }

    @Override // on1.c
    public boolean x9(String str) {
        String str2 = (String) ((HashMap) CDNDownloadServiceSlot.f90137g).get(str);
        if (str2 != null) {
            CronetLogic.cancelCronetTask(str2);
            m2.j("MicroMsg.CDNDownloadServiceSlot", "removeDownloadTask, cronetId".concat(str2), null);
            return true;
        }
        qn1.d.e().b(str);
        m2.j("MicroMsg.CDNDownloadServiceSlot", "removeDownloadTask: true", null);
        return true;
    }
}
