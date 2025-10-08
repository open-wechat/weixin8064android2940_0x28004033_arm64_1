package sz1;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.facedetectaction.ui.FaceAgreementUI;
import com.tencent.mm.plugin.flash.permission.FaceFlashPermissionUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.l3;

/* loaded from: classes10.dex */
public class a0 implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FaceAgreementUI f359788a;

    public a0(FaceAgreementUI faceAgreementUI) {
        this.f359788a = faceAgreementUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() throws ClassNotFoundException {
        m2.j("MicroMsg.FaceAgreementUI", "click agree ", null);
        FaceAgreementUI faceAgreementUI = this.f359788a;
        Intent intent = new Intent(faceAgreementUI, (Class<?>) FaceFlashPermissionUI.class);
        Bundle extras = faceAgreementUI.getIntent().getExtras();
        if (extras != null) {
            intent.putExtras(extras);
        }
        intent.putExtra("needContract", faceAgreementUI.f94669s);
        faceAgreementUI.startActivityForResult(intent, 1);
        g0.INSTANCE.idkeyStat(917L, 65L, 1L, false);
        faceAgreementUI.f94668r.z();
    }
}
