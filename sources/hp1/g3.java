package hp1;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeSettingUI;

/* loaded from: classes7.dex */
public class g3 implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ View.OnClickListener f263929d;

    /* renamed from: e */
    public final /* synthetic */ WalletCollectQrCodeSettingUI f263930e;

    public g3(WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI, View.OnClickListener onClickListener) {
        this.f263930e = walletCollectQrCodeSettingUI;
        this.f263929d = onClickListener;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 66 && this.f263930e.f91014i.isShown()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeSettingUI", "click enter", null);
            this.f263929d.onClick(null);
        }
        return true;
    }
}
