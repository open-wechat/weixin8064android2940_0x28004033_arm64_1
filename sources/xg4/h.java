package xg4;

import android.view.View;
import com.tencent.mm.plugin.walletlock.fingerprint.ui.FingerprintWalletLockUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FingerprintWalletLockUI f423579d;

    public h(FingerprintWalletLockUI fingerprintWalletLockUI) {
        this.f423579d = fingerprintWalletLockUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/walletlock/fingerprint/ui/FingerprintWalletLockUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FingerprintWalletLockUI.D;
        FingerprintWalletLockUI fingerprintWalletLockUI = this.f423579d;
        fingerprintWalletLockUI.O6();
        fingerprintWalletLockUI.P6(0, 4, "user cancel setting fingerprint lock");
        ie0.a.h(this, "com/tencent/mm/plugin/walletlock/fingerprint/ui/FingerprintWalletLockUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
