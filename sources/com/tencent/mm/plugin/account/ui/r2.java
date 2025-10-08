package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class r2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s2 f69790d;

    public r2(s2 s2Var) {
        this.f69790d = s2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/LanguagePickerActionBarUIC$onCreateAfter$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f69790d.getActivity().finish();
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/LanguagePickerActionBarUIC$onCreateAfter$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
