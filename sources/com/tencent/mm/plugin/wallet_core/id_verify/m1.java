package com.tencent.mm.plugin.wallet_core.id_verify;

import android.animation.ObjectAnimator;
import android.view.WindowManager;
import android.widget.Button;
import com.tencent.mm.ui.nk;

/* loaded from: classes3.dex */
public class m1 implements y45.v {

    /* renamed from: d */
    public final /* synthetic */ WcPayRealnameInputAddressUI f169399d;

    public m1(WcPayRealnameInputAddressUI wcPayRealnameInputAddressUI) {
        this.f169399d = wcPayRealnameInputAddressUI;
    }

    @Override // y45.v
    public void C2(boolean z16, int i16) {
        ObjectAnimator objectAnimatorOfFloat;
        WcPayRealnameInputAddressUI wcPayRealnameInputAddressUI = this.f169399d;
        boolean z17 = wcPayRealnameInputAddressUI.f169239s;
        if (!wcPayRealnameInputAddressUI.f169239s && z16) {
            int height = ((WindowManager) wcPayRealnameInputAddressUI.getSystemService("window")).getDefaultDisplay().getHeight();
            int iB = is4.a.b(wcPayRealnameInputAddressUI.getContext(), 96);
            int iB2 = is4.a.b(wcPayRealnameInputAddressUI.getContext(), 40);
            int iB3 = is4.a.b(wcPayRealnameInputAddressUI.getContext(), 32);
            int iB4 = is4.a.b(wcPayRealnameInputAddressUI.getContext(), 40);
            int iJ = (((height - nk.j(wcPayRealnameInputAddressUI.getContext())) - nk.c(wcPayRealnameInputAddressUI.getContext())) - qo4.l1.a(wcPayRealnameInputAddressUI.getContext())) - wcPayRealnameInputAddressUI.f169229f.getBottom();
            if (((iJ - iB4) - i16) - iB2 > iB3) {
                wcPayRealnameInputAddressUI.f169238r = i16 - (iB - iB2);
            } else {
                wcPayRealnameInputAddressUI.f169238r = ((iJ - iB3) - iB4) - iB;
            }
        }
        if (wcPayRealnameInputAddressUI.f169239s != z16) {
            wcPayRealnameInputAddressUI.f169239s = z16;
            if (z16) {
                Button button = wcPayRealnameInputAddressUI.f169230g;
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(button, "translationY", button.getTranslationY(), wcPayRealnameInputAddressUI.f169230g.getTranslationY() - wcPayRealnameInputAddressUI.f169238r);
            } else {
                Button button2 = wcPayRealnameInputAddressUI.f169230g;
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(button2, "translationY", button2.getTranslationY(), wcPayRealnameInputAddressUI.f169230g.getTranslationY() + wcPayRealnameInputAddressUI.f169238r);
            }
            objectAnimatorOfFloat.setDuration(175L);
            objectAnimatorOfFloat.setInterpolator(new r4.b());
            objectAnimatorOfFloat.start();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameInputAddressUI", "onInputPanelChange() isKeyboardShow:%s keyboardHeight:%s moveHeight:%s", Boolean.valueOf(z16), Integer.valueOf(i16), Integer.valueOf(wcPayRealnameInputAddressUI.f169238r));
    }
}
