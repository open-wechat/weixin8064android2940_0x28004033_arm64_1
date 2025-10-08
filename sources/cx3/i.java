package cx3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class i implements m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f206721a;

    public i(l lVar) {
        this.f206721a = lVar;
    }

    public void a(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("onUploadResult", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager$uploadCallback$1");
        l lVar = this.f206721a;
        if (z17) {
            int i16 = lVar.d().f410560n;
            m2.j("MicroMsg.LivePhotoUpload", "videoUploadCallback onUploadResult >> localId: " + l.b(lVar) + " res: " + z16 + " imgUploadResult: " + i16 + " thread: " + Thread.currentThread().getName(), null);
            if (i16 != 2) {
                l.c(lVar, false, z16 && i16 == 0);
                if (l4.Vc() != null) {
                    l4.Vc().d();
                }
            }
        } else {
            int i17 = lVar.d().D.f410560n;
            m2.j("MicroMsg.LivePhotoUpload", "imgUploadCallback onUploadResult >> localId: " + l.b(lVar) + " res: " + z16 + " videoUploadResult: " + i17 + " thread: " + Thread.currentThread().getName(), null);
            if (i17 != 2) {
                l.c(lVar, !z16, z16 && i17 == 0);
                if (l4.Vc() != null) {
                    l4.Vc().d();
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onUploadResult", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager$uploadCallback$1");
    }
}
