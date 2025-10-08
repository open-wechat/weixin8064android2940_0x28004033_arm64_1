package hp1;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeSettingUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class j3 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCollectQrCodeSettingUI f263974d;

    public j3(WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI) {
        this.f263974d = walletCollectQrCodeSettingUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeSettingUI$8", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        this.f263974d.handleKeyboardTouchEvent(motionEvent);
        ie0.a.i(false, this, "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeSettingUI$8", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
