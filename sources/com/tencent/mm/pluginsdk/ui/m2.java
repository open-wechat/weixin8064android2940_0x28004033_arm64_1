package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class m2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ProfileEditPhoneNumberView f180481d;

    public m2(ProfileEditPhoneNumberView profileEditPhoneNumberView) {
        this.f180481d = profileEditPhoneNumberView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/ProfileEditPhoneNumberView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f180481d.c(null, false, true);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/ProfileEditPhoneNumberView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
