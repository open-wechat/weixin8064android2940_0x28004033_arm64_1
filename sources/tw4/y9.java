package tw4;

import com.tencent.mm.accessibility.core.area.ExpandTouchDelegate;
import com.tencent.mm.ui.base.WeAgreementCheckBox;

/* loaded from: classes6.dex */
public final class y9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WeAgreementCheckBox f367881d;

    public y9(WeAgreementCheckBox weAgreementCheckBox) {
        this.f367881d = weAgreementCheckBox;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int height = WeAgreementCheckBox.f186135o - this.f367881d.getHeight();
        if (height > 0) {
            int i16 = height / 2;
            ExpandTouchDelegate.INSTANCE.expand(this.f367881d, 0, i16, 0, i16, true);
        }
    }
}
