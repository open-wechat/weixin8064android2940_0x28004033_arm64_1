package tw4;

import android.widget.CompoundButton;
import com.tencent.mm.plugin.account.ui.RegByMobileRegAIOUI;
import com.tencent.mm.plugin.account.ui.me;
import com.tencent.mm.ui.base.WeAgreementCheckBox;

/* loaded from: classes7.dex */
public final class x9 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ WeAgreementCheckBox f367872a;

    public x9(WeAgreementCheckBox weAgreementCheckBox) {
        this.f367872a = weAgreementCheckBox;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        kotlin.jvm.internal.o.g(compoundButton, "<anonymous parameter 0>");
        t9 t9Var = this.f367872a.f186137e;
        if (t9Var != null) {
            int i16 = RegByMobileRegAIOUI.X;
            ((me) t9Var).f69703a.M6();
        }
    }
}
