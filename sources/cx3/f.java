package cx3;

import com.tencent.mm.plugin.sns.storage.g2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.t84;

/* loaded from: classes4.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f206718d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(l lVar) {
        super(0);
        this.f206718d = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager$imgUploader$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager$imgUploader$2");
        SnsMethodCalculate.markStartTimeMs("access$getSnsMedia$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        l lVar = this.f206718d;
        g2 g2Var = lVar.f206725b;
        SnsMethodCalculate.markEndTimeMs("access$getSnsMedia$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        t84 t84VarD = lVar.d();
        SnsMethodCalculate.markStartTimeMs("access$getUploadCallback$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        i iVar = lVar.f206730g;
        SnsMethodCalculate.markEndTimeMs("access$getUploadCallback$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        SnsMethodCalculate.markStartTimeMs("access$getObjType$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        int i16 = lVar.f206727d;
        SnsMethodCalculate.markEndTimeMs("access$getObjType$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        int iB = l.b(lVar);
        SnsMethodCalculate.markStartTimeMs("access$isMulti$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        boolean z16 = lVar.f206726c;
        SnsMethodCalculate.markEndTimeMs("access$isMulti$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        String strA = l.a(lVar);
        kotlin.jvm.internal.o.f(strA, "access$getLivePhotoUUId(...)");
        SnsMethodCalculate.markStartTimeMs("access$getWorkHelper$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        o oVar = lVar.f206729f;
        SnsMethodCalculate.markEndTimeMs("access$getWorkHelper$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        e eVar = new e(g2Var, t84VarD, iVar, i16, iB, z16, strA, oVar);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager$imgUploader$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager$imgUploader$2");
        return eVar;
    }
}
