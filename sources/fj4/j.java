package fj4;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.sdk.platformtools.m2;
import ph5.z;

/* loaded from: classes8.dex */
public final class j implements CronetLogic.CronetTaskCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f229844a;

    public j(di5.l lVar) {
        this.f229844a = lVar;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveChunkedData(CronetLogic.ChunkedData chunkedData, long j16) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public int onCronetReceiveHeader(CronetLogic.ResponseHeader responseHeader, int i16, String protocol) {
        CronetLogic.HeaderMap[] headerMapArr;
        kotlin.jvm.internal.o.g(protocol, "protocol");
        StringBuilder sb6 = new StringBuilder("onCronetReceiveHeader: ");
        sb6.append((responseHeader == null || (headerMapArr = responseHeader.headers) == null) ? null : z.Y(headerMapArr, ", ", null, null, 0, null, null, 62, null));
        m2.j("MicroMsg.BizMpVideoInterceptor", sb6.toString(), null);
        return 0;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveUploadProgress(long j16, long j17) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetTaskCompleted(String str, CronetLogic.CronetTaskResult cronetTaskResult, String protocol) {
        CronetLogic.HeaderMap[] headerMapArr;
        kotlin.jvm.internal.o.g(protocol, "protocol");
        this.f229844a.invoke(cronetTaskResult);
        StringBuilder sb6 = new StringBuilder("onCronetTaskCompleted: ");
        sb6.append((cronetTaskResult == null || (headerMapArr = cronetTaskResult.headers) == null) ? null : z.Y(headerMapArr, ", ", null, null, 0, null, null, 62, null));
        m2.j("MicroMsg.BizMpVideoInterceptor", sb6.toString(), null);
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onDownloadProgressChanged(String str, CronetLogic.CronetDownloadProgress cronetDownloadProgress) {
    }
}
