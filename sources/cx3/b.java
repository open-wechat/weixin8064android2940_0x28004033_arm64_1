package cx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f206689d;

    public b(e eVar) {
        this.f206689d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f206689d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload$onError$1");
        m2.j("MicroMsg.SnsLivePhotoImgUpload", "onErrorServer >> onError thread: " + Thread.currentThread().getName(), null);
        try {
            e.N(eVar).f410562p = "";
            e.M(eVar).m(e.N(eVar).toByteArray());
            SnsMethodCalculate.markStartTimeMs("access$getUploadCallback$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
            SnsMethodCalculate.markEndTimeMs("access$getUploadCallback$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
            ((i) eVar.f206701f).a(false, false);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload$onError$1");
        } catch (Exception unused) {
            m2.e("MicroMsg.SnsLivePhotoImgUpload", "parseFrom MediaUploadInfo error in NetSceneSnsUpload", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload$onError$1");
        }
    }
}
