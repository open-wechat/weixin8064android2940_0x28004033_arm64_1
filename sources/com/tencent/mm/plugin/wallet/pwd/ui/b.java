package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RadioBelowSummarytAndIconPreference f168960d;

    public b(RadioBelowSummarytAndIconPreference radioBelowSummarytAndIconPreference) {
        this.f168960d = radioBelowSummarytAndIconPreference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/pwd/ui/RadioBelowSummarytAndIconPreference$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f168960d.Q.onClick(view);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/pwd/ui/RadioBelowSummarytAndIconPreference$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
