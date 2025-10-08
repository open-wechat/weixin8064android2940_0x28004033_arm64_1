package un1;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.plugin.cdndownloader.service.CDNDownloadServiceSlot;
import dm.f;
import dm.g;
import dm.j;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class e implements CronetLogic.CronetTaskCallback {

    /* renamed from: a */
    public final j f374411a;

    public e(j jVar) {
        this.f374411a = jVar;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveChunkedData(CronetLogic.ChunkedData chunkedData, long j16) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public int onCronetReceiveHeader(CronetLogic.ResponseHeader responseHeader, int i16, String str) {
        return 0;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveUploadProgress(long j16, long j17) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetTaskCompleted(String str, CronetLogic.CronetTaskResult cronetTaskResult, String str2) {
        g gVar = new g();
        gVar.field_retCode = cronetTaskResult.errorCode;
        this.f374411a.N5((String) ((HashMap) CDNDownloadServiceSlot.f90136f).get(str), 0, null, gVar, false);
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onDownloadProgressChanged(String str, CronetLogic.CronetDownloadProgress cronetDownloadProgress) {
        f fVar = new f();
        fVar.field_finishedLength = cronetDownloadProgress.currentWriteByte;
        fVar.field_toltalLength = cronetDownloadProgress.totalByte;
        this.f374411a.N5((String) ((HashMap) CDNDownloadServiceSlot.f90136f).get(str), 0, fVar, null, false);
    }
}
