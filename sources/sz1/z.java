package sz1;

import com.tencent.mm.plugin.facedetectaction.ui.FaceAgreementUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.l3;

/* loaded from: classes10.dex */
public class z implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FaceAgreementUI f359828a;

    public z(FaceAgreementUI faceAgreementUI) {
        this.f359828a = faceAgreementUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        m2.j("MicroMsg.FaceAgreementUI", "click disagree ", null);
        this.f359828a.f94668r.z();
        g0.INSTANCE.idkeyStat(917L, 66L, 1L, false);
    }
}
