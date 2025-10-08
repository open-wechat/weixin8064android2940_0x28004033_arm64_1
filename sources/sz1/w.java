package sz1;

import com.tencent.mm.plugin.facedetectaction.ui.FaceAgreementUI;

/* loaded from: classes10.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceAgreementUI f359824d;

    public w(FaceAgreementUI faceAgreementUI) {
        this.f359824d = faceAgreementUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FaceAgreementUI faceAgreementUI = this.f359824d;
        faceAgreementUI.f94658e.dismiss();
        faceAgreementUI.f94658e = null;
    }
}
