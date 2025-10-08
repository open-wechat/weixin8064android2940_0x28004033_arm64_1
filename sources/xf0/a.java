package xf0;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.network.h2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class a implements CronetLogic.CronetTaskCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h2 f422966a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f422967b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f422968c;

    public a(h2 h2Var, b bVar, String str) {
        this.f422966a = h2Var;
        this.f422967b = bVar;
        this.f422968c = str;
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
        this.f422966a.getClass();
        m2.j("KaraModelDownloadHelper", "downloadUrl onCronetTaskCompleted statusCode: %s", Integer.valueOf(cronetTaskResult.statusCode));
        int i16 = cronetTaskResult.statusCode;
        b bVar = this.f422967b;
        if (i16 != 200) {
            bVar.a();
        } else {
            bVar.b(this.f422968c);
        }
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onDownloadProgressChanged(String str, CronetLogic.CronetDownloadProgress cronetDownloadProgress) {
    }
}
