package cx3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.g2;
import com.tencent.mm.plugin.sns.storage.h2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.t84;

/* loaded from: classes4.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f206738d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f206739e;

    public q(int i16, s sVar) {
        this.f206738d = i16;
        this.f206739e = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload$onErrorServer$1");
        StringBuilder sb6 = new StringBuilder("snsUpload sight by cdn error code: ");
        int i16 = this.f206738d;
        sb6.append(i16);
        sb6.append("  thread: ");
        sb6.append(Thread.currentThread().getName());
        m2.e("MicroMsg.SnsLivePhotoVideoUpload", sb6.toString(), null);
        h2 h2VarMc = l4.mc();
        s sVar = this.f206739e;
        g2 g2VarJ1 = h2VarMc.J1(s.c(sVar));
        try {
            s.b(sVar).f410560n = 1;
            s.b(sVar).f410565s = i16;
            SnsMethodCalculate.markStartTimeMs("access$getUploadInfo$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
            t84 t84Var = sVar.f206747b;
            SnsMethodCalculate.markEndTimeMs("access$getUploadInfo$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
            g2VarJ1.m(t84Var.toByteArray());
        } catch (Exception e16) {
            m2.e("MicroMsg.SnsLivePhotoVideoUpload", "onErrorServer >> " + e16.getMessage(), null);
        }
        SnsMethodCalculate.markStartTimeMs("access$getCallback$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
        SnsMethodCalculate.markEndTimeMs("access$getCallback$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
        ((i) sVar.f206750e).a(false, true);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload$onErrorServer$1");
    }
}
