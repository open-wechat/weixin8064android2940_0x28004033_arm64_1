package aj4;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.network.h2;

/* loaded from: classes8.dex */
public final class b implements CronetLogic.CronetTaskCallback {

    /* renamed from: a, reason: collision with root package name */
    public boolean f4005a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f4006b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h2 f4007c;

    public b(a aVar, h2 h2Var) {
        this.f4006b = aVar;
        this.f4007c = h2Var;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveChunkedData(CronetLogic.ChunkedData chunkedData, long j16) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public int onCronetReceiveHeader(CronetLogic.ResponseHeader responseHeader, int i16, String str) {
        if (this.f4005a) {
            return 0;
        }
        this.f4005a = true;
        return this.f4006b.a(this.f4007c, responseHeader, i16, str);
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveUploadProgress(long j16, long j17) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetTaskCompleted(String str, CronetLogic.CronetTaskResult cronetTaskResult, String str2) {
        this.f4006b.c(this.f4007c, str, cronetTaskResult, str2);
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onDownloadProgressChanged(String str, CronetLogic.CronetDownloadProgress cronetDownloadProgress) {
        this.f4006b.b(this.f4007c, str, cronetDownloadProgress);
    }
}
