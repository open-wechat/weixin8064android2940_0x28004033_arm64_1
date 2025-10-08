package pz1;

import com.tencent.mm.plugin.facedetect.views.FaceDetectCameraView;

/* loaded from: classes13.dex */
public class l implements com.tencent.mm.plugin.facedetect.model.u {

    /* renamed from: a */
    public final /* synthetic */ m f331899a;

    public l(m mVar) {
        this.f331899a = mVar;
    }

    @Override // com.tencent.mm.plugin.facedetect.model.u
    public void a(byte[] bArr) {
        m mVar = this.f331899a;
        FaceDetectCameraView faceDetectCameraView = mVar.f331903d;
        if (!faceDetectCameraView.B) {
            if (faceDetectCameraView.A == null) {
                faceDetectCameraView.A = com.tencent.mm.plugin.facedetect.model.s.f94498d.m(Integer.valueOf(bArr.length));
            }
            byte[] bArr2 = mVar.f331903d.A;
            if (bArr2 == null || bArr2.length < bArr.length) {
                return;
            }
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            mVar.f331903d.A = bArr;
        }
        com.tencent.mm.plugin.facedetect.model.s sVar = com.tencent.mm.plugin.facedetect.model.s.f94498d;
        synchronized (sVar) {
            sVar.k(bArr);
        }
        com.tencent.mm.plugin.facedetect.model.y.f94506f.post(new k(this));
    }

    @Override // com.tencent.mm.plugin.facedetect.model.u
    public com.tencent.mm.memory.a b() {
        return com.tencent.mm.plugin.facedetect.model.s.f94498d;
    }
}
