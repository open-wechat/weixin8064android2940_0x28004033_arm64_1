package ey2;

import android.view.View;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayGiveCardUI;

/* loaded from: classes10.dex */
public class h0 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ HoneyPayGiveCardUI f224540d;

    public h0(HoneyPayGiveCardUI honeyPayGiveCardUI) {
        this.f224540d = honeyPayGiveCardUI;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        if (z16) {
            return;
        }
        HoneyPayGiveCardUI honeyPayGiveCardUI = this.f224540d;
        honeyPayGiveCardUI.f133864y = honeyPayGiveCardUI.f133858s.getText().toString();
        honeyPayGiveCardUI.P6();
    }
}
