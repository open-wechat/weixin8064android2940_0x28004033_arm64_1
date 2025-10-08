package com.tencent.mm.plugin.account.ui;

import android.view.View;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChooseLanguageUI f69852d;

    public u0(ChooseLanguageUI chooseLanguageUI) {
        this.f69852d = chooseLanguageUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/ChooseLanguageUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChooseLanguageUI chooseLanguageUI = this.f69852d;
        Object value = ((oh5.n) chooseLanguageUI.f69022f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((WeButton) value).postDelayed(new t0(chooseLanguageUI), 200L);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/ChooseLanguageUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
