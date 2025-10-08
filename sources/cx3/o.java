package cx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f206736a = oh5.h.a(n.f206735d);

    public final void a(String func, Runnable runnable) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("executeWork", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadWorkHelper");
        kotlin.jvm.internal.o.g(func, "func");
        kotlin.jvm.internal.o.g(runnable, "runnable");
        m2.j("MicroMsg.SnsLivePhotoUploadWorkHelper", "executeWork >> " + func + " time: " + System.currentTimeMillis() + " threadName:" + Thread.currentThread(), null);
        SnsMethodCalculate.markStartTimeMs("getLivePhotoUploadWorker", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadWorkHelper");
        rd5.f fVar = (rd5.f) ((oh5.n) this.f206736a).getValue();
        SnsMethodCalculate.markEndTimeMs("getLivePhotoUploadWorker", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadWorkHelper");
        fVar.execute(runnable);
        SnsMethodCalculate.markEndTimeMs("executeWork", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadWorkHelper");
    }
}
