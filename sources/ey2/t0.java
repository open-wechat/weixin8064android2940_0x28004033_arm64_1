package ey2;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.R;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes4.dex */
public class t0 extends z1 {

    /* renamed from: d */
    public final /* synthetic */ HoneyPayMainUI f224592d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(HoneyPayMainUI honeyPayMainUI) {
        super(false);
        this.f224592d = honeyPayMainUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws Resources.NotFoundException {
        HoneyPayMainUI honeyPayMainUI = this.f224592d;
        m2.j(honeyPayMainUI.f133794e, "click empty header add friend", null);
        if (honeyPayMainUI.f133874q.getVisibility() != 0) {
            HoneyPayMainUI.M6(honeyPayMainUI);
            return;
        }
        if (honeyPayMainUI.f133875r.isChecked()) {
            HoneyPayMainUI.M6(honeyPayMainUI);
            return;
        }
        int dimensionPixelOffset = honeyPayMainUI.getResources().getDimensionPixelOffset(R.dimen.dv);
        float f16 = -dimensionPixelOffset;
        ObjectAnimator duration = ObjectAnimator.ofFloat(honeyPayMainUI.f133874q, "translationX", 0.0f, f16, dimensionPixelOffset, f16, 0.0f).setDuration(300L);
        duration.setInterpolator(new LinearInterpolator());
        duration.start();
        honeyPayMainUI.f133870m.announceForAccessibility(honeyPayMainUI.getString(R.string.fws, honeyPayMainUI.f133877t));
    }
}
