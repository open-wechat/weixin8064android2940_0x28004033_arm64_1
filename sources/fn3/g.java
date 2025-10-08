package fn3;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.sdk.platformtools.m2;
import ia1.j0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class g implements CronetLogic.CronetTaskCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f232216a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f232217b;

    public g(h hVar, long j16) {
        this.f232216a = hVar;
        this.f232217b = j16;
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
    public void onCronetTaskCompleted(String str, CronetLogic.CronetTaskResult cronetTaskResult, String str2) throws JSONException {
        h hVar = this.f232216a;
        if (cronetTaskResult == null) {
            m2.e(hVar.f232218a, "result is null", null);
            f fVar = hVar.f232219b;
            return;
        }
        m2.j(hVar.f232218a, "cronet onCronetTaskCompleted errorCode:%d,errorMsg:%s,statusCode:%d", Integer.valueOf(cronetTaskResult.errorCode), cronetTaskResult.errorMsg, Integer.valueOf(cronetTaskResult.statusCode));
        if (cronetTaskResult.errorCode != 0) {
            f fVar2 = hVar.f232219b;
            return;
        }
        JSONObject jSONObjectD = j0.d(cronetTaskResult.getHeaderMapList(), 2);
        int i16 = cronetTaskResult.statusCode;
        if (i16 != 200) {
            String str3 = "cronet failed codoe: " + i16 + ",url: " + hVar.f232220c.url;
            m2.e(hVar.f232218a, str3, null);
            f fVar3 = hVar.f232219b;
            if (fVar3 != null) {
                ((i) fVar3).a("fail", str3, i16, jSONObjectD, null, null);
                return;
            }
            return;
        }
        String dataString = cronetTaskResult.getDataString();
        m2.j("cronet request time", "request time is " + (System.currentTimeMillis() - this.f232217b), null);
        f fVar4 = hVar.f232219b;
        if (fVar4 != null) {
            ((i) fVar4).a("ok", dataString, cronetTaskResult.statusCode, jSONObjectD, null, null);
        }
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onDownloadProgressChanged(String str, CronetLogic.CronetDownloadProgress cronetDownloadProgress) {
    }
}
