package ey2;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.R;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayReceiveCardUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes4.dex */
public class k1 extends z1 {

    /* renamed from: d */
    public final /* synthetic */ HoneyPayReceiveCardUI f224552d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(HoneyPayReceiveCardUI honeyPayReceiveCardUI) {
        super(false);
        this.f224552d = honeyPayReceiveCardUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws Resources.NotFoundException {
        HoneyPayReceiveCardUI honeyPayReceiveCardUI = this.f224552d;
        int visibility = honeyPayReceiveCardUI.f133908u.getVisibility();
        String str = honeyPayReceiveCardUI.f133794e;
        if (visibility != 0) {
            m2.j(str, "do get honey pay card", null);
            ay2.e eVar = new ay2.e(honeyPayReceiveCardUI.A);
            eVar.N(honeyPayReceiveCardUI);
            honeyPayReceiveCardUI.doSceneProgress(eVar, true);
            return;
        }
        if (honeyPayReceiveCardUI.f133909v.isChecked()) {
            m2.j(str, "do get honey pay card", null);
            ay2.e eVar2 = new ay2.e(honeyPayReceiveCardUI.A);
            eVar2.N(honeyPayReceiveCardUI);
            honeyPayReceiveCardUI.doSceneProgress(eVar2, true);
            return;
        }
        int dimensionPixelOffset = honeyPayReceiveCardUI.getResources().getDimensionPixelOffset(R.dimen.dv);
        float f16 = -dimensionPixelOffset;
        ObjectAnimator duration = ObjectAnimator.ofFloat(honeyPayReceiveCardUI.f133908u, "translationX", 0.0f, f16, dimensionPixelOffset, f16, 0.0f).setDuration(300L);
        duration.setInterpolator(new LinearInterpolator());
        duration.start();
        honeyPayReceiveCardUI.f133901n.announceForAccessibility(honeyPayReceiveCardUI.getString(R.string.fws, honeyPayReceiveCardUI.B));
    }
}
