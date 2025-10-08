package sz1;

import android.view.View;
import com.tencent.mm.plugin.facedetectaction.ui.FaceAgreementUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceAgreementUI f359818d;

    public u(FaceAgreementUI faceAgreementUI) {
        this.f359818d = faceAgreementUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/facedetectaction/ui/FaceAgreementUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FaceAgreementUI.f94657w;
        FaceAgreementUI faceAgreementUI = this.f359818d;
        faceAgreementUI.getClass();
        m2.j("MicroMsg.FaceAgreementUI", "onUserCancel()", null);
        faceAgreementUI.L6();
        ie0.a.h(this, "com/tencent/mm/plugin/facedetectaction/ui/FaceAgreementUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
