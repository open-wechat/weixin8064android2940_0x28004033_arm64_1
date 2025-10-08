package ey2;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayGiveCardUI;

/* loaded from: classes10.dex */
public class g0 implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ HoneyPayGiveCardUI f224537d;

    public g0(HoneyPayGiveCardUI honeyPayGiveCardUI) {
        this.f224537d = honeyPayGiveCardUI;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 6 && i16 != 5) {
            return false;
        }
        HoneyPayGiveCardUI honeyPayGiveCardUI = this.f224537d;
        honeyPayGiveCardUI.f133864y = honeyPayGiveCardUI.f133858s.getText().toString();
        honeyPayGiveCardUI.hideVKB();
        honeyPayGiveCardUI.P6();
        return false;
    }
}
