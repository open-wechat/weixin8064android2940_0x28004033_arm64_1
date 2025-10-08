package un1;

import bv4.n0;
import com.tencent.mars.Mars;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.cdndownloader.ipc.CDNTaskInfo;
import com.tencent.mm.plugin.cdndownloader.ipc.CDNTaskState;
import com.tencent.mm.plugin.cdndownloader.service.CDNDownloadService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dm.l;
import gx.a2;
import hx.y1;
import on1.f;

/* loaded from: classes9.dex */
public class a extends on1.b {

    /* renamed from: e */
    public final /* synthetic */ CDNDownloadService f374409e;

    public a(CDNDownloadService cDNDownloadService) {
        this.f374409e = cDNDownloadService;
    }

    @Override // on1.c
    public void D4() {
        m2.j("MicroMsg.CDNDownloadService", "removeIPCTaskMarker", null);
        ef0.c.f220814a.c(this.f374409e);
    }

    @Override // on1.c
    public void K1(f fVar) {
        CDNDownloadService.f90133d = null;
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
        CDNDownloadService cDNDownloadService = this.f374409e;
        if (eVar.b(cDNDownloadService)) {
            return;
        }
        m2.j("MicroMsg.CDNDownloadService", "addIPCTaskMarker", null);
        eVar.a(cDNDownloadService);
    }

    @Override // on1.c
    public void Ke(f fVar) {
        m2.j("MicroMsg.CDNDownloadService", "registerCallback", null);
        CDNDownloadService.f90133d = fVar;
    }

    @Override // on1.c
    public int X8(CDNTaskInfo cDNTaskInfo) {
        m2.j("MicroMsg.CDNDownloadService", "resumeDownloadTask: %s", cDNTaskInfo.f90118e);
        l lVar = new l();
        lVar.f214947d = "task_CDNDownloadService_2";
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
        lVar.f214949f = CDNDownloadService.f90134e;
        lVar.A = cDNTaskInfo.f90123m;
        lVar.B = cDNTaskInfo.f90124n;
        lVar.E = cDNTaskInfo.f90126p;
        lVar.G = cDNTaskInfo.f90125o;
        lVar.H = true;
        CDNDownloadService.a(this.f374409e, lVar, cDNTaskInfo.f90122i);
        int iF = qn1.d.e().f(lVar);
        m2.j("MicroMsg.CDNDownloadService", "resumeDownloadTask: " + iF, null);
        return iF;
    }

    @Override // on1.c
    public void g8(int i16) {
        m2.j("MicroMsg.CDNDownloadService", "notifyNetworkChange: " + i16, null);
        if (a3.s()) {
            return;
        }
        Mars.onNetworkChange();
    }

    @Override // on1.c
    public int i2(CDNTaskInfo cDNTaskInfo) {
        m2.j("MicroMsg.CDNDownloadService", "addDownloadTask: %s filepath:%s", cDNTaskInfo.f90118e, cDNTaskInfo.f90120g);
        l lVar = new l();
        lVar.f214947d = "task_CDNDownloadService_1";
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
        lVar.f214949f = CDNDownloadService.f90134e;
        lVar.A = cDNTaskInfo.f90123m;
        lVar.B = cDNTaskInfo.f90124n;
        lVar.G = cDNTaskInfo.f90125o;
        lVar.E = cDNTaskInfo.f90126p;
        CDNDownloadService.a(this.f374409e, lVar, cDNTaskInfo.f90122i);
        int iA = qn1.d.e().a(lVar);
        m2.j("MicroMsg.CDNDownloadService", "addDownloadTask: " + iA, null);
        return iA;
    }

    @Override // on1.c
    public boolean ld(String str) {
        qn1.d.e().c(str);
        m2.j("MicroMsg.CDNDownloadService", "pauseDownloadTask: true", null);
        return true;
    }

    @Override // on1.c
    public void we() {
    }

    @Override // on1.c
    public boolean x9(String str) {
        qn1.d.e().b(str);
        m2.j("MicroMsg.CDNDownloadService", "removeDownloadTask: true", null);
        return true;
    }
}
