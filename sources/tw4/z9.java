package tw4;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.ui.RegByMobileRegAIOUI;
import com.tencent.mm.plugin.account.ui.me;
import com.tencent.mm.ui.base.WeAgreementCheckBox;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class z9 extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ WeAgreementCheckBox f367895d;

    public z9(WeAgreementCheckBox weAgreementCheckBox) {
        this.f367895d = weAgreementCheckBox;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/WeAgreementCheckBox$setTextView$clickSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        t9 t9Var = this.f367895d.f186137e;
        if (t9Var != null) {
            RegByMobileRegAIOUI regByMobileRegAIOUI = ((me) t9Var).f69703a;
            String strC = cv0.b.c(regByMobileRegAIOUI.f69265p);
            c01.b.c(regByMobileRegAIOUI, regByMobileRegAIOUI.getString(strC.equalsIgnoreCase("cn") ? R.string.k4g : R.string.k4h, com.tencent.mm.sdk.platformtools.k2.d(), strC), 0, false);
        }
        ie0.a.h(this, "com/tencent/mm/ui/base/WeAgreementCheckBox$setTextView$clickSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f367895d.getContext().getColor(R.color.vo));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
