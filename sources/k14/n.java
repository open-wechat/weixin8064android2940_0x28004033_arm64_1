package k14;

import android.view.View;
import com.tencent.mm.plugin.soter.ui.SoterTestUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.security.Signature;
import java.security.SignatureException;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SoterTestUI f285617d;

    public n(SoterTestUI soterTestUI) {
        this.f285617d = soterTestUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws SignatureException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/soter/ui/SoterTestUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Signature signatureD = dd5.a.d("sample_auth_key_name");
        SoterTestUI soterTestUI = this.f285617d;
        try {
            if (signatureD == null) {
                m2.e("MicroMsg.SoterTestUI", "hy: signature is null. do sign failed", null);
                ie0.a.h(this, "com/tencent/mm/plugin/soter/ui/SoterTestUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            signatureD.update("challenge".getBytes());
            signatureD.sign();
            m2.e("MicroMsg.SoterTestUI", "hy: should NOT happen if no exception", null);
            soterTestUI.f161878p.setText("not passed: signature success without fingerprint authentication");
            ie0.a.h(this, "com/tencent/mm/plugin/soter/ui/SoterTestUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } catch (SignatureException e16) {
            m2.e("MicroMsg.SoterTestUI", "hy: occurred exception when sign: " + e16.toString(), null);
            ed5.f fVar = ed5.h.f220569a;
            if (fVar.isHardwareDetected(soterTestUI) && fVar.b(soterTestUI)) {
                fVar.a(soterTestUI, new ed5.e(signatureD), 0, null, new m(this, signatureD), null);
            } else {
                m2.e("MicroMsg.SoterTestUI", "hy: no hardware detected or no fingerprint registered", null);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/soter/ui/SoterTestUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
