package cx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f206690d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f206691e;

    public c(int i16, e eVar) {
        this.f206690d = i16;
        this.f206691e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f206691e;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload$onErrorServer$1");
        StringBuilder sb6 = new StringBuilder("onErrorServer >> errCode: ");
        int i16 = this.f206690d;
        sb6.append(i16);
        sb6.append(" thread: ");
        sb6.append(Thread.currentThread().getName());
        m2.j("MicroMsg.SnsLivePhotoImgUpload", sb6.toString(), null);
        try {
            e.N(eVar).f410560n = 1;
            e.N(eVar).f410565s = i16;
            e.M(eVar).m(e.N(eVar).toByteArray());
        } catch (Exception e16) {
            m2.e("MicroMsg.SnsLivePhotoImgUpload", "onErrorServer >> " + e16.getMessage(), null);
        }
        SnsMethodCalculate.markStartTimeMs("access$getUploadCallback$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        m mVar = eVar.f206701f;
        SnsMethodCalculate.markEndTimeMs("access$getUploadCallback$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload");
        ((i) mVar).a(false, false);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoImgUpload$onErrorServer$1");
    }
}
