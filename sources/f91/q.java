package f91;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.network.h2;
import kotlin.Result;

/* loaded from: classes8.dex */
public final class q implements CronetLogic.CronetTaskCallback {

    /* renamed from: a, reason: collision with root package name */
    public boolean f227479a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f227480b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h2 f227481c;

    public q(o oVar, h2 h2Var) {
        this.f227480b = oVar;
        this.f227481c = h2Var;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveChunkedData(CronetLogic.ChunkedData chunkedData, long j16) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public int onCronetReceiveHeader(CronetLogic.ResponseHeader responseHeader, int i16, String str) {
        if (this.f227479a) {
            return 0;
        }
        this.f227479a = true;
        ((p) this.f227480b).getClass();
        h2 connection = this.f227481c;
        kotlin.jvm.internal.o.g(connection, "connection");
        return 0;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveUploadProgress(long j16, long j17) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetTaskCompleted(String str, CronetLogic.CronetTaskResult cronetTaskResult, String str2) {
        p pVar = (p) this.f227480b;
        pVar.getClass();
        h2 connection = this.f227481c;
        kotlin.jvm.internal.o.g(connection, "connection");
        int i16 = cronetTaskResult != null ? cronetTaskResult.statusCode : 0;
        kotlinx.coroutines.q qVar = pVar.f227477a;
        if (i16 != 200) {
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(null));
        } else {
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(pVar.f227478b.o()));
        }
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onDownloadProgressChanged(String str, CronetLogic.CronetDownloadProgress cronetDownloadProgress) {
    }
}
